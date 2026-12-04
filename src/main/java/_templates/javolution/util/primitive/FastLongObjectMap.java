// SPDX-License-Identifier: AGPL-3.0-or-later
package _templates.javolution.util.primitive;
import java.io.IOException;
import _templates.java.io.ObjectInputStream;
import _templates.java.io.ObjectOutputStream;
import _templates.java.io.Serializable;
import _templates.java.lang.CloneNotSupportedException;
import _templates.java.lang.Cloneable;
import _templates.java.lang.IllegalStateException;
import _templates.java.lang.UnsupportedOperationException;
import _templates.java.lang.Void;
import _templates.java.util.Iterator;
import _templates.java.util.NoSuchElementException;
import _templates.javax.realtime.MemoryArea;
import _templates.javolution.context.ObjectFactory;
import _templates.javolution.lang.Reusable;
import _templates.javolution.util.concurrent.locks.ReadWriteLock;
import _templates.javolution.util.concurrent.locks.ReentrantWriterPreferenceReadWriteLock;
import _templates.javolution.util.concurrent.locks.Sync;
/**
 * <p> This class represents a high-performance, open-addressing hash map from
 *     <code>long</code> primitive keys to object values with linear probing.</p>
 *
 * <p> Unlike standard <code>java.util.HashMap&lt;Long, V&gt;</code> or
 *     <code>FastMap&lt;Long, V&gt;</code> which allocate wrapping
 *     <code>Long</code> keys and entry nodes for every mapping,
 *     {@link FastLongObjectMap} stores keys and values in flat contiguous arrays
 *     without key boxing overhead, serving as an <i>O</i>(1) average-time
 *     real-time counterpart to Android <code>LongSparseArray</code>.</p>
 *
 * <p> Absent-key lookup and removal follow Android <code>LongSparseArray</code>
 *     default-value conventions (returning <code>null</code> or a caller-supplied
 *     fallback), while {@link #putKeyIfAbsent(long, Object)}, {@link #removeKey(long)},
 *     and {@link #removeEntry(long, Object)} distinguish absent keys from keys
 *     explicitly mapped to <code>null</code>. Hash table iteration order is
 *     unspecified and may change on rehash.</p>
 *
 * <p> Key-value pairs can be iterated directly in a single pass without key boxing
 *     or extra per-entry allocations via {@link #entryIterator()} or
 *     {@link #entrySet()}:[code]
 * for(FastLongObjectMap.EntryIterator<V> it = map.entryIterator(); it.hasNext();) {
 *     FastLongObjectMap.Entry<V> e = it.next(); // Flyweight handle; do not retain across next().
 *     long key = e.getKey();
 *     V value = e.getValue();
 * }[/code]
 *     Single-sided iteration is also available via {@link #keyIterator()} and
 *     {@link #valueIterator()}.</p>
 *
 * <p> {@link #keySet()}, {@link #entrySet()}, {@link #shared()}, and
 *     {@link #unmodifiable()} return live views backed by this map. In contrast
 *     to <code>java.util.Map.values()</code>, {@link #values()} and {@link #keys()}
 *     both return independent snapshot arrays.</p>
 *
 * @author <a href="https://github.com/tumatanquang/javolution-extended">Tần Quảng</a>
 * @version 8.0.0, November 30, 2026
 */
public class FastLongObjectMap/*<V>*/ extends FastPrimitiveMap
		implements Cloneable, Reusable, Serializable {
	private static final byte FREE = 0;
	private static final byte OCCUPIED = 1;
	private static final byte REMOVED = 2;
	private static final int DEFAULT_CAPACITY = 16;
	private static final int MAX_CAPACITY = 1 << 30;
	private static final float LOAD_FACTOR = 0.75f;
	/**
	 * Holds the cached key set view (lazily created in the memory area of this map).
	 */
	transient volatile FastLongSet _keySet;
	/**
	 * Holds the cached entry set view (lazily created in the memory area of this map).
	 */
	transient volatile EntrySet/*<V>*/ _entrySet;
	/**
	 * Holds the table keys.
	 */
	private transient long[] _keys;
	/**
	 * Holds the table values.
	 */
	private transient Object[] _values;
	/**
	 * Holds the state of each slot in the table (FREE, OCCUPIED, or REMOVED).
	 */
	private transient byte[] _state;
	/**
	 * Holds the bitmask for hash modulo calculations.
	 */
	private transient int _mask;
	/**
	 * Holds the resize threshold.
	 */
	private transient int _threshold;
	/**
	 * Holds the count of used slots (OCCUPIED + REMOVED).
	 */
	private transient int _used;
	/**
	 * Constructs an empty map with default initial capacity (16).
	 */
	public FastLongObjectMap() {
		this(DEFAULT_CAPACITY);
	}
	/**
	 * Constructs an empty map with the specified initial capacity.
	 *
	 * @param capacity the initial capacity.
	 */
	public FastLongObjectMap(int capacity) {
		int cap = DEFAULT_CAPACITY;
		final int min = Math.max(DEFAULT_CAPACITY, capacity);
		while(cap < min && cap < MAX_CAPACITY) {
			cap <<= 1;
		}
		initCapacity(cap);
	}
	/**
	 * Constructs a map initialized with parallel arrays of keys and values.
	 *
	 * @param keys the array of initial keys.
	 * @param values the array of initial values.
	 * @throws NullPointerException if <code>keys</code> or <code>values</code> is <code>null</code>.
	 * @throws IllegalArgumentException if <code>keys.length != values.length</code>.
	 */
	public FastLongObjectMap(long[] keys, Object/*{V}*/[] values) {
		if(keys == null)
			throw new NullPointerException("keys is null");
		if(values == null)
			throw new NullPointerException("values is null");
		if(keys.length != values.length)
			throw new IllegalArgumentException(
					"keys and values must have equal length");
		initCapacity(capacityForSize(keys.length));
		putAllInternal(keys, values);
	}
	/**
	 * Constructs a map containing the mappings of the specified map.
	 *
	 * @param map the map whose mappings are to be copied.
	 * @throws NullPointerException if <code>map</code> is <code>null</code>.
	 */
	public FastLongObjectMap(FastLongObjectMap/*<? extends V>*/ map) {
		if(map == null)
			throw new NullPointerException("map is null");
		initCapacity(capacityForSize(map.size()));
		putAllInternal(map);
	}
	/**
	 * No-op constructor for internal view classes ({@link Unmodifiable}, {@link Shared}).
	 * Skips all backing array allocation.
	 */
	private FastLongObjectMap(Void unused) {}
	private static final int capacityForSize(int size) {
		if(size <= 0)
			return DEFAULT_CAPACITY;
		int cap = DEFAULT_CAPACITY;
		while(cap * LOAD_FACTOR <= size && cap < MAX_CAPACITY) {
			cap <<= 1;
		}
		return cap;
	}
	private final void initCapacity(int cap) {
		_keys = new long[cap];
		_values = new Object[cap];
		_state = new byte[cap];
		_mask = cap - 1;
		_threshold = (int) (cap * LOAD_FACTOR);
	}
	private final int hash(long key) {
		long h = key * 0x9E3779B97F4A7C15L;
		h ^= h >>> 32;
		return (int) h & _mask;
	}
	private static final boolean equalsValue(Object v1, Object v2) {
		return v1 == v2 || v1 != null && v1.equals(v2);
	}
	private final void rehash(final int newCapacity) {
		MemoryArea.getMemoryArea(this).executeInArea(new Runnable() {
			public final void run() {
				final long[] oldKeys = _keys;
				final Object[] oldValues = _values;
				final byte[] oldState = _state;
				final int oldCap = oldKeys.length;
				_keys = new long[newCapacity];
				_values = new Object[newCapacity];
				_state = new byte[newCapacity];
				_mask = newCapacity - 1;
				_threshold = (int) (newCapacity * LOAD_FACTOR);
				_used = 0;
				for(int i = -1; ++i < oldCap;) {
					if(oldState[i] == OCCUPIED) {
						final long key = oldKeys[i];
						int idx = hash(key);
						while(_state[idx] != FREE) {
							idx = idx + 1 & _mask;
						}
						_keys[idx] = key;
						_values[idx] = oldValues[i];
						_state[idx] = OCCUPIED;
						++_used;
					}
				}
			}
		});
	}
	private final void ensureCapacityInternal(int minCapacity) {
		final int length;
		if(minCapacity >= _threshold
				&& (length = _keys.length) < MAX_CAPACITY) {
			int newCap = length;
			while(newCap * LOAD_FACTOR <= minCapacity
					&& newCap < MAX_CAPACITY) {
				newCap <<= 1;
			}
			if(newCap > length) {
				rehash(newCap);
			}
		}
	}
	private final int indexOf(long key) {
		if(_size == 0)
			return -1;
		final int length = _keys.length;
		int idx = hash(key);
		for(int probes = -1; ++probes < length;) {
			final byte state = _state[idx];
			if(state == FREE)
				return -1;
			if(state == OCCUPIED && _keys[idx] == key)
				return idx;
			idx = idx + 1 & _mask;
		}
		return -1;
	}
	private final int findSlotForPut(long key) {
		final int length = _keys.length;
		int idx = hash(key), firstRemoved = -1, free = -1;
		for(int probes = -1; ++probes < length;) {
			final byte state = _state[idx];
			if(state == FREE) {
				free = idx;
				break;
			}
			if(state == OCCUPIED) {
				if(_keys[idx] == key)
					return idx;
			}
			else if(firstRemoved < 0) {
				firstRemoved = idx;
			}
			idx = idx + 1 & _mask;
		}
		final int targetIdx = firstRemoved >= 0 ? firstRemoved : free;
		if(targetIdx < 0) {
			if(_size + 1 >= _threshold && length < MAX_CAPACITY) {
				rehash(length << 1);
			}
			else if(_used > _size) {
				rehash(length);
			}
			else
				throw new IllegalStateException("Map capacity limit exceeded");
			return findSlotForPut(key);
		}
		if(_size + 1 >= _threshold && length < MAX_CAPACITY) {
			rehash(length << 1);
			return findSlotForPut(key);
		}
		if(_used + (_state[targetIdx] == FREE ? 1 : 0) >= _threshold) {
			rehash(length);
			return findSlotForPut(key);
		}
		return ~targetIdx;
	}
	private final void insertAt(int targetIdx, long key, Object value) {
		_keys[targetIdx] = key;
		_values[targetIdx] = value;
		if(_state[targetIdx] == FREE) {
			++_used;
		}
		_state[targetIdx] = OCCUPIED;
		++_size;
	}
	private final void removeAt(int idx) {
		_values[idx] = null;
		_state[idx] = REMOVED;
		--_size;
	}
	private final boolean putEntry(long key, Object value) {
		final int slot = findSlotForPut(key);
		if(slot >= 0) {
			if(equalsValue(_values[slot], value))
				return false;
			_values[slot] = value;
			return true;
		}
		insertAt(~slot, key, value);
		return true;
	}
	private final boolean putAllInternal(long[] keys, Object[] values) {
		if(keys == null && values == null)
			return false;
		if(keys == null || values == null || keys.length != values.length)
			throw new IllegalArgumentException(
					"keys and values must be non-null and of equal length");
		final int length = keys.length;
		if(length == 0)
			return false;
		ensureCapacityInternal(_size + length);
		boolean modified = false;
		for(int i = -1; ++i < length;) {
			if(putEntry(keys[i], values[i])) {
				modified = true;
			}
		}
		return modified;
	}
	private final boolean putAllInternal(
			FastLongObjectMap/*<? extends V>*/ map) {
		if(map == null)
			return false;
		final FastLongObjectMap/*<? extends V>*/ src = map instanceof Unmodifiable
				? ((Unmodifiable/*<? extends V>*/) map)._map
				: map;
		if(src == this
				|| src instanceof Shared
						&& ((Shared/*<? extends V>*/) src)._map == this
				|| src.isEmpty())
			return false;
		ensureCapacityInternal(_size + src.size());
		boolean modified = false;
		if(src.getClass() == FastLongObjectMap.class) {
			final long[] keys = src._keys;
			final Object[] values = src._values;
			final byte[] state = src._state;
			final int length = keys.length;
			for(int i = -1; ++i < length;) {
				if(state[i] == OCCUPIED && putEntry(keys[i], values[i])) {
					modified = true;
				}
			}
		}
		else {
			final EntryIterator/*<? extends V>*/ it = src.entryIterator();
			while(it.hasNext()) {
				final Entry/*<? extends V>*/ entry = it.next();
				if(putEntry(entry.getKey(), entry.getValue())) {
					modified = true;
				}
			}
		}
		return modified;
	}
	/**
	 * Returns the value mapped to the specified key, or <code>null</code> if
	 * this map contains no mapping for the key.
	 *
	 * @param key the key whose associated value is to be returned.
	 * @return the value mapped to <code>key</code>, or <code>null</code> if absent.
	 */
	public Object/*{V}*/ get(long key) {
		return get(key, null);
	}
	/**
	 * Returns the value mapped to the specified key, or
	 * <code>valueIfKeyNotFound</code> if this map contains no mapping for the key.
	 * Note that if the key is explicitly mapped to <code>null</code>, this method
	 * returns <code>null</code> rather than <code>valueIfKeyNotFound</code>.
	 *
	 * @param key the key whose associated value is to be returned.
	 * @param valueIfKeyNotFound the fallback value to return when the key is absent.
	 * @return the value mapped to <code>key</code>, or <code>valueIfKeyNotFound</code>.
	 */
	public Object/*{V}*/ get(long key, Object/*{V}*/ valueIfKeyNotFound) {
		final int idx = indexOf(key);
		return idx < 0 ? valueIfKeyNotFound : (Object/*{V}*/) _values[idx];
	}
	/**
	 * Returns <code>true</code> if this map contains a mapping for the specified key.
	 *
	 * @param key the key whose presence in this map is to be tested.
	 * @return <code>true</code> if this map contains a mapping for <code>key</code>.
	 */
	public boolean containsKey(long key) {
		return indexOf(key) >= 0;
	}
	/**
	 * Returns <code>true</code> if this map maps one or more keys to the specified value.
	 *
	 * @param value the value whose presence in this map is to be tested.
	 * @return <code>true</code> if this map contains at least one mapping to <code>value</code>.
	 */
	public boolean containsValue(Object value) {
		if(_size == 0)
			return false;
		final int length = _keys.length;
		for(int i = -1; ++i < length;) {
			if(_state[i] == OCCUPIED && equalsValue(_values[i], value))
				return true;
		}
		return false;
	}
	/**
	 * Returns <code>true</code> if this map maps the specified key to the specified value.
	 *
	 * @param key the key whose mapping is to be tested.
	 * @param value the value expected to be associated with <code>key</code>.
	 * @return <code>true</code> if this map maps <code>key</code> to <code>value</code>.
	 */
	public boolean containsEntry(long key, Object value) {
		final int idx = indexOf(key);
		return idx >= 0 && equalsValue(_values[idx], value);
	}
	/**
	 * Associates the specified value with the specified key in this map.
	 * If the map previously contained a mapping for the key, the old value is replaced.
	 *
	 * @param key the key with which the specified value is to be associated.
	 * @param value the value to be associated with the specified key (may be <code>null</code>).
	 * @return the previous value associated with <code>key</code>, or <code>null</code>
	 *         if there was no mapping for <code>key</code>.
	 */
	public Object/*{V}*/ put(long key, Object/*{V}*/ value) {
		final int slot = findSlotForPut(key);
		if(slot >= 0) {
			final Object/*{V}*/ old = (Object/*{V}*/) _values[slot];
			_values[slot] = value;
			return old;
		}
		insertAt(~slot, key, value);
		return null;
	}
	/**
	 * Associates the specified value with the specified key if the key is not
	 * already present in this map.
	 *
	 * @param key the key with which the specified value is to be associated.
	 * @param value the value to be associated if the key is absent.
	 * @return the existing value associated with <code>key</code> if already present,
	 *         or <code>null</code> if the mapping was newly inserted.
	 */
	public Object/*{V}*/ putIfAbsent(long key, Object/*{V}*/ value) {
		final int slot = findSlotForPut(key);
		if(slot >= 0)
			return (Object/*{V}*/) _values[slot];
		insertAt(~slot, key, value);
		return null;
	}
	/**
	 * Associates the specified value with the specified key if the key is not
	 * already present in this map, returning whether a new mapping was inserted.
	 *
	 * @param key the key with which the specified value is to be associated.
	 * @param value the value to be associated if the key is absent.
	 * @return <code>true</code> if the mapping was inserted; <code>false</code>
	 *         if the key was already present.
	 */
	public boolean putKeyIfAbsent(long key, Object/*{V}*/ value) {
		final int slot = findSlotForPut(key);
		if(slot >= 0)
			return false;
		insertAt(~slot, key, value);
		return true;
	}
	/**
	 * Copies all key-value pairs from the specified parallel arrays into this map.
	 *
	 * @param keys the array of keys to insert.
	 * @param values the array of values corresponding to <code>keys</code>.
	 * @return <code>true</code> if this map changed as a result of the call.
	 * @throws IllegalArgumentException if only one array is <code>null</code>
	 *         or <code>keys.length != values.length</code>.
	 */
	public boolean putAll(long[] keys, Object/*{V}*/[] values) {
		return putAllInternal(keys, values);
	}
	/**
	 * Copies all mappings from the specified map into this map.
	 *
	 * @param map the map whose mappings are to be stored in this map.
	 * @return <code>true</code> if this map changed as a result of the call.
	 */
	public boolean putAll(FastLongObjectMap/*<? extends V>*/ map) {
		return putAllInternal(map);
	}
	/**
	 * Removes the mapping for the specified key from this map if present.
	 *
	 * @param key the key whose mapping is to be removed.
	 * @return the previous value associated with <code>key</code>, or <code>null</code>
	 *         if there was no mapping for <code>key</code>.
	 */
	public Object/*{V}*/ remove(long key) {
		return remove(key, null);
	}
	/**
	 * Removes the mapping for the specified key from this map if present, returning
	 * <code>valueIfKeyNotFound</code> when the key is absent.
	 *
	 * @param key the key whose mapping is to be removed.
	 * @param valueIfKeyNotFound the fallback value to return when the key is absent.
	 * @return the previous value associated with <code>key</code>, or
	 *         <code>valueIfKeyNotFound</code> if there was no mapping for <code>key</code>.
	 */
	public Object/*{V}*/ remove(long key, Object/*{V}*/ valueIfKeyNotFound) {
		final int idx = indexOf(key);
		if(idx < 0)
			return valueIfKeyNotFound;
		final Object/*{V}*/ old = (Object/*{V}*/) _values[idx];
		removeAt(idx);
		return old;
	}
	/**
	 * Removes the mapping for the specified key from this map if present.
	 *
	 * @param key the key whose mapping is to be removed.
	 * @return <code>true</code> if this map contained a mapping for <code>key</code>.
	 */
	public boolean removeKey(long key) {
		final int idx = indexOf(key);
		if(idx < 0)
			return false;
		removeAt(idx);
		return true;
	}
	/**
	 * Removes the entry for the specified key only if it is currently mapped to
	 * the specified value.
	 *
	 * @param key the key with which the specified value is associated.
	 * @param value the value expected to be associated with the specified key.
	 * @return <code>true</code> if the mapping was removed.
	 */
	public boolean removeEntry(long key, Object value) {
		final int idx = indexOf(key);
		if(idx < 0 || !equalsValue(_values[idx], value))
			return false;
		removeAt(idx);
		return true;
	}
	/**
	 * Removes from this map all mappings whose keys appear in the specified array.
	 *
	 * @param keys the array containing keys to be removed from this map.
	 * @return <code>true</code> if this map changed as a result of the call.
	 */
	public boolean removeAllKeys(long[] keys) {
		final int length;
		if(keys == null || (length = keys.length) == 0 || _size == 0)
			return false;
		boolean modified = false;
		for(int i = -1; ++i < length;) {
			if(removeKey(keys[i])) {
				modified = true;
			}
		}
		return modified;
	}
	/**
	 * Removes from this map all mappings whose keys are contained in the specified set.
	 *
	 * @param keys the set containing keys to be removed from this map.
	 * @return <code>true</code> if this map changed as a result of the call.
	 */
	public boolean removeAllKeys(FastLongSet keys) {
		if(keys == null || _size == 0)
			return false;
		if(_keySet != null
				&& (keys == _keySet || keys == _keySet._unmodifiable)) {
			clear();
			return true;
		}
		if(keys.isEmpty())
			return false;
		boolean modified = false;
		final FastLongIterator it = (FastLongIterator) keys.iterator();
		while(it.hasNext()) {
			if(removeKey(it.next())) {
				modified = true;
			}
		}
		return modified;
	}
	/**
	 * Retains only the mappings in this map whose keys are contained in the
	 * specified set.
	 *
	 * @param keys the set containing keys to be retained in this map.
	 * @return <code>true</code> if this map changed as a result of the call.
	 */
	public boolean retainAllKeys(FastLongSet keys) {
		if(keys == null || _size == 0 || _keySet != null
				&& (keys == _keySet || keys == _keySet._unmodifiable))
			return false;
		final int length = _keys.length;
		boolean modified = false;
		for(int i = -1; ++i < length;) {
			if(_state[i] == OCCUPIED && !keys.contains(_keys[i])) {
				removeAt(i);
				modified = true;
			}
		}
		return modified;
	}
	/**
	 * {@inheritDoc}
	 */
	public void clear() {
		if(_used == 0)
			return;
		final int length = _state.length;
		for(int i = -1; ++i < length;) {
			_state[i] = FREE;
			_values[i] = null;
		}
		_size = 0;
		_used = 0;
	}
	/**
	 * {@inheritDoc}
	 */
	public void reset() {
		clear();
	}
	/**
	 * {@inheritDoc}
	 */
	public void trimToSize() {
		int minCap = DEFAULT_CAPACITY;
		while(minCap * LOAD_FACTOR <= _size && minCap < MAX_CAPACITY) {
			minCap <<= 1;
		}
		if(minCap < _keys.length) {
			rehash(minCap);
		}
		else if(_used > _size) {
			rehash(_keys.length);
		}
	}
	/**
	 * {@inheritDoc}
	 */
	public void ensureCapacity(int minCapacity) {
		ensureCapacityInternal(minCapacity);
	}
	/**
	 * Returns a newly allocated snapshot array containing all keys currently stored
	 * in this map.
	 *
	 * <p> Unlike {@link #keySet()}, the returned array is an independent copy:
	 *     subsequent modifications to this map or the array do not affect each
	 *     other, and array traversal does not support <code>remove()</code>.
	 *     Use {@link #keySet()} for a live set view or {@link #keyIterator()}
	 *     for zero-allocation iteration.</p>
	 *
	 * @return a newly allocated snapshot array of all keys in this map.
	 */
	public long[] keys() {
		final long[] result = new long[_size];
		if(_size == 0)
			return result;
		final int length = _keys.length;
		for(int i = -1, j = -1; ++i < length;) {
			if(_state[i] == OCCUPIED) {
				result[++j] = _keys[i];
			}
		}
		return result;
	}
	/**
	 * Returns a newly allocated snapshot array containing all values currently stored
	 * in this map.
	 *
	 * <p> Unlike <code>java.util.Map.values()</code>, which returns a live
	 *     <code>Collection</code> view, this method returns an independent snapshot
	 *     array symmetric with {@link #keys()}: subsequent modifications to this
	 *     map or the array do not affect each other, and array traversal does not
	 *     support <code>remove()</code>. Use {@link #valueIterator()} or
	 *     {@link #entryIterator()} / {@link #entrySet()} for live, zero-allocation
	 *     iteration.</p>
	 *
	 * @return a newly allocated snapshot array of all values in this map.
	 */
	public Object[] values() {
		final Object[] result = new Object[_size];
		if(_size == 0)
			return result;
		final int length = _keys.length;
		for(int i = -1, j = -1; ++i < length;) {
			if(_state[i] == OCCUPIED) {
				result[++j] = _values[i];
			}
		}
		return result;
	}
	/**
	 * Returns a live {@link FastLongSet} view of the keys contained in this map.
	 * The set is backed by the map, so changes to the map are reflected in the
	 * set, and vice-versa. The set supports element removal, which removes the
	 * corresponding mapping from this map, via {@link FastLongIterator#remove},
	 * {@link FastLongSet#remove(long)}, {@link FastLongSet#removeElement(long)},
	 * {@link FastLongSet#removeAll(long[])}, {@link FastLongSet#removeAll(FastLongSet)},
	 * {@link FastLongSet#retainAll(FastLongSet)}, and {@link FastLongSet#clear}.
	 * It does not support {@link FastLongSet#add(long)} or
	 * {@link FastLongSet#addAll(FastLongSet)}.
	 *
	 * @return a live {@link FastLongSet} view of this map's keys.
	 */
	public FastLongSet keySet() {
		if(_keySet == null) {
			MemoryArea.getMemoryArea(this).executeInArea(new Runnable() {
				public final void run() {
					_keySet = new KeySet(FastLongObjectMap.this);
				}
			});
		}
		return _keySet;
	}
	/**
	 * Returns a live, non-boxing {@link EntrySet} view over the mappings
	 * contained in this map.
	 *
	 * @return a live {@link EntrySet} view over this map's mappings.
	 */
	public EntrySet/*<V>*/ entrySet() {
		if(_entrySet == null) {
			MemoryArea.getMemoryArea(this).executeInArea(new Runnable() {
				public final void run() {
					_entrySet = new EntrySetImpl/*<V>*/(FastLongObjectMap.this);
				}
			});
		}
		return _entrySet;
	}
	/**
	 * {@inheritDoc}
	 */
	public FastPrimitiveIterator/*FastLongIterator*/ keyIterator() {
		return new KeyIterator(this);
	}
	/**
	 * Returns an iterator over the values in this map.
	 *
	 * @return an iterator over this map's values.
	 */
	public Iterator/*<V>*/ valueIterator() {
		return new ValueIterator/*<V>*/(this);
	}
	/**
	 * Returns a live pooled cursor iterating directly over this map's entries
	 * (allocated on the stack when executed in a
	 * {@link _templates.javolution.context.StackContext StackContext}).
	 *
	 * @return a direct {@link EntryIterator} over this map's entries.
	 */
	public EntryIterator/*<V>*/ entryIterator() {
		return EntryIteratorImpl.valueOf(this);
	}
	/**
	 * {@inheritDoc}
	 */
	public FastPrimitiveMap/*FastLongObjectMap<V>*/ unmodifiable() {
		if(_unmodifiable == null) {
			MemoryArea.getMemoryArea(this).executeInArea(new Runnable() {
				public final void run() {
					_unmodifiable = new Unmodifiable/*<V>*/(
							FastLongObjectMap.this);
				}
			});
		}
		return (FastPrimitiveMap/*FastLongObjectMap<V>*/) _unmodifiable;
	}
	/**
	 * {@inheritDoc}
	 */
	public FastPrimitiveMap/*FastLongObjectMap<V>*/ shared() {
		return new Shared/*<V>*/(this);
	}
	/**
	 * Returns a copy of this map.
	 *
	 * @return a clone of this instance.
	 * @throws CloneNotSupportedException if cloning is not supported.
	 */
	public Object/*FastLongObjectMap<V>*/ clone()
			throws CloneNotSupportedException {
		/*@JVM-1.1+@
		if(true) {
			final FastLongObjectMap c = (FastLongObjectMap) super.clone();
			c._keys = new long[_keys.length];
			c._values = new Object[_values.length];
			c._state = new byte[_state.length];
			System.arraycopy(_keys, 0, c._keys, 0, _keys.length);
			System.arraycopy(_values, 0, c._values, 0, _values.length);
			System.arraycopy(_state, 0, c._state, 0, _state.length);
			c._mask = _mask;
			c._threshold = _threshold;
			c._used = _used;
			c._size = _size;
			c._unmodifiable = null;
			c._keySet = null;
			c._entrySet = null;
			return c;
		}
		/**/
		throw new UnsupportedOperationException("J2ME Not Supported Yet");
	}
	private final void writeObject(ObjectOutputStream s) throws IOException {
		s.defaultWriteObject();
		s.writeInt(_size);
		if(_size == 0 || _keys == null)
			return;
		final int length = _keys.length;
		for(int i = -1; ++i < length;) {
			if(_state[i] == OCCUPIED) {
				s.writeLong(_keys[i]);
				s.writeObject(_values[i]);
			}
		}
	}
	private final void readObject(ObjectInputStream s)
			throws IOException, ClassNotFoundException {
		s.defaultReadObject();
		final int count = s.readInt();
		initCapacity(capacityForSize(count));
		_size = 0;
		_used = 0;
		for(int i = -1; ++i < count;) {
			putEntry(s.readLong(), s.readObject());
		}
	}
	/**
	 * Compares the specified object with this map for equality.
	 *
	 * @param o the object to be compared for equality with this map.
	 * @return <code>true</code> if the specified object is equal to this map.
	 */
	public boolean equals(Object o) {
		if(this == o)
			return true;
		if(!(o instanceof FastLongObjectMap))
			return false;
		final FastLongObjectMap/*<?>*/ that = (FastLongObjectMap/*<?>*/) o;
		if(_size != that.size())
			return false;
		if(_size == 0)
			return true;
		final int length = _keys.length;
		for(int i = -1; ++i < length;) {
			if(_state[i] == OCCUPIED) {
				final long key = _keys[i];
				if(!that.containsKey(key)
						|| !equalsValue(_values[i], that.get(key)))
					return false;
			}
		}
		return true;
	}
	/**
	 * Returns the hash code value for this map.
	 *
	 * @return the hash code value for this map.
	 */
	public int hashCode() {
		if(_size == 0)
			return 0;
		int h = 0;
		final int length = _keys.length;
		for(int i = -1; ++i < length;) {
			if(_state[i] == OCCUPIED) {
				final long k = _keys[i];
				final Object val = _values[i];
				h += (int) (k ^ k >>> 32)
						^ (val == null || val == this ? 0 : val.hashCode());
			}
		}
		return h;
	}
	/**
	 * Returns a string representation of this map.
	 *
	 * @return a string representation of this map.
	 */
	public String toString() {
		if(_size == 0)
			return "{}";
		final StringBuffer/*StringBuilder*/ sb = new StringBuffer/*StringBuilder*/();
		sb.append('{');
		boolean first = true;
		final int length = _keys.length;
		for(int i = -1; ++i < length;) {
			if(_state[i] == OCCUPIED) {
				if(!first) {
					sb.append(',').append(' ');
				}
				final Object val = _values[i];
				sb.append(_keys[i]).append('=')
						.append(val == this ? "(this Map)" : val);
				first = false;
			}
		}
		return sb.append('}').toString();
	}
	/**
	 * A key-value mapping (flyweight cursor handle) in a {@link FastLongObjectMap}.
	 *
	 * <p> <b>Note:</b> To eliminate per-entry heap allocation, implementations
	 *     reuse a single flyweight {@link Entry} instance across
	 *     {@link EntryIterator#next()} calls. Callers must not retain a
	 *     reference to an {@link Entry} across subsequent iterations.</p>
	 */
	public static interface Entry/*<V>*/ {
		/**
		 * Returns the key corresponding to this entry.
		 *
		 * @return the key corresponding to this entry.
		 */
		public long getKey();
		/**
		 * Returns the value corresponding to this entry.
		 *
		 * @return the value corresponding to this entry.
		 */
		public Object/*{V}*/ getValue();
		/**
		 * Replaces the value corresponding to this entry with the specified
		 * value.
		 *
		 * @param value new value to be stored in this entry.
		 * @return old value corresponding to the entry.
		 * @throws UnsupportedOperationException if this view is unmodifiable.
		 */
		public Object/*{V}*/ setValue(Object/*{V}*/ value);
	}
	/**
	 * A reusable pooled cursor iterating directly over key-value entries in a
	 * {@link FastLongObjectMap}.
	 */
	public static interface EntryIterator/*<V>*/ extends FastPrimitiveIterator {
		/**
		 * Returns <code>true</code> if the iteration has more entries.
		 *
		 * @return <code>true</code> if the iteration has more entries.
		 */
		public boolean hasNext();
		/**
		 * Advances the cursor to the next entry and returns a flyweight
		 * {@link Entry} handle representing the current mapping.
		 *
		 * @return the current {@link Entry} flyweight handle.
		 * @throws NoSuchElementException if the iteration has no more entries.
		 */
		public Entry/*<V>*/ next();
		/**
		 * Removes the last entry returned by this cursor from the backing map.
		 *
		 * @throws IllegalStateException if {@link #next()} has not been called
		 *         or {@link #remove()} has already been called for the current entry.
		 * @throws UnsupportedOperationException if this view is unmodifiable.
		 */
		public void remove();
	}
	/**
	 * A non-boxing live set view over the key-value mappings in a {@link FastLongObjectMap}.
	 */
	public static interface EntrySet/*<V>*/ {
		/**
		 * Returns the number of entries in this view.
		 *
		 * @return the number of entries in this map.
		 */
		public int size();
		/**
		 * Returns <code>true</code> if this view contains no entries.
		 *
		 * @return <code>true</code> if this map is empty; <code>false</code> otherwise.
		 */
		public boolean isEmpty();
		/**
		 * Returns <code>true</code> if this view contains the specified
		 * key-value mapping.
		 *
		 * @param key the key whose mapping is to be tested.
		 * @param value the value expected to be associated with <code>key</code>.
		 * @return <code>true</code> if this map maps <code>key</code> to <code>value</code>.
		 */
		public boolean contains(long key, Object value);
		/**
		 * Removes the entry for the specified key only if it is currently mapped
		 * to the specified value.
		 *
		 * @param key the key whose mapping is to be removed.
		 * @param value the expected value currently associated with <code>key</code>.
		 * @return <code>true</code> if the entry was removed.
		 * @throws UnsupportedOperationException if this view is unmodifiable.
		 */
		public boolean remove(long key, Object value);
		/**
		 * Removes all entries from this view (and its backing map).
		 *
		 * @throws UnsupportedOperationException if this view is unmodifiable.
		 */
		public void clear();
		/**
		 * Returns a pooled {@link EntryIterator} over the entries in this view.
		 *
		 * @return an {@link EntryIterator} over this map's entries.
		 */
		public EntryIterator/*<V>*/ iterator();
	}
	private static final class KeyIterator implements FastLongIterator {
		private final FastLongObjectMap _map;
		private int _cursor;
		private long _lastKey;
		private boolean _canRemove;
		private KeyIterator(FastLongObjectMap map) {
			_map = map;
			if(map._size == 0) {
				_cursor = map._keys.length;
				return;
			}
			advance();
		}
		private final void advance() {
			for(final int length = _map._keys.length; _cursor < length
					&& _map._state[_cursor] != OCCUPIED;) {
				++_cursor;
			}
		}
		public final boolean hasNext() {
			advance();
			return _cursor < _map._keys.length;
		}
		public final long next() {
			if(!hasNext())
				throw new NoSuchElementException();
			final long key = _map._keys[_cursor++];
			_lastKey = key;
			_canRemove = true;
			advance();
			return key;
		}
		public final void remove() {
			if(!_canRemove)
				throw new IllegalStateException();
			_map.removeKey(_lastKey);
			_canRemove = false;
		}
	}
	private static final class ValueIterator/*<V>*/
			implements Iterator/*<V>*/ {
		private final FastLongObjectMap/*<V>*/ _map;
		private int _cursor;
		private long _lastKey;
		private boolean _canRemove;
		private ValueIterator(FastLongObjectMap/*<V>*/ map) {
			_map = map;
			if(map._size == 0) {
				_cursor = map._keys.length;
				return;
			}
			advance();
		}
		private final void advance() {
			for(final int length = _map._keys.length; _cursor < length
					&& _map._state[_cursor] != OCCUPIED;) {
				++_cursor;
			}
		}
		public final boolean hasNext() {
			advance();
			return _cursor < _map._keys.length;
		}
		public final Object/*{V}*/ next() {
			if(!hasNext())
				throw new NoSuchElementException();
			final int idx = _cursor++;
			_lastKey = _map._keys[idx];
			final Object/*{V}*/ val = (Object/*{V}*/) _map._values[idx];
			_canRemove = true;
			advance();
			return val;
		}
		public final void remove() {
			if(!_canRemove)
				throw new IllegalStateException();
			_map.removeKey(_lastKey);
			_canRemove = false;
		}
	}
	private static final class KeySet extends FastLongSet {
		private final FastLongObjectMap _map;
		private KeySet(FastLongObjectMap map) {
			super((Void) null);
			_map = map;
		}
		public final int size() {
			return _map.size();
		}
		public final boolean isEmpty() {
			return _map.isEmpty();
		}
		public final boolean add(long value) {
			throw new UnsupportedOperationException("Key set view");
		}
		public final boolean contains(long value) {
			return _map.containsKey(value);
		}
		public final boolean remove(long value) {
			return _map.removeKey(value);
		}
		public final boolean removeElement(long value) {
			return _map.removeKey(value);
		}
		public final void clear() {
			_map.clear();
		}
		public final void reset() {
			_map.clear();
		}
		public final void trimToSize() {
			throw new UnsupportedOperationException("Key set view");
		}
		public final void ensureCapacity(int min) {
			throw new UnsupportedOperationException("Key set view");
		}
		public final boolean addAll(long[] values) {
			throw new UnsupportedOperationException("Key set view");
		}
		public final boolean addAll(FastLongSet values) {
			throw new UnsupportedOperationException("Key set view");
		}
		public final boolean containsAll(long[] values) {
			final int length;
			if(values == null || (length = values.length) == 0)
				return true;
			if(_map.isEmpty())
				return false;
			for(int i = -1; ++i < length;) {
				if(!_map.containsKey(values[i]))
					return false;
			}
			return true;
		}
		public final boolean containsAll(FastLongSet values) {
			if(values == null || values == this || values.isEmpty())
				return true;
			if(_map.isEmpty())
				return false;
			final FastLongIterator it = (FastLongIterator) values.iterator();
			while(it.hasNext()) {
				if(!_map.containsKey(it.next()))
					return false;
			}
			return true;
		}
		public final boolean removeAll(long[] values) {
			return _map.removeAllKeys(values);
		}
		public final boolean removeAll(FastLongSet values) {
			return _map.removeAllKeys(values);
		}
		public final boolean retainAll(FastLongSet values) {
			return _map.retainAllKeys(values);
		}
		public final long[] toArray() {
			return _map.keys();
		}
		public final FastPrimitiveIterator/*FastLongIterator*/ iterator() {
			return _map.keyIterator();
		}
		public final FastPrimitiveCollection/*FastLongSet*/ shared() {
			throw new UnsupportedOperationException("Key set view");
		}
		public final Object/*FastLongSet*/ clone()
				throws CloneNotSupportedException {
			/*@JVM-1.1+@
			if(true)
				return new FastLongSet(_map.keys());
			/**/
			throw new UnsupportedOperationException("J2ME Not Supported Yet");
		}
		public final boolean equals(Object o) {
			if(this == o)
				return true;
			if(!(o instanceof FastLongSet))
				return false;
			final FastLongSet that = (FastLongSet) o;
			if(_map.size() != that.size())
				return false;
			return containsAll(that);
		}
		public final int hashCode() {
			if(_map.isEmpty())
				return 0;
			int h = 0;
			final FastLongIterator it = (FastLongIterator) _map.keyIterator();
			while(it.hasNext()) {
				final long val = it.next();
				h += (int) (val ^ val >>> 32);
			}
			return h;
		}
		public final String toString() {
			if(_map.isEmpty())
				return "[]";
			final StringBuffer/*StringBuilder*/ sb = new StringBuffer/*StringBuilder*/();
			sb.append('[');
			boolean first = true;
			final FastLongIterator it = (FastLongIterator) _map.keyIterator();
			while(it.hasNext()) {
				if(!first) {
					sb.append(',').append(' ');
				}
				sb.append(it.next());
				first = false;
			}
			return sb.append(']').toString();
		}
	}
	private static final class EntrySetImpl/*<V>*/ implements EntrySet/*<V>*/ {
		private final FastLongObjectMap/*<V>*/ _map;
		private EntrySetImpl(FastLongObjectMap/*<V>*/ map) {
			_map = map;
		}
		public final int size() {
			return _map.size();
		}
		public final boolean isEmpty() {
			return _map.isEmpty();
		}
		public final boolean contains(long key, Object value) {
			return _map.containsEntry(key, value);
		}
		public final boolean remove(long key, Object value) {
			return _map.removeEntry(key, value);
		}
		public final void clear() {
			_map.clear();
		}
		public final EntryIterator/*<V>*/ iterator() {
			return _map.entryIterator();
		}
		public final boolean equals(Object o) {
			if(o == this)
				return true;
			if(o instanceof EntrySetImpl)
				return _map.equals(((EntrySetImpl) o)._map);
			if(o instanceof UnmodifiableEntrySet)
				return _map.equals(((UnmodifiableEntrySet) o)._map);
			if(!(o instanceof EntrySet))
				return false;
			final EntrySet that = (EntrySet) o;
			if(size() != that.size())
				return false;
			for(final EntryIterator /*<V>*/ it = iterator(); it.hasNext();) {
				final Entry/*<V>*/ entry = it.next();
				if(!that.contains(entry.getKey(), entry.getValue()))
					return false;
			}
			return true;
		}
		public final int hashCode() {
			return _map.hashCode();
		}
		public final String toString() {
			return _map.toString();
		}
	}
	private static final class UnmodifiableEntrySet
			/*<V>*/ implements EntrySet/*<V>*/ {
		private final FastLongObjectMap/*<V>*/ _map;
		private UnmodifiableEntrySet(FastLongObjectMap/*<V>*/ map) {
			_map = map;
		}
		public final int size() {
			return _map.size();
		}
		public final boolean isEmpty() {
			return _map.isEmpty();
		}
		public final boolean contains(long key, Object value) {
			return _map.containsEntry(key, value);
		}
		public final boolean remove(long key, Object value) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final void clear() {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final EntryIterator/*<V>*/ iterator() {
			return UnmodifiableEntryIterator.valueOf(_map.entryIterator());
		}
		public final boolean equals(Object o) {
			if(o == this)
				return true;
			if(o instanceof UnmodifiableEntrySet)
				return _map.equals(((UnmodifiableEntrySet) o)._map);
			if(o instanceof EntrySetImpl)
				return _map.equals(((EntrySetImpl) o)._map);
			if(!(o instanceof EntrySet))
				return false;
			final EntrySet that = (EntrySet) o;
			if(size() != that.size())
				return false;
			for(final EntryIterator /*<V>*/ it = iterator(); it.hasNext();) {
				final Entry/*<V>*/ entry = it.next();
				if(!that.contains(entry.getKey(), entry.getValue()))
					return false;
			}
			return true;
		}
		public final int hashCode() {
			return _map.hashCode();
		}
		public final String toString() {
			return _map.toString();
		}
	}
	private static final class EntryIteratorImpl/*<V>*/
			implements EntryIterator/*<V>*/, Entry/*<V>*/ {
		private static final ObjectFactory FACTORY = new ObjectFactory() {
			protected final Object create() {
				return new EntryIteratorImpl();
			}
			protected final void cleanup(Object obj) {
				final EntryIteratorImpl it = (EntryIteratorImpl) obj;
				it._map = null;
				it._lastValue = null;
			}
		};
		private FastLongObjectMap/*<V>*/ _map;
		private Object/*{V}*/ _lastValue;
		private int _cursor;
		private int _lastIdx;
		private long _lastKey;
		private boolean _hasEntry;
		private boolean _canRemove;
		private EntryIteratorImpl() {}
		private EntryIteratorImpl(FastLongObjectMap/*<V>*/ map) {
			_map = map;
			_lastIdx = -1;
			if(map._size == 0) {
				_cursor = map._keys.length;
				return;
			}
			advance();
		}
		public final boolean hasNext() {
			advance();
			return _cursor < _map._keys.length;
		}
		public final Entry/*<V>*/ next() {
			advance();
			if(_cursor >= _map._keys.length)
				throw new NoSuchElementException();
			final int idx = _cursor++;
			_lastIdx = idx;
			_lastKey = _map._keys[idx];
			_lastValue = (Object/*{V}*/) _map._values[idx];
			_hasEntry = true;
			_canRemove = true;
			advance();
			return this;
		}
		public final void remove() {
			if(!_canRemove)
				throw new IllegalStateException();
			final int idx = locate();
			if(idx >= 0) {
				_map.removeAt(idx);
			}
			_lastIdx = -1;
			_canRemove = false;
		}
		public final long getKey() {
			if(!_hasEntry)
				throw new IllegalStateException();
			return _lastKey;
		}
		public final Object/*{V}*/ getValue() {
			if(!_hasEntry)
				throw new IllegalStateException();
			if(_canRemove) {
				final int idx = locate();
				if(idx >= 0)
					return _lastValue = (Object/*{V}*/) _map._values[idx];
			}
			return _lastValue;
		}
		public final Object/*{V}*/ setValue(Object/*{V}*/ value) {
			if(!_hasEntry)
				throw new IllegalStateException();
			final Object/*{V}*/ old = _lastValue;
			if(_canRemove) {
				final int idx = locate();
				if(idx >= 0) {
					final Object/*{V}*/ current = (Object/*{V}*/) _map._values[idx];
					_map._values[idx] = value;
					_lastValue = value;
					return current;
				}
			}
			_lastValue = value;
			return old;
		}
		public final boolean equals(Object o) {
			if(o == this)
				return true;
			if(!_hasEntry || !(o instanceof Entry))
				return false;
			final Entry that = (Entry) o;
			return _lastKey == that.getKey()
					&& equalsValue(getValue(), that.getValue());
		}
		public final int hashCode() {
			if(!_hasEntry)
				return super.hashCode();
			final Object val = getValue();
			return (int) (_lastKey ^ _lastKey >>> 32)
					^ (val == null || val == _map ? 0 : val.hashCode());
		}
		public final String toString() {
			if(!_hasEntry)
				return super.toString();
			final Object val = getValue();
			return _lastKey + "="
					+ (val == _map ? "(this Map)" : String.valueOf(val));
		}
		private final void advance() {
			for(final int length = _map._keys.length; _cursor < length
					&& _map._state[_cursor] != OCCUPIED;) {
				++_cursor;
			}
		}
		private final int locate() {
			if(_lastIdx >= 0 && _lastIdx < _map._keys.length
					&& _map._state[_lastIdx] == OCCUPIED
					&& _map._keys[_lastIdx] == _lastKey)
				return _lastIdx;
			return _lastIdx = _map.indexOf(_lastKey);
		}
		private static final/*<V>*/ EntryIteratorImpl/*<V>*/ valueOf(
				FastLongObjectMap/*<V>*/ map) {
			final EntryIteratorImpl/*<V>*/ it = (EntryIteratorImpl/*<V>*/) FACTORY
					.object();
			it._map = map;
			it._cursor = 0;
			it._lastIdx = -1;
			it._lastValue = null;
			it._hasEntry = false;
			it._canRemove = false;
			if(map._size == 0) {
				it._cursor = map._keys.length;
			}
			else {
				it.advance();
			}
			return it;
		}
	}
	private static final class UnmodifiableEntryIterator/*<V>*/
			implements EntryIterator/*<V>*/, Entry/*<V>*/ {
		private static final ObjectFactory FACTORY = new ObjectFactory() {
			protected final Object create() {
				return new UnmodifiableEntryIterator();
			}
			protected final void cleanup(Object obj) {
				final UnmodifiableEntryIterator it = (UnmodifiableEntryIterator) obj;
				it._it = null;
				it._entry = null;
			}
		};
		private EntryIterator/*<V>*/ _it;
		private Entry/*<V>*/ _entry;
		private UnmodifiableEntryIterator() {}
		public final boolean hasNext() {
			return _it.hasNext();
		}
		public final Entry/*<V>*/ next() {
			_entry = _it.next();
			return this;
		}
		public final void remove() {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final long getKey() {
			if(_entry == null)
				throw new IllegalStateException();
			return _entry.getKey();
		}
		public final Object/*{V}*/ getValue() {
			if(_entry == null)
				throw new IllegalStateException();
			return _entry.getValue();
		}
		public final Object/*{V}*/ setValue(Object/*{V}*/ value) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final boolean equals(Object o) {
			if(o == this)
				return true;
			if(_entry == null)
				return false;
			return _entry.equals(o);
		}
		public final int hashCode() {
			if(_entry == null)
				return super.hashCode();
			return _entry.hashCode();
		}
		public final String toString() {
			if(_entry == null)
				return super.toString();
			return _entry.toString();
		}
		private static final/*<V>*/ UnmodifiableEntryIterator/*<V>*/ valueOf(
				EntryIterator/*<V>*/ base) {
			final UnmodifiableEntryIterator/*<V>*/ it = (UnmodifiableEntryIterator/*<V>*/) FACTORY
					.object();
			it._it = base;
			it._entry = null;
			return it;
		}
	}
	private static final class Unmodifiable/*<V>*/
			extends FastLongObjectMap/*<V>*/
			implements Cloneable, Reusable, Serializable {
		private final FastLongObjectMap/*<V>*/ _map;
		private Unmodifiable(FastLongObjectMap/*<V>*/ map) {
			super((Void) null);
			_map = map;
		}
		public final int size() {
			return _map.size();
		}
		public final boolean isEmpty() {
			return _map.isEmpty();
		}
		public final Object/*{V}*/ get(long key) {
			return _map.get(key);
		}
		public final Object/*{V}*/ get(long key,
				Object/*{V}*/ valueIfKeyNotFound) {
			return _map.get(key, valueIfKeyNotFound);
		}
		public final boolean containsKey(long key) {
			return _map.containsKey(key);
		}
		public final boolean containsValue(Object value) {
			return _map.containsValue(value);
		}
		public final boolean containsEntry(long key, Object value) {
			return _map.containsEntry(key, value);
		}
		public final Object/*{V}*/ put(long key, Object/*{V}*/ value) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final Object/*{V}*/ putIfAbsent(long key, Object/*{V}*/ value) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final boolean putKeyIfAbsent(long key, Object/*{V}*/ value) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final boolean putAll(long[] keys, Object/*{V}*/[] values) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final boolean putAll(FastLongObjectMap/*<? extends V>*/ map) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final Object/*{V}*/ remove(long key) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final Object/*{V}*/ remove(long key,
				Object/*{V}*/ valueIfKeyNotFound) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final boolean removeKey(long key) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final boolean removeEntry(long key, Object value) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final boolean removeAllKeys(long[] keys) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final boolean removeAllKeys(FastLongSet keys) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final boolean retainAllKeys(FastLongSet keys) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final void clear() {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final void reset() {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final void trimToSize() {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final void ensureCapacity(int min) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final long[] keys() {
			return _map.keys();
		}
		public final Object[] values() {
			return _map.values();
		}
		public final FastLongSet keySet() {
			return (FastLongSet) _map.keySet().unmodifiable();
		}
		public final EntrySet/*<V>*/ entrySet() {
			if(_entrySet == null) {
				MemoryArea.getMemoryArea(this).executeInArea(new Runnable() {
					public final void run() {
						_entrySet = new UnmodifiableEntrySet/*<V>*/(_map);
					}
				});
			}
			return _entrySet;
		}
		public final FastPrimitiveIterator/*FastLongIterator*/ keyIterator() {
			final FastLongIterator it = (FastLongIterator) _map.keyIterator();
			return new FastLongIterator() {
				public final boolean hasNext() {
					return it.hasNext();
				}
				public final long next() {
					return it.next();
				}
				public final void remove() {
					throw new UnsupportedOperationException("Unmodifiable");
				}
			};
		}
		public final Iterator/*<V>*/ valueIterator() {
			final Iterator/*<V>*/ it = _map.valueIterator();
			return new Iterator/*<V>*/() {
				public final boolean hasNext() {
					return it.hasNext();
				}
				public final Object/*{V}*/ next() {
					return it.next();
				}
				public final void remove() {
					throw new UnsupportedOperationException("Unmodifiable");
				}
			};
		}
		public final EntryIterator/*<V>*/ entryIterator() {
			return UnmodifiableEntryIterator.valueOf(_map.entryIterator());
		}
		public final FastPrimitiveMap/*FastLongObjectMap<V>*/ unmodifiable() {
			return this;
		}
		public final FastPrimitiveMap/*FastLongObjectMap<V>*/ shared() {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final Object/*FastLongObjectMap<V>*/ clone()
				throws CloneNotSupportedException {
			return _map.clone();
		}
		public final boolean equals(Object o) {
			return _map.equals(o);
		}
		public final int hashCode() {
			return _map.hashCode();
		}
		public final String toString() {
			return _map.toString();
		}
	}
	private static final class Shared/*<V>*/ extends FastLongObjectMap/*<V>*/
			implements Cloneable, Reusable, Serializable {
		private final FastLongObjectMap/*<V>*/ _map;
		private final ReadWriteLock _lock;
		private Shared(FastLongObjectMap/*<V>*/ map) {
			super((Void) null);
			_map = map;
			_lock = new ReentrantWriterPreferenceReadWriteLock();
		}
		public final int size() {
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync r = _lock.readLock();
				for(;;) {
					try {
						r.acquire();
						try {
							return _map.size();
						}
						finally {
							r.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
		}
		public final boolean isEmpty() {
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync r = _lock.readLock();
				for(;;) {
					try {
						r.acquire();
						try {
							return _map.isEmpty();
						}
						finally {
							r.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
		}
		public final Object/*{V}*/ get(long key) {
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync r = _lock.readLock();
				for(;;) {
					try {
						r.acquire();
						try {
							return _map.get(key);
						}
						finally {
							r.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
		}
		public final Object/*{V}*/ get(long key,
				Object/*{V}*/ valueIfKeyNotFound) {
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync r = _lock.readLock();
				for(;;) {
					try {
						r.acquire();
						try {
							return _map.get(key, valueIfKeyNotFound);
						}
						finally {
							r.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
		}
		public final boolean containsKey(long key) {
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync r = _lock.readLock();
				for(;;) {
					try {
						r.acquire();
						try {
							return _map.containsKey(key);
						}
						finally {
							r.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
		}
		public final boolean containsValue(Object value) {
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync r = _lock.readLock();
				for(;;) {
					try {
						r.acquire();
						try {
							return _map.containsValue(value);
						}
						finally {
							r.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
		}
		public final boolean containsEntry(long key, Object value) {
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync r = _lock.readLock();
				for(;;) {
					try {
						r.acquire();
						try {
							return _map.containsEntry(key, value);
						}
						finally {
							r.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
		}
		public final Object/*{V}*/ put(long key, Object/*{V}*/ value) {
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync w = _lock.writeLock();
				for(;;) {
					try {
						w.acquire();
						try {
							return _map.put(key, value);
						}
						finally {
							w.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
		}
		public final Object/*{V}*/ putIfAbsent(long key, Object/*{V}*/ value) {
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync w = _lock.writeLock();
				for(;;) {
					try {
						w.acquire();
						try {
							return _map.putIfAbsent(key, value);
						}
						finally {
							w.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
		}
		public final boolean putKeyIfAbsent(long key, Object/*{V}*/ value) {
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync w = _lock.writeLock();
				for(;;) {
					try {
						w.acquire();
						try {
							return _map.putKeyIfAbsent(key, value);
						}
						finally {
							w.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
		}
		public final boolean putAll(long[] keys, Object/*{V}*/[] values) {
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync w = _lock.writeLock();
				for(;;) {
					try {
						w.acquire();
						try {
							return _map.putAll(keys, values);
						}
						finally {
							w.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
		}
		public final boolean putAll(FastLongObjectMap/*<? extends V>*/ map) {
			if(map == null || map == this)
				return false;
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync w = _lock.writeLock();
				for(;;) {
					try {
						w.acquire();
						try {
							return _map.putAll(map);
						}
						finally {
							w.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
		}
		public final Object/*{V}*/ remove(long key) {
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync w = _lock.writeLock();
				for(;;) {
					try {
						w.acquire();
						try {
							return _map.remove(key);
						}
						finally {
							w.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
		}
		public final Object/*{V}*/ remove(long key,
				Object/*{V}*/ valueIfKeyNotFound) {
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync w = _lock.writeLock();
				for(;;) {
					try {
						w.acquire();
						try {
							return _map.remove(key, valueIfKeyNotFound);
						}
						finally {
							w.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
		}
		public final boolean removeKey(long key) {
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync w = _lock.writeLock();
				for(;;) {
					try {
						w.acquire();
						try {
							return _map.removeKey(key);
						}
						finally {
							w.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
		}
		public final boolean removeEntry(long key, Object value) {
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync w = _lock.writeLock();
				for(;;) {
					try {
						w.acquire();
						try {
							return _map.removeEntry(key, value);
						}
						finally {
							w.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
		}
		public final boolean removeAllKeys(long[] keys) {
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync w = _lock.writeLock();
				for(;;) {
					try {
						w.acquire();
						try {
							return _map.removeAllKeys(keys);
						}
						finally {
							w.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
		}
		public final boolean removeAllKeys(FastLongSet keys) {
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync w = _lock.writeLock();
				for(;;) {
					try {
						w.acquire();
						try {
							if(keys == null)
								return false;
							if(_keySet != null && (keys == _keySet
									|| keys == _keySet._unmodifiable)) {
								if(_map.isEmpty())
									return false;
								_map.clear();
								return true;
							}
							return _map.removeAllKeys(keys);
						}
						finally {
							w.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
		}
		public final boolean retainAllKeys(FastLongSet keys) {
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync w = _lock.writeLock();
				for(;;) {
					try {
						w.acquire();
						try {
							if(keys == null
									|| _keySet != null && (keys == _keySet
											|| keys == _keySet._unmodifiable))
								return false;
							return _map.retainAllKeys(keys);
						}
						finally {
							w.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
		}
		public final void clear() {
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync w = _lock.writeLock();
				for(;;) {
					try {
						w.acquire();
						try {
							_map.clear();
							return;
						}
						finally {
							w.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
		}
		public final void reset() {
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync w = _lock.writeLock();
				for(;;) {
					try {
						w.acquire();
						try {
							_map.reset();
							return;
						}
						finally {
							w.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
		}
		public final void trimToSize() {
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync w = _lock.writeLock();
				for(;;) {
					try {
						w.acquire();
						try {
							_map.trimToSize();
							return;
						}
						finally {
							w.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
		}
		public final void ensureCapacity(int min) {
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync w = _lock.writeLock();
				for(;;) {
					try {
						w.acquire();
						try {
							_map.ensureCapacity(min);
							return;
						}
						finally {
							w.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
		}
		public final long[] keys() {
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync r = _lock.readLock();
				for(;;) {
					try {
						r.acquire();
						try {
							return _map.keys();
						}
						finally {
							r.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
		}
		public final Object[] values() {
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync r = _lock.readLock();
				for(;;) {
					try {
						r.acquire();
						try {
							return _map.values();
						}
						finally {
							r.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
		}
		public final FastLongSet keySet() {
			if(_keySet == null) {
				MemoryArea.getMemoryArea(this).executeInArea(new Runnable() {
					public final void run() {
						_keySet = new KeySet(Shared.this);
					}
				});
			}
			return _keySet;
		}
		public final EntrySet/*<V>*/ entrySet() {
			if(_entrySet == null) {
				MemoryArea.getMemoryArea(this).executeInArea(new Runnable() {
					public final void run() {
						_entrySet = new EntrySetImpl/*<V>*/(Shared.this);
					}
				});
			}
			return _entrySet;
		}
		public final FastPrimitiveIterator/*FastLongIterator*/ keyIterator() {
			FastLongIterator raw;
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync r = _lock.readLock();
				for(;;) {
					try {
						r.acquire();
						try {
							raw = (FastLongIterator) _map.keyIterator();
							break;
						}
						finally {
							r.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
			final FastLongIterator it = raw;
			return new FastLongIterator() {
				public final boolean hasNext() {
					boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
					try {
						final Sync r = _lock.readLock();
						for(;;) {
							try {
								r.acquire();
								try {
									return it.hasNext();
								}
								finally {
									r.release();
								}
							}
							catch(final InterruptedException ex) {
								wasInterrupted = true;
							}
						}
					}
					finally {
						if(wasInterrupted) {
							Thread.currentThread().interrupt();
						}
					}
				}
				public final long next() {
					boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
					try {
						final Sync r = _lock.readLock();
						for(;;) {
							try {
								r.acquire();
								try {
									return it.next();
								}
								finally {
									r.release();
								}
							}
							catch(final InterruptedException ex) {
								wasInterrupted = true;
							}
						}
					}
					finally {
						if(wasInterrupted) {
							Thread.currentThread().interrupt();
						}
					}
				}
				public final void remove() {
					boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
					try {
						final Sync w = _lock.writeLock();
						for(;;) {
							try {
								w.acquire();
								try {
									it.remove();
									return;
								}
								finally {
									w.release();
								}
							}
							catch(final InterruptedException ex) {
								wasInterrupted = true;
							}
						}
					}
					finally {
						if(wasInterrupted) {
							Thread.currentThread().interrupt();
						}
					}
				}
			};
		}
		public final Iterator/*<V>*/ valueIterator() {
			Iterator/*<V>*/ raw;
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync r = _lock.readLock();
				for(;;) {
					try {
						r.acquire();
						try {
							raw = _map.valueIterator();
							break;
						}
						finally {
							r.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
			final Iterator/*<V>*/ it = raw;
			return new Iterator/*<V>*/() {
				public final boolean hasNext() {
					boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
					try {
						final Sync r = _lock.readLock();
						for(;;) {
							try {
								r.acquire();
								try {
									return it.hasNext();
								}
								finally {
									r.release();
								}
							}
							catch(final InterruptedException ex) {
								wasInterrupted = true;
							}
						}
					}
					finally {
						if(wasInterrupted) {
							Thread.currentThread().interrupt();
						}
					}
				}
				public final Object/*{V}*/ next() {
					boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
					try {
						final Sync r = _lock.readLock();
						for(;;) {
							try {
								r.acquire();
								try {
									return it.next();
								}
								finally {
									r.release();
								}
							}
							catch(final InterruptedException ex) {
								wasInterrupted = true;
							}
						}
					}
					finally {
						if(wasInterrupted) {
							Thread.currentThread().interrupt();
						}
					}
				}
				public final void remove() {
					boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
					try {
						final Sync w = _lock.writeLock();
						for(;;) {
							try {
								w.acquire();
								try {
									it.remove();
									return;
								}
								finally {
									w.release();
								}
							}
							catch(final InterruptedException ex) {
								wasInterrupted = true;
							}
						}
					}
					finally {
						if(wasInterrupted) {
							Thread.currentThread().interrupt();
						}
					}
				}
			};
		}
		public final EntryIterator/*<V>*/ entryIterator() {
			return new SharedEntryIterator();
		}
		public final FastPrimitiveMap/*FastLongObjectMap<V>*/ unmodifiable() {
			if(_unmodifiable == null) {
				MemoryArea.getMemoryArea(this).executeInArea(new Runnable() {
					public final void run() {
						_unmodifiable = new Unmodifiable/*<V>*/(Shared.this);
					}
				});
			}
			return (FastPrimitiveMap/*FastLongObjectMap<V>*/) _unmodifiable;
		}
		public final FastPrimitiveMap/*FastLongObjectMap<V>*/ shared() {
			return this;
		}
		public final Object/*FastLongObjectMap<V>*/ clone()
				throws CloneNotSupportedException {
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync r = _lock.readLock();
				for(;;) {
					try {
						r.acquire();
						try {
							return _map.clone();
						}
						finally {
							r.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
		}
		public final boolean equals(Object o) {
			if(this == o)
				return true;
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync r = _lock.readLock();
				for(;;) {
					try {
						r.acquire();
						try {
							return _map.equals(o);
						}
						finally {
							r.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
		}
		public final int hashCode() {
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync r = _lock.readLock();
				for(;;) {
					try {
						r.acquire();
						try {
							return _map.hashCode();
						}
						finally {
							r.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
		}
		public final String toString() {
			boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
			try {
				final Sync r = _lock.readLock();
				for(;;) {
					try {
						r.acquire();
						try {
							return _map.toString();
						}
						finally {
							r.release();
						}
					}
					catch(final InterruptedException ex) {
						wasInterrupted = true;
					}
				}
			}
			finally {
				if(wasInterrupted) {
					Thread.currentThread().interrupt();
				}
			}
		}
		private final class SharedEntryIterator
				implements EntryIterator/*<V>*/, Entry/*<V>*/ {
			private final EntryIteratorImpl/*<V>*/ _it;
			private SharedEntryIterator() {
				EntryIteratorImpl/*<V>*/ raw;
				boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
				try {
					final Sync r = _lock.readLock();
					for(;;) {
						try {
							r.acquire();
							try {
								raw = new EntryIteratorImpl/*<V>*/(_map);
								break;
							}
							finally {
								r.release();
							}
						}
						catch(final InterruptedException ex) {
							wasInterrupted = true;
						}
					}
				}
				finally {
					if(wasInterrupted) {
						Thread.currentThread().interrupt();
					}
				}
				_it = raw;
			}
			public final boolean hasNext() {
				boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
				try {
					final Sync r = _lock.readLock();
					for(;;) {
						try {
							r.acquire();
							try {
								return _it.hasNext();
							}
							finally {
								r.release();
							}
						}
						catch(final InterruptedException ex) {
							wasInterrupted = true;
						}
					}
				}
				finally {
					if(wasInterrupted) {
						Thread.currentThread().interrupt();
					}
				}
			}
			public final Entry/*<V>*/ next() {
				boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
				try {
					final Sync r = _lock.readLock();
					for(;;) {
						try {
							r.acquire();
							try {
								_it.next();
								return this;
							}
							finally {
								r.release();
							}
						}
						catch(final InterruptedException ex) {
							wasInterrupted = true;
						}
					}
				}
				finally {
					if(wasInterrupted) {
						Thread.currentThread().interrupt();
					}
				}
			}
			public final void remove() {
				boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
				try {
					final Sync w = _lock.writeLock();
					for(;;) {
						try {
							w.acquire();
							try {
								_it.remove();
								return;
							}
							finally {
								w.release();
							}
						}
						catch(final InterruptedException ex) {
							wasInterrupted = true;
						}
					}
				}
				finally {
					if(wasInterrupted) {
						Thread.currentThread().interrupt();
					}
				}
			}
			public final long getKey() {
				return _it.getKey();
			}
			public final Object/*{V}*/ getValue() {
				boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
				try {
					final Sync r = _lock.readLock();
					for(;;) {
						try {
							r.acquire();
							try {
								return _it.getValue();
							}
							finally {
								r.release();
							}
						}
						catch(final InterruptedException ex) {
							wasInterrupted = true;
						}
					}
				}
				finally {
					if(wasInterrupted) {
						Thread.currentThread().interrupt();
					}
				}
			}
			public final Object/*{V}*/ setValue(Object/*{V}*/ value) {
				boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
				try {
					final Sync w = _lock.writeLock();
					for(;;) {
						try {
							w.acquire();
							try {
								return _it.setValue(value);
							}
							finally {
								w.release();
							}
						}
						catch(final InterruptedException ex) {
							wasInterrupted = true;
						}
					}
				}
				finally {
					if(wasInterrupted) {
						Thread.currentThread().interrupt();
					}
				}
			}
			public final boolean equals(Object o) {
				if(o == this)
					return true;
				if(!(o instanceof Entry))
					return false;
				long key;
				Object val;
				boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
				try {
					final Sync r = _lock.readLock();
					for(;;) {
						try {
							r.acquire();
							try {
								if(!_it._hasEntry)
									return false;
								key = _it._lastKey;
								val = _it.getValue();
								break;
							}
							finally {
								r.release();
							}
						}
						catch(final InterruptedException ex) {
							wasInterrupted = true;
						}
					}
				}
				finally {
					if(wasInterrupted) {
						Thread.currentThread().interrupt();
					}
				}
				final Entry that = (Entry) o;
				return key == that.getKey()
						&& equalsValue(val, that.getValue());
			}
			public final int hashCode() {
				long key;
				Object val;
				boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
				try {
					final Sync r = _lock.readLock();
					for(;;) {
						try {
							r.acquire();
							try {
								if(!_it._hasEntry)
									return super.hashCode();
								key = _it._lastKey;
								val = _it.getValue();
								break;
							}
							finally {
								r.release();
							}
						}
						catch(final InterruptedException ex) {
							wasInterrupted = true;
						}
					}
				}
				finally {
					if(wasInterrupted) {
						Thread.currentThread().interrupt();
					}
				}
				return (int) (key ^ key >>> 32)
						^ (val == null || val == _map || val == Shared.this ? 0
								: val.hashCode());
			}
			public final String toString() {
				long key;
				Object val;
				boolean wasInterrupted = /*@JVM-1.1+@ true ? Thread.interrupted() : /**/false;
				try {
					final Sync r = _lock.readLock();
					for(;;) {
						try {
							r.acquire();
							try {
								if(!_it._hasEntry)
									return super.toString();
								key = _it._lastKey;
								val = _it.getValue();
								break;
							}
							finally {
								r.release();
							}
						}
						catch(final InterruptedException ex) {
							wasInterrupted = true;
						}
					}
				}
				finally {
					if(wasInterrupted) {
						Thread.currentThread().interrupt();
					}
				}
				return key + "="
						+ (val == _map || val == Shared.this ? "(this Map)"
								: String.valueOf(val));
			}
		}
	}
}