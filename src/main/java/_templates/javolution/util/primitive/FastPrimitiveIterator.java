// SPDX-License-Identifier: AGPL-3.0-or-later
package _templates.javolution.util.primitive;
/**
 * A base interface for primitive iterators.
 *
 * @author <a href="https://github.com/tumatanquang/javolution-extended">Tần Quảng</a>
 * @version 5.7.8, July 27, 2026
 */
public interface FastPrimitiveIterator {
	/**
	 * Returns <code>true</code> if the iteration has more elements.
	 *
	 * @return <code>true</code> if the iteration has more elements;
	 *         <code>false</code> otherwise.
	 */
	public boolean hasNext();
	/**
	 * Removes from the underlying collection the last element returned
	 * by this iterator (optional operation).
	 */
	public void remove();
}