/*
 * Javolution - Java(TM) Solution for Real-Time and Embedded Systems
 * Copyright (C) 2006 - Javolution (http://javolution.org/)
 * All rights reserved.
 *
 * Permission to use, copy, modify, and distribute this software is
 * freely granted, provided that this notice is preserved.
 */
package _templates.javolution.util;
import _templates.java.lang.IllegalStateException;
import _templates.java.util.Iterator;
import _templates.java.util.NoSuchElementException;
import _templates.javolution.context.ObjectFactory;
import _templates.javolution.context.StackContext;
import _templates.javolution.util.FastCollection.Record;
/**
 * <p> This class represents an iterator over a {@link Fastcollection).
 *     Iterations are thread-safe if the collections records are not removed
 *     or inserted at arbitrary position (appending/prepending is fine).</p>
 *
 * <p> Iterators are allocated on the stack when executing in a
 *     {@link StackContext javolution.context.StackContext}.</p>
 *
 * @author <a href="mailto:jean-marie@dautelle.com">Jean-Marie Dautelle</a>
 * @version 3.7, March 17, 2005
 */
final class FastIterator implements Iterator {
	private static final ObjectFactory FACTORY = new ObjectFactory() {
		protected final Object create() {
			return new FastIterator();
		}
		protected final void cleanup(Object obj) {
			final FastIterator it = (FastIterator) obj;
			it._collection = null;
			it._current = null;
			it._next = null;
			it._tail = null;
		}
	};
	private FastCollection _collection;
	private Record _current;
	private Record _next;
	private Record _tail;
	public static final FastIterator valueOf(FastCollection collection) {
		final FastIterator it = (FastIterator) FastIterator.FACTORY.object();
		it._collection = collection;
		it._next = collection.head().getNext();
		it._tail = collection.tail();
		return it;
	}
	private FastIterator() {}
	public final boolean hasNext() {
		return _next != _tail;
	}
	public final Object next() {
		if(_next == _tail)
			throw new NoSuchElementException();
		_current = _next;
		_next = _next.getNext();
		return _collection.valueOf(_current);
	}
	public final void remove() {
		if(_current == null)
			throw new IllegalStateException();
		// Uses the previous record (not affected by the remove)
		// to set the next record.
		final Record previous = _current.getPrevious();
		_collection.delete(_current);
		_current = null;
		_next = previous.getNext();
	}
}