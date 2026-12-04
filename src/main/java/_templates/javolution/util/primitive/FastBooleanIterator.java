// SPDX-License-Identifier: AGPL-3.0-or-later
package _templates.javolution.util.primitive;
/**
 * An iterator over a sequence of primitive <code>boolean</code> elements.
 *
 * @author <a href="https://github.com/tumatanquang/javolution-extended">Tần Quảng</a>
 * @version 5.7.8, July 27, 2026
 */
public interface FastBooleanIterator extends FastPrimitiveIterator {
	/**
	 * Returns <code>true</code> if the iteration has more elements.
	 *
	 * @return <code>true</code> if the iteration has more elements;
	 *         <code>false</code> otherwise.
	 */
	public boolean hasNext();
	/**
	 * Returns the next <code>boolean</code> element in the iteration.
	 *
	 * @return the next <code>boolean</code> element in the iteration.
	 */
	public boolean next();
	/**
	 * Removes from the underlying collection the last element returned
	 * by this iterator (optional operation).
	 */
	public void remove();
}