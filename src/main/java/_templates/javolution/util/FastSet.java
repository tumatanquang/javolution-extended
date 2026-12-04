/*
 * Javolution - Java(TM) Solution for Real-Time and Embedded Systems
 * Copyright (C) 2006 - Javolution (http://javolution.org/)
 * All rights reserved.
 *
 * Permission to use, copy, modify, and distribute this software is
 * freely granted, provided that this notice is preserved.
 */
package _templates.javolution.util;
import _templates.java.lang.UnsupportedOperationException;
import _templates.java.lang.Void;
import _templates.java.util.Collection;
import _templates.java.util.Iterator;
import _templates.java.util.Set;
import _templates.javax.realtime.MemoryArea;
import _templates.javolution.context.ObjectFactory;
import _templates.javolution.lang.Reusable;
import _templates.javolution.text.Text;
/**
 * <p> This class represents a set collection backed by a {@link FastMap};
 *     smooth capacity increase and no rehashing ever performed.</p>
 *
 * <p> {@link FastSet}, as for any {@link FastCollection} sub-class, supports
 *     thread-safe fast iterations without using iterators. Since the
 *     underlying records are {@link FastMap.Entry} instances, values can be
 *     accessed directly without calling {@link #valueOf}:[code]
 * for(FastMap.Entry e = set.head(), end = set.tail(); (e = (FastMap.Entry) e.getNext()) != end;) {
 *     Object value = e.getKey(); // Direct access, no valueOf() needed.
 * }[/code]</p>
 *
 * <p> The generic {@link FastCollection.Record} approach is also supported:[code]
 * for(FastSet.Record r = set.head(), end = set.tail(); (r = r.getNext()) != end;) {
 *     Object value = set.valueOf(r);
 * }[/code]</p>
 *
 * @author  <a href="mailto:jean-marie@dautelle.com">Jean-Marie Dautelle</a>
 * @version 8.0.0, November 28, 2026
 */
public class FastSet/*<E>*/ extends FastCollection
		/*<E>*/ implements Set/*<E>*/, Reusable {
	/**
	 * Holds the set factory.
	 */
	private static final ObjectFactory FACTORY = new ObjectFactory() {
		public final Object create() {
			return new FastSet();
		}
	};
	/**
	 * Holds the backing map.
	 */
	private transient FastMap _map;
	/**
	 * Creates a set of small initial capacity.
	 */
	public FastSet() {
		this(new FastMap());
	}
	/**
	 * Creates a persistent set associated to the specified unique identifier
	 * (convenience method).
	 *
	 * @param id the unique identifier for this map.
	 * @throws IllegalArgumentException if the identifier is not unique.
	 * @see _templates.javolution.context.PersistentContext.Reference
	 */
	public FastSet(String id) {
		this(new FastMap(id));
	}
	/**
	 * Creates a set of specified initial capacity; unless the set size
	 * reaches the specified capacity, operations on this set will not allocate
	 * memory (no lazy object creation).
	 *
	 * @param capacity the initial capacity.
	 */
	public FastSet(int capacity) {
		this(new FastMap(capacity));
	}
	/**
	 * Creates a set containing the specified elements, in the order they
	 * are returned by the set iterator.
	 *
	 * @param elements the elements to be placed into this fast set.
	 */
	public FastSet(Set/*<? extends E>*/ elements) {
		this(new FastMap(elements.size()));
		addAll(elements);
	}
	/**
	 * Creates a set implemented using the specified map.
	 *
	 * @param map the backing map.
	 */
	public FastSet(FastMap map) {
		_map = map;
	}
	/**
	 * No-op constructor for internal view classes ({@link Unmodifiable}).
	 * Skips backing map allocation.
	 */
	private FastSet(Void unused) {}
	/**
	 * Returns a new, preallocated or {@link #recycle recycled} set instance
	 * (on the stack when executing in a {@link _templates.javolution.context.StackContext
	 * StackContext}).
	 *
	 * @return a new, preallocated or recycled set instance.
	 */
	public static FastSet newInstance() {
		return (FastSet) FACTORY.object();
	}
	/**
	 * Recycles a set {@link #newInstance() instance} immediately
	 * (on the stack when executing in a {@link _templates.javolution.context.StackContext
	 * StackContext}).
	 */
	public static void recycle(FastSet instance) {
		FACTORY.recycle(instance);
	}
	/**
	 * Returns the number of elements in this set (its cardinality).
	 *
	 * @return the number of elements in this set (its cardinality).
	 */
	public int size() {
		return _map.size();
	}
	/**
	 * Adds the specified value to this set if it is not already present.
	 *
	 * @param value the value to be added to this set.
	 * @return <code>true</code> if this set did not already contain the
	 *         specified element.
	 * @throws NullPointerException if the value is <code>null</code>.
	 */
	public boolean add(Object/*{E}*/ value) {
		return _map.put(value, value) == null;
	}
	/**
	 * Returns an iterator over the elements in this set
	 * (allocated on the stack when executed in a
	 * {@link _templates.javolution.context.StackContext StackContext}).
	 *
	 * @return an iterator over this set values.
	 */
	public Iterator/*<E>*/ iterator() {
		return _map.keySet().iterator();
	}
	// Overrides to return a set (JDK1.5+).
	public FastCollection/*FastSet<E>*/ unmodifiable() {
		if(_unmodifiable == null) {
			MemoryArea.getMemoryArea(this).executeInArea(new Runnable() {
				public final void run() {
					_unmodifiable = new Unmodifiable/*<E>*/(FastSet.this);
				}
			});
		}
		return (FastCollection/*FastSet<E>*/) _unmodifiable;
	}
	// Overrides to return a set (JDK1.5+).
	public FastCollection/*FastSet<E>*/ shared() {
		_map.shared();
		return this;
	}
	// Overrides (optimization).
	public void clear() {
		_map.clear();
	}
	// Overrides (optimization).
	public boolean contains(Object value) {
		return _map.containsKey(value);
	}
	// Overrides (optimization).
	public boolean remove(Object value) {
		return _map.remove(value) != null;
	}
	/**
	 * Sets the comparator to use for value equality.
	 *
	 * @param comparator the value comparator.
	 * @return <code>this</code>
	 */
	public FastSet/*<E>*/ setValueComparator(
			FastComparator/*<? super E>*/ comparator) {
		_map.setKeyComparator(comparator);
		return this;
	}
	// Overrides.
	public FastComparator/*<? super E>*/ getValueComparator() {
		return _map.getKeyComparator();
	}
	// Implements Reusable.
	public void reset() {
		_map.reset();
	}
	// Implements FastCollection abstract method.
	public Record/*FastMap.Entry<E,E>*/ head() {
		return _map.head();
	}
	// Implements FastCollection abstract method.
	public Record/*FastMap.Entry<E,E>*/ tail() {
		return _map.tail();
	}
	// Implements FastCollection abstract method.
	public Object/*{E}*/ valueOf(Record record) {
		return (Object/*{E}*/) ((FastMap.Entry) record).getKey();
	}
	// Implements FastCollection abstract method.
	public void delete(Record record) {
		_map.remove(((FastMap.Entry) record).getKey());
	}
	/**
	 * This inner class represents an unmodifiable view over a {@link FastSet}.
	 */
	private static final class Unmodifiable/*<E>*/ extends FastSet
			/*<E>*/ implements Set/*<E>*/, Reusable {
		private final FastSet/*<E>*/ _set;
		private Unmodifiable(FastSet/*<E>*/ set) {
			super((Void) null);
			_set = set;
		}
		public final int size() {
			return _set.size();
		}
		public final boolean add(Object/*{E}*/ value) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final Iterator/*<E>*/ iterator() {
			return UnmodifiableIterator.valueOf(_set.iterator());
		}
		public final FastCollection/*FastSet<E>*/ unmodifiable() {
			return this;
		}
		public final FastCollection/*FastSet<E>*/ shared() {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final void clear() {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final boolean contains(Object value) {
			return _set.contains(value);
		}
		public final boolean remove(Object value) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final FastSet/*<E>*/ setValueComparator(
				FastComparator/*<? super E>*/ comparator) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final FastComparator/*<? super E>*/ getValueComparator() {
			return _set.getValueComparator();
		}
		public final void reset() {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final Record/*FastMap.Entry<E,E>*/ head() {
			return _set.head();
		}
		public final Record/*FastMap.Entry<E,E>*/ tail() {
			return _set.tail();
		}
		public final Object/*{E}*/ valueOf(Record record) {
			return _set.valueOf(record);
		}
		public final void delete(Record record) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final boolean isEmpty() {
			return _set.isEmpty();
		}
		public final boolean addAll(Collection/*<? extends E>*/ values) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final boolean containsAll(Collection/*<?>*/ values) {
			return _set.containsAll(values);
		}
		public final boolean removeAll(Collection/*<?>*/ values) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final boolean retainAll(Collection/*<?>*/ values) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final Object[] toArray() {
			return _set.toArray();
		}
		public final Object/*{<T> T}*/[] toArray(Object/*{T}*/[] array) {
			return _set.toArray(array);
		}
		public final Text toText() {
			return _set.toText();
		}
		public final String toString() {
			return _set.toString();
		}
		public final boolean equals(Object obj) {
			return _set.equals(obj);
		}
		public final int hashCode() {
			return _set.hashCode();
		}
	}
}