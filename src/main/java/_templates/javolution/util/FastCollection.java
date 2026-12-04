/*
 * Javolution - Java(TM) Solution for Real-Time and Embedded Systems
 * Copyright (C) 2006 - Javolution (http://javolution.org/)
 * All rights reserved.
 *
 * Permission to use, copy, modify, and distribute this software is
 * freely granted, provided that this notice is preserved.
 */
package _templates.javolution.util;
import _templates.java.io.Serializable;
import _templates.java.lang.IllegalStateException;
import _templates.java.lang.Iterable;
import _templates.java.lang.UnsupportedOperationException;
import _templates.java.lang.Void;
import _templates.java.util.Collection;
import _templates.java.util.Iterator;
import _templates.java.util.List;
import _templates.java.util.ListIterator;
import _templates.java.util.NoSuchElementException;
import _templates.java.util.RandomAccess;
import _templates.java.util.Set;
import _templates.javax.realtime.MemoryArea;
import _templates.javolution.context.ObjectFactory;
import _templates.javolution.lang.Realtime;
import _templates.javolution.text.Text;
import _templates.javolution.xml.XMLSerializable;
/**
 * <p> This class represents collections which can quickly be iterated over
 *     (forward or backward) and which an be made {@link #shared() thread-safe}
 *     and/or {@link #unmodifiable() unmodifiable}.</p>
 *
 * <p> Fast collections can be iterated over  without creating new objects
 *     and without using {@link #iterator iterators}.[code]
 * public boolean search(Object item, FastCollection c) {
 *     for(Record r = c.head(), end = c.tail(); (r = r.getNext()) != end;) {
 *         if(item.equals(c.valueOf(r)))
 *             return true;
 *     }
 *     return false;
 * }[/code]</p>
 *
 * <p> Fast collections are thread-safe when marked {@link #shared shared}
 *     (can be read, iterated over or modified concurrently).[code]
 * public class Foo {
 *     private static final Collection<Foo> INSTANCES = new FastTable().shared();
 *     public Foo() {
 *         INSTANCES.add(this);
 *     }
 *     public static void showInstances() {
 *         for(Foo foo : INSTANCES) { // Iterations are thread-safe even if new Foo instances are added.
 *             System.out.println(foo);
 *         }
 *     }
 * }[/code]</p>
 *
 * <p> Users may provide a read-only view of any {@link FastCollection}
 *     instance using the {@link #unmodifiable()} method (the view is
 *     thread-safe if the collection is {@link #shared shared}).[code]
 * class Foo {
 *     private static final FastTable<Foo> INSTANCES = new FastTable().shared();
 *     Foo() {
 *         INSTANCES.add(this);
 *     }
 *     public static Collection<Foo> getInstances() {
 *         return INSTANCES.unmodifiable(); // Returns a public unmodifiable view over the shared collection.
 *     }
 * }[/code]</p>
 *
 * <p> Finally, {@link FastCollection} may use custom {@link #getValueComparator
 *     comparators} for element equality or ordering if the collection is
 *     ordered (e.g. <code>FastTree</code>).</p>
 *
 * @author <a href="mailto:jean-marie@dautelle.com">Jean-Marie Dautelle</a>
 * @version 8.0.0, November 30, 2026
 */
public abstract class FastCollection/*<E>*/ implements Collection/*<E>*/,
		Iterable/*<E>*/, XMLSerializable, Realtime {
	/**
	 * Holds the cached unmodifiable view (lazily created in the memory area of this collection).
	 */
	transient volatile FastCollection/*<E>*/ _unmodifiable;
	/**
	 * Default constructor.
	 */
	protected FastCollection() {}
	/**
	 * No-op constructor for internal view classes ({@link Unmodifiable}, {@link Shared}).
	 * Skips all internal data structure initialization.
	 */
	private FastCollection(Void unused) {
		// No initialization — view delegates everything to backing list.
	}
	/**
	 * Returns the number of values in this collection.
	 *
	 * @return the number of values.
	 */
	public abstract int size();
	/**
	 * Returns the head record of this collection; it is the record such as
	 * <code>head().getNext()</code> holds the first collection value.
	 *
	 * @return the head record.
	 */
	public abstract Record head();
	/**
	 * Returns the tail record of this collection; it is the record such as
	 * <code>tail().getPrevious()</code> holds the last collection value.
	 *
	 * @return the tail record.
	 */
	public abstract Record tail();
	/**
	 * Returns the collection value for the specified record.
	 *
	 * @param record the record whose current value is returned.
	 * @return the current value.
	 */
	public abstract Object/*{E}*/ valueOf(Record record);
	/**
	 * Deletes the specified record from this collection.
	 *
	 * <p> Implementation must ensure that removing a record from the
	 *     collection does not affect in any way the records preceding
	 *     the record being removed (it might affect the next records though,
	 *     e.g. in a list collection, the indices of the subsequent records
	 *     will change).</p>
	 *
	 * @param record the record to be removed.
	 * @throws UnsupportedOperationException if not supported.
	 */
	public abstract void delete(Record record);
	/**
	 * Returns the unmodifiable view associated to this collection.
	 * Attempts to modify the returned collection result in an
	 * {@link UnsupportedOperationException} being thrown.
	 *
	 * @return the unmodifiable view over this collection.
	 */
	public FastCollection/*<E>*/ unmodifiable() {
		if(_unmodifiable == null) {
			MemoryArea.getMemoryArea(this).executeInArea(new Runnable() {
				public final void run() {
					final FastCollection this$0 = FastCollection.this;
					if(this$0 instanceof List) {
						if(this$0 instanceof RandomAccess) {
							_unmodifiable = new UnmodifiableRandomAccessList/*<E>*/(
									this$0);
						}
						else {
							_unmodifiable = new UnmodifiableList/*<E>*/(this$0);
						}
					}
					else if(this$0 instanceof Set) {
						_unmodifiable = new UnmodifiableSet/*<E>*/(this$0);
					}
					else {
						_unmodifiable = new Unmodifiable/*<E>*/(this$0);
					}
				}
			});
		}
		return _unmodifiable;
	}
	/**
	 * <p> Returns a thread-safe read-write view of this collection.</p>
	 * <p> The default implementation performs synchronization on read and write.
	 *     Sub-classes may provide more efficient implementation (e.g.
	 *     only synchronizing on writes modifying the internal data structure).</p>
	 * <p> Having a shared collection does not mean that modifications made
	 *     by onethread are automatically viewed by others thread. Which in practice
	 *     is not an issue. In a well-behaved system, threads need to synchronize
	 *     only at predetermined synchronization points (the fewer the better).</p>
	 *
	 * @return a thread-safe collection.
	 */
	public FastCollection/*<E>*/ shared() {
		return new Shared(this);
	}
	/**
	 * Returns an iterator over the elements in this collection
	 * (allocated on the stack when executed in a
	 * {@link _templates.javolution.context.StackContext StackContext}).
	 *
	 * @return an iterator over this collection's elements.
	 */
	public Iterator/*<E>*/ iterator() {
		return FastIterator.valueOf(this);
	}
	/**
	 * Returns the value comparator for this collection (default
	 * {@link FastComparator#DEFAULT}).
	 *
	 * @return the comparator to use for value equality (or ordering if
	 *        the collection is ordered)
	 */
	public FastComparator/*<? super E>*/ getValueComparator() {
		return FastComparator.DEFAULT;
	}
	/**
	 * Appends the specified value to the end of this collection
	 * (optional operation).
	 *
	 * <p>Note: This default implementation always throws
	 *          <code>UnsupportedOperationException</code>.</p>
	 *
	 * @param value the value to be appended to this collection.
	 * @return <code>true</code> (as per the general contract of the
	 *         <code>Collection.add</code> method).
	 * @throws UnsupportedOperationException if not supported.
	 */
	public boolean add(Object/*{E}*/ value) {
		throw new UnsupportedOperationException();
	}
	/**
	 * Removes the first occurrence in this collection of the specified value
	 * (optional operation).
	 *
	 * @param value the value to be removed from this collection.
	 * @return <code>true</code> if this collection contained the specified
	 *         value; <code>false</code> otherwise.
	 * @throws UnsupportedOperationException if not supported.
	 */
	public boolean remove(Object value) {
		final FastComparator valueComp = getValueComparator();
		for(Record r = head(), end = tail(); (r = r.getNext()) != end;) {
			if(valueComp.areEqual(value, valueOf(r))) {
				delete(r);
				return true;
			}
		}
		return false;
	}
	/**
	 * Removes all of the values from this collection (optional operation).
	 *
	 * @throws UnsupportedOperationException if not supported.
	 */
	public void clear() {
		// Removes last record until empty.
		for(Record head = head(), r = tail().getPrevious(); r != head; r = r
				.getPrevious()) {
			delete(r);
		}
	}
	/**
	 * Indicates if this collection is empty.
	 *
	 * @return <code>true</code> if this collection contains no value;
	 *         otherwise, <code>false</code>.
	 */
	public boolean isEmpty() {
		return size() == 0;
	}
	/**
	 * Indicates if this collection contains the specified value.
	 *
	 * @param value the value whose presence in this collection
	 *        is to be tested.
	 * @return <code>true</code> if this collection contains the specified
	 *         value; otherwise, <code>false</code>.
	 */
	public boolean contains(Object value) {
		final FastComparator valueComp = getValueComparator();
		for(Record r = head(), end = tail(); (r = r.getNext()) != end;) {
			if(valueComp.areEqual(value, valueOf(r)))
				return true;
		}
		return false;
	}
	/**
	 * Appends all of the values in the specified collection to the end of
	 * this collection, in the order that they are returned by the specified
	 * collection's iterator.
	 *
	 * @param values collection whose values are to be added to this collection.
	 * @return <code>true</code> if this collection changed as a result of
	 *         the call; otherwise, <code>false</code>.
	 */
	public boolean addAll(Collection/*<? extends E>*/ values) {
		boolean modified = false;
		for(final Iterator /*<? extends E>*/ itr = values.iterator(); itr
				.hasNext();) {
			if(add(itr.next())) {
				modified = true;
			}
		}
		return modified;
	}
	/**
	 * Indicates if this collection contains all of the values of the
	 * specified collection.
	 *
	 * @param  values collection to be checked for containment in this collection.
	 * @return <code>true</code> if this collection contains all of the values
	 *         of the specified collection; otherwise, <code>false</code>.
	 */
	public boolean containsAll(Collection/*<?>*/ values) {
		for(final Iterator /*<?>*/ itr = values.iterator(); itr.hasNext();) {
			if(!contains(itr.next()))
				return false;
		}
		return true;
	}
	/**
	 * Removes from this collection all the values that are contained in the
	 * specified collection.
	 *
	 * @param values collection that defines which values will be removed from
	 *          this collection.
	 * @return <code>true</code> if this collection changed as a result of
	 *         the call; otherwise, <code>false</code>.
	 */
	public boolean removeAll(Collection/*<?>*/ values) {
		boolean modified = false;
		// Iterates from the tail and remove the record if present in c.
		for(Record head = head(), r = tail()
				.getPrevious(), previous; r != head; r = previous) {
			previous = r.getPrevious(); // Saves previous.
			if(FastCollection.contains(values, valueOf(r),
					getValueComparator())) {
				delete(r);
				modified = true;
			}
		}
		return modified;
	}
	private static final boolean contains(Collection c, Object obj,
			FastComparator cmp) {
		if(c instanceof FastCollection
				&& ((FastCollection) c).getValueComparator().equals(cmp))
			return c.contains(obj); // Direct is ok (same value comparator).
		for(final Iterator /*<?>*/ itr = c.iterator(); itr.hasNext();) {
			if(cmp.areEqual(obj, itr.next()))
				return true;
		}
		return false;
	}
	/**
	 * Retains only the values in this collection that are contained in the
	 * specified collection.
	 *
	 * @param values collection that defines which values this set will retain.
	 * @return <code>true</code> if this collection changed as a result of
	 *         the call; otherwise, <code>false</code>.
	 */
	public boolean retainAll(Collection/*<?>*/ values) {
		boolean modified = false;
		// Iterates from the tail and remove the record if not present in c.
		for(Record head = head(), r = tail()
				.getPrevious(), previous; r != head; r = previous) {
			previous = r.getPrevious(); // Saves previous.
			if(!FastCollection.contains(values, valueOf(r),
					getValueComparator())) {
				delete(r);
				modified = true;
			}
		}
		return modified;
	}
	/**
	 * Returns a new array allocated on the heap containing all of the values
	 * in this collection in proper sequence.
	 * <p> Note: To avoid heap allocation {@link #toArray(Object[])} is
	 *           recommended.</p>
	 * @return <code>toArray(new Object[size()])</code>
	 */
	public Object[] toArray() {
		return toArray(new Object[size()]);
	}
	/**
	 * Fills the specified array with the values of this collection in
	 * the proper sequence.
	 *
	 * <p> Note: Unlike standard Collection, this method does not try to resize
	 *           the array using reflection (which might not be supported) if
	 *           the array is too small. UnsupportedOperationException is raised
	 *           if the specified array is too small for this collection.</p>
	 *
	 * @param  array the array into which the values of this collection
	 *         are to be stored.
	 * @return the specified array.
	 * @throws UnsupportedOperationException if <code>array.length < size()</code>
	 */
	public Object/*{<T> T}*/[] toArray(Object/*{T}*/[] array) {
		final int length = array.length, size = size();
		if(length < size)
			throw new UnsupportedOperationException(
					"Destination array too small");
		if(length > size) {
			array[size] = null; // As per Collection contract.
		}
		int i = 0;
		final Object[] arrayView = array;
		for(Record r = head(), end = tail(); (r = r.getNext()) != end;) {
			arrayView[i++] = valueOf(r);
		}
		return array;
	}
	/**
	 * Returns the textual representation of this collection.
	 *
	 * @return this collection textual representation.
	 */
	public Text toText() {
		// We use Text concatenation instead of TextBuilder to avoid copying
		// the text representation of the record values (unknown length).
		Text text = Text.valueOf("{");
		for(Record r = head(), end = tail(); (r = r.getNext()) != end;) {
			text = text.plus(valueOf(r));
			if(r.getNext() != end) {
				text = text.plus(", ");
			}
		}
		return text.plus("}");
	}
	/**
	 * Returns the <code>String</code> representation of this
	 * {@link FastCollection}.
	 *
	 * @return <code>toText().toString()</code>
	 */
	public String toString() {
		return toText().toString();
	}
	/**
	 * Compares the specified object with this collection for equality.
	 * The default behavior is to consider two collections equal if they
	 * hold the same values and have the same iterative order if any of
	 * the collections is an ordered collection ({@link List} instances).
	 * Equality comparisons are performed using this collection
	 * {@link #getValueComparator value comparator}.
	 *
	 * @param obj the object to be compared for equality with this collection
	 * @return <code>true</code> if the specified object is a collection with
	 *         the same content and iteration order when necessary;
	 *         otherwise, <code>false</code>.
	 */
	public boolean equals(Object obj) {
		if(this instanceof List)
			return obj instanceof List ? equalsOrder((List) obj) : false;
		if(obj instanceof List)
			return false; // 'this' is not a list but obj is!
		if(!(obj instanceof Collection))
			return false; // Can only compare collections.
		final Collection that = (Collection) obj;
		return this == that || size() == that.size() && containsAll(that);
	}
	private final boolean equalsOrder(List that) {
		if(that == this)
			return true;
		if(size() != that.size())
			return false;
		final Iterator it = that.iterator();
		final FastComparator comp = getValueComparator();
		for(Record r = head(), end = tail(); (r = r.getNext()) != end;) {
			final Object o1 = valueOf(r), o2 = it.next();
			if(!comp.areEqual(o1, o2))
				return false;
		}
		return true;
	}
	/**
	 * Returns the hash code for this collection. For non-ordered collection
	 * the hashcode of this collection is the sum of the hashcode of its
	 * values.
	 *
	 * @return the hash code for this collection.
	 */
	public int hashCode() {
		if(this instanceof List)
			return hashCodeList();
		final FastComparator valueComp = getValueComparator();
		int hash = 0;
		for(Record r = head(), end = tail(); (r = r.getNext()) != end;) {
			hash += valueComp.hashCodeOf(valueOf(r));
		}
		return hash;
	}
	private final int hashCodeList() {
		final FastComparator comp = getValueComparator();
		int h = 1;
		for(Record r = head(), end = tail(); (r = r.getNext()) != end;) {
			h = 31 * h + comp.hashCodeOf(valueOf(r));
		}
		return h;
	}
	/**
	 * This interface represents the collection records which can directly be
	 * iterated over.
	 */
	public static interface Record {
		/**
		 * Returns the record before this one.
		 *
		 * @return the previous record.
		 */
		public Record getPrevious();
		/**
		 * Returns the record after this one.
		 *
		 * @return the next record.
		 */
		public Record getNext();
	}
	/**
	 * This inner class represents an unmodifiable iterator wrapper.
	 */
	static final class UnmodifiableIterator/*<E>*/
			implements Iterator/*<E>*/ {
		private static final ObjectFactory FACTORY = new ObjectFactory() {
			protected final Object create() {
				return new UnmodifiableIterator();
			}
			protected final void cleanup(Object obj) {
				((UnmodifiableIterator) obj)._it = null;
			}
		};
		private Iterator/*<E>*/ _it;
		private UnmodifiableIterator() {}
		public final boolean hasNext() {
			return _it.hasNext();
		}
		public final Object/*{E}*/ next() {
			return _it.next();
		}
		public final void remove() {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		static final/*<E>*/ UnmodifiableIterator/*<E>*/ valueOf(
				Iterator/*<E>*/ i) {
			final UnmodifiableIterator/*<E>*/ itr = (UnmodifiableIterator/*<E>*/) FACTORY
					.object();
			itr._it = i;
			return itr;
		}
	}
	/**
	 * This inner class represents an unmodifiable list iterator wrapper.
	 */
	static final class UnmodifiableListIterator/*<E>*/
			implements ListIterator/*<E>*/ {
		private static final ObjectFactory FACTORY = new ObjectFactory() {
			protected final Object create() {
				return new UnmodifiableListIterator();
			}
			protected final void cleanup(Object obj) {
				((UnmodifiableListIterator) obj)._li = null;
			}
		};
		private ListIterator/*<E>*/ _li;
		private UnmodifiableListIterator() {}
		public final boolean hasNext() {
			return _li.hasNext();
		}
		public final Object/*{E}*/ next() {
			return _li.next();
		}
		public final boolean hasPrevious() {
			return _li.hasPrevious();
		}
		public final Object/*{E}*/ previous() {
			return _li.previous();
		}
		public final int nextIndex() {
			return _li.nextIndex();
		}
		public final int previousIndex() {
			return _li.previousIndex();
		}
		public final void remove() {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final void set(Object/*{E}*/ o) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final void add(Object/*{E}*/ o) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		static final/*<E>*/ UnmodifiableListIterator/*<E>*/ valueOf(
				ListIterator/*<E>*/ i) {
			final UnmodifiableListIterator/*<E>*/ itr = (UnmodifiableListIterator/*<E>*/) FACTORY
					.object();
			itr._li = i;
			return itr;
		}
	}
	/**
	 * This inner class represents an unmodifiable view over a {@link FastCollection}.
	 */
	private static class Unmodifiable/*<E>*/ extends FastCollection/*<E>*/ {
		final FastCollection/*<E>*/ _fc;
		private Unmodifiable(FastCollection/*<E>*/ fc) {
			super((Void) null);
			_fc = fc;
		}
		// Implements abstract method.
		public final int size() {
			return _fc.size();
		}
		// Implements abstract method.
		public final Record head() {
			return _fc.head();
		}
		// Implements abstract method.
		public final Record tail() {
			return _fc.tail();
		}
		// Implements abstract method.
		public final Object/*{E}*/ valueOf(Record record) {
			return _fc.valueOf(record);
		}
		// Disallows...
		public final void delete(Record node) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		// Forwards...
		public final FastCollection/*<E>*/ unmodifiable() {
			return this;
		}
		// Disallows...
		public final FastCollection/*<E>*/ shared() {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		// Forwards...
		public final Iterator/*<E>*/ iterator() {
			return UnmodifiableIterator.valueOf(_fc.iterator());
		}
		// Forwards...
		public final FastComparator/*<? super E>*/ getValueComparator() {
			return _fc.getValueComparator();
		}
		// Disallows...
		public final boolean add(Object/*{E}*/ obj) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		// Disallows...
		public final boolean remove(Object value) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		// Disallows...
		public final void clear() {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		// Implements abstract method.
		public final boolean isEmpty() {
			return _fc.isEmpty();
		}
		// Forwards...
		public final boolean contains(Object value) {
			return _fc.contains(value);
		}
		// Disallows...
		public final boolean addAll(Collection/*<? extends E>*/ values) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		// Forwards...
		public final boolean containsAll(Collection/*<?>*/ values) {
			return _fc.containsAll(values);
		}
		// Disallows...
		public final boolean removeAll(Collection/*<?>*/ values) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		// Disallows...
		public final boolean retainAll(Collection/*<?>*/ values) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		// Forwards...
		public final Object[] toArray() {
			return _fc.toArray();
		}
		// Forwards...
		public final Object/*{<T> T}*/[] toArray(Object/*{T}*/[] array) {
			return _fc.toArray(array);
		}
		// Forwards...
		public final Text toText() {
			return _fc.toText();
		}
		// Forwards...
		public final String toString() {
			return _fc.toString();
		}
		// Forwards...
		public final boolean equals(Object obj) {
			return _fc.equals(obj);
		}
		// Forwards...
		public final int hashCode() {
			return _fc.hashCode();
		}
	}
	/**
	 * This inner class represents an unmodifiable {@link Set} view over a {@link FastCollection}.
	 */
	private static final class UnmodifiableSet/*<E>*/
			extends Unmodifiable/*<E>*/ implements Set/*<E>*/ {
		private UnmodifiableSet(FastCollection/*<E>*/ fc) {
			super(fc);
		}
	}
	/**
	 * This inner class represents an unmodifiable {@link List} view over a {@link FastCollection}.
	 */
	private static class UnmodifiableList/*<E>*/
			extends Unmodifiable/*<E>*/ implements List/*<E>*/ {
		private UnmodifiableList(FastCollection/*<E>*/ fc) {
			super(fc);
		}
		public final boolean addAll(int index,
				Collection/*<? extends E>*/ values) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final Object/*{E}*/ get(int index) {
			return (Object/*{E}*/) ((List/*<E>*/) _fc).get(index);
		}
		public final Object/*{E}*/ set(int index, Object/*{E}*/ element) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final void add(int index, Object/*{E}*/ element) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final Object/*{E}*/ remove(int index) {
			throw new UnsupportedOperationException("Unmodifiable");
		}
		public final int indexOf(Object value) {
			return ((List/*<E>*/) _fc).indexOf(value);
		}
		public final int lastIndexOf(Object value) {
			return ((List/*<E>*/) _fc).lastIndexOf(value);
		}
		public final ListIterator/*<E>*/ listIterator() {
			return UnmodifiableListIterator
					.valueOf(((List/*<E>*/) _fc).listIterator());
		}
		public final ListIterator/*<E>*/ listIterator(int index) {
			return UnmodifiableListIterator
					.valueOf(((List/*<E>*/) _fc).listIterator(index));
		}
		public final List/*<E>*/ subList(int fromIndex, int toIndex) {
			return (List/*<E>*/) ((FastCollection/*<E>*/) ((List/*<E>*/) _fc)
					.subList(fromIndex, toIndex)).unmodifiable();
		}
	}
	/**
	 * This inner class represents a random-access unmodifiable {@link List} view over a {@link FastCollection}.
	 */
	private static final class UnmodifiableRandomAccessList/*<E>*/
			extends UnmodifiableList/*<E>*/ implements RandomAccess {
		private UnmodifiableRandomAccessList(FastCollection/*<E>*/ fc) {
			super(fc);
		}
	}
	/**
	 * This inner class represents a thread safe view (read-write) over the
	 * collection.
	 */
	private static final class Shared/*<E>*/ extends FastCollection
			/*<E>*/ implements Collection/*<E>*/, Serializable {
		private final FastCollection/*<E>*/ _fc; // Backing FastCollection
		private final Object _mutex; // Object on which to synchronize
		private Shared(FastCollection/*<E>*/ fc) {
			super((Void) null);
			_fc = fc;
			_mutex = this;
		}
		public final int size() {
			synchronized(_mutex) {
				return _fc.size();
			}
		}
		public final Record head() {
			synchronized(_mutex) {
				return _fc.head();
			}
		}
		public final Record tail() {
			synchronized(_mutex) {
				return _fc.tail();
			}
		}
		public final Object/*{E}*/ valueOf(Record record) {
			synchronized(_mutex) {
				return (Object/*{E}*/) _fc.valueOf(record);
			}
		}
		public final void delete(Record record) {
			synchronized(_mutex) {
				_fc.delete(record);
			}
		}
		public final FastCollection/*<E>*/ unmodifiable() {
			if(_unmodifiable == null) {
				MemoryArea.getMemoryArea(this).executeInArea(new Runnable() {
					public final void run() {
						if(_fc instanceof Set) {
							_unmodifiable = new UnmodifiableSet/*<E>*/(
									Shared.this);
						}
						else {
							_unmodifiable = new Unmodifiable/*<E>*/(
									Shared.this);
						}
					}
				});
			}
			return _unmodifiable;
		}
		public final FastCollection/*<E>*/ shared() {
			return this;
		}
		public final Iterator/*<E>*/ iterator() {
			synchronized(_mutex) {
				if(_fc instanceof List)
					return new SharedListIterator();
				return new SharedCollectionIterator(_fc.iterator());
			}
		}
		public final FastComparator/*<? super E>*/ getValueComparator() {
			synchronized(_mutex) {
				return _fc.getValueComparator();
			}
		}
		public final boolean add(Object/*{E}*/ value) {
			synchronized(_mutex) {
				return _fc.add(value);
			}
		}
		public final boolean remove(Object value) {
			synchronized(_mutex) {
				return _fc.remove(value);
			}
		}
		public final void clear() {
			synchronized(_mutex) {
				_fc.clear();
			}
		}
		public final boolean isEmpty() {
			synchronized(_mutex) {
				return _fc.isEmpty();
			}
		}
		public final boolean contains(Object value) {
			synchronized(_mutex) {
				return _fc.contains(value);
			}
		}
		public final boolean addAll(Collection/*<? extends E>*/ values) {
			synchronized(_mutex) {
				return _fc.addAll(values);
			}
		}
		public final boolean containsAll(Collection/*<?>*/ values) {
			synchronized(_mutex) {
				return _fc.containsAll(values);
			}
		}
		public final boolean removeAll(Collection/*<?>*/ values) {
			synchronized(_mutex) {
				return _fc.removeAll(values);
			}
		}
		public final boolean retainAll(Collection/*<?>*/ values) {
			synchronized(_mutex) {
				return _fc.retainAll(values);
			}
		}
		public final Object[] toArray() {
			synchronized(_mutex) {
				return _fc.toArray();
			}
		}
		public final Object[] toArray(Object[] array) {
			synchronized(_mutex) {
				return _fc.toArray(array);
			}
		}
		public final Text toText() {
			synchronized(_mutex) {
				return _fc.toText();
			}
		}
		public final String toString() {
			synchronized(_mutex) {
				return _fc.toString();
			}
		}
		public final boolean equals(Object obj) {
			if(obj == this)
				return true;
			synchronized(_mutex) {
				return _fc.equals(obj);
			}
		}
		public final int hashCode() {
			synchronized(_mutex) {
				return _fc.hashCode();
			}
		}
		private final class SharedListIterator implements Iterator/*<E>*/ {
			private int _nextIndex;
			private int _currentIndex = -1;
			private SharedListIterator() {}
			public final boolean hasNext() {
				synchronized(_mutex) {
					return _nextIndex < ((List/*<E>*/) _fc).size();
				}
			}
			public final Object/*{E}*/ next() {
				synchronized(_mutex) {
					final List/*<E>*/ list = (List/*<E>*/) _fc;
					if(_nextIndex >= list.size())
						throw new NoSuchElementException();
					_currentIndex = _nextIndex;
					return (Object/*{E}*/) list.get(_nextIndex++);
				}
			}
			public final void remove() {
				synchronized(_mutex) {
					if(_currentIndex < 0)
						throw new IllegalStateException();
					final List/*<E>*/ list = (List/*<E>*/) _fc;
					if(_currentIndex < list.size()) {
						list.remove(_currentIndex);
						if(_currentIndex < _nextIndex) {
							--_nextIndex;
						}
					}
					_currentIndex = -1;
				}
			}
		}
		private final class SharedCollectionIterator
				implements Iterator/*<E>*/ {
			private final Iterator/*<E>*/ _it;
			private SharedCollectionIterator(Iterator/*<E>*/ it) {
				_it = it;
			}
			public final boolean hasNext() {
				synchronized(_mutex) {
					return _it.hasNext();
				}
			}
			public final Object/*{E}*/ next() {
				synchronized(_mutex) {
					return (Object/*{E}*/) _it.next();
				}
			}
			public final void remove() {
				synchronized(_mutex) {
					_it.remove();
				}
			}
		}
	}
}