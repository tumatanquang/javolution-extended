// SPDX-License-Identifier: AGPL-3.0-or-later
package _templates.javolution.util.primitive;
import _templates.java.io.Serializable;
import _templates.java.lang.Cloneable;
import _templates.javolution.lang.Reusable;
/**
 * <p> This class represents the abstract base class for all
 *     primitive collections.</p>
 *
 * @author <a href="https://github.com/tumatanquang/javolution-extended">Tần Quảng</a>
 * @version 8.0.0, November 28, 2026
 */
public abstract class FastPrimitiveCollection
		implements Cloneable, Reusable, Serializable {
	/**
	 * The current number of elements contained in this collection.
	 */
	int _size;
	/**
	 * Holds the cached unmodifiable view (lazily created in the memory area of this collection).
	 */
	transient volatile FastPrimitiveCollection _unmodifiable;
	/**
	 * Returns the number of elements in this collection.
	 *
	 * @return the number of elements in this collection.
	 */
	public int size() {
		return _size;
	}
	/**
	 * Indicates if this collection contains no elements.
	 *
	 * @return <code>true</code> if this collection contains no elements;
	 *         <code>false</code> otherwise.
	 */
	public boolean isEmpty() {
		return _size == 0;
	}
	/**
	 * Removes all elements from this collection.
	 */
	public void clear() {
		_size = 0;
	}
	/**
	 * Resets this collection for object pooling / recycling by clearing its elements.
	 */
	public void reset() {
		_size = 0;
	}
	/**
	 * Trims the capacity of this collection instance to be the collection's current size.
	 */
	public abstract void trimToSize();
	/**
	 * Increases the capacity of this collection instance, if necessary, to ensure
	 * that it can hold at least the number of elements specified by the
	 * minimum capacity argument.
	 *
	 * @param min the desired minimum capacity.
	 */
	public abstract void ensureCapacity(int min);
	/**
	 * Returns an unmodifiable view over this primitive collection.
	 *
	 * @return an unmodifiable view over this collection.
	 */
	public abstract FastPrimitiveCollection unmodifiable();
	/**
	 * Returns a thread-safe (read-write locked) view over this primitive collection.
	 *
	 * @return a shared thread-safe view over this collection.
	 */
	public abstract FastPrimitiveCollection shared();
	/**
	 * Returns a primitive iterator over the elements in this collection.
	 *
	 * @return a primitive iterator over this collection's elements.
	 */
	public abstract FastPrimitiveIterator iterator();
}