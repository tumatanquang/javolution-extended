// SPDX-License-Identifier: AGPL-3.0-or-later
package javolution;
import _templates.java.lang.IllegalStateException;
import _templates.java.util.Iterator;
import _templates.java.util.NoSuchElementException;
import _templates.javolution.context.StackContext;
import _templates.javolution.testing.TestCase;
import _templates.javolution.testing.TestContext;
import _templates.javolution.testing.TestSuite;
import _templates.javolution.util.FastBitSet;
import _templates.javolution.util.FastTable;
import _templates.javolution.util.Index;
/**
 * Regression coverage for FastBitSet boundary behavior.
 */
public final class FastBitSetTestSuite extends TestSuite {
	public FastBitSetTestSuite() {
		addTest(new LengthAndTraversal());
		addTest(new ZeroCapacityAndHash());
		addTest(new AbsoluteRange());
		addTest(new IteratorAndDelete());
	}
	private static final class LengthAndTraversal extends TestCase {
		private static final int[] INDICES = { 0, 1, 62, 63, 64, 65, 127 };
		public String getName() {
			return "FastBitSet: length and traversal boundaries";
		}
		public void execute() {}
		public void validate() {
			final FastBitSet bits = new FastBitSet();
			for(int i = 0; i < INDICES.length; ++i) {
				bits.clear();
				bits.set(INDICES[i]);
				TestContext.assertEquals(INDICES[i] + 1, bits.length());
			}
			bits.clear();
			bits.set(63);
			bits.set(64);
			bits.set(127);
			TestContext.assertEquals(63, bits.nextSetBit(0));
			TestContext.assertEquals(64, bits.nextSetBit(64));
			TestContext.assertEquals(127, bits.nextSetBit(65));
			TestContext.assertEquals(-1, bits.nextSetBit(128));
			TestContext.assertEquals(0, bits.nextClearBit(0));
			TestContext.assertEquals(65, bits.nextClearBit(64));
			TestContext.assertException(IndexOutOfBoundsException.class,
					new Runnable() {
						public void run() {
							bits.nextSetBit(-1);
						}
					});
			TestContext.assertException(IndexOutOfBoundsException.class,
					new Runnable() {
						public void run() {
							bits.nextClearBit(-1);
						}
					});
			bits.clear(127);
			bits.clear(64);
			bits.clear(63);
			TestContext.assertEquals(0, bits.length());
		}
	}
	private static final class ZeroCapacityAndHash extends TestCase {
		public String getName() {
			return "FastBitSet: zero capacity growth and hash termination";
		}
		public void execute() {}
		public void validate() {
			final FastBitSet zero = new FastBitSet(0);
			zero.set(0);
			TestContext.assertTrue(zero.get(0));
			TestContext.assertEquals(1, zero.length());
			final FastBitSet left = new FastBitSet();
			left.set(1);
			left.set(65);
			final FastBitSet right = new FastBitSet(256);
			right.set(1);
			right.set(65);
			TestContext.assertTrue(left.equals(right));
			TestContext.assertEquals(left.hashCode(), right.hashCode());
		}
	}
	private static final class AbsoluteRange extends TestCase {
		public String getName() {
			return "FastBitSet: range retains absolute indices";
		}
		public void execute() {}
		public void validate() {
			final FastBitSet bits = new FastBitSet();
			bits.set(65);
			final FastBitSet range = bits.get(64, 66);
			try {
				TestContext.assertTrue(range.get(65));
				TestContext.assertFalse(range.get(1));
			}
			finally {
				FastBitSet.recycle(range);
			}
		}
	}
	private static final class IteratorAndDelete extends TestCase {
		public String getName() {
			return "FastBitSet: live iterator, remove(), and delete(Record)";
		}
		public void execute() {}
		public void validate() {
			final FastBitSet empty = new FastBitSet();
			final Iterator emptyIt = empty.iterator();
			TestContext.assertFalse(emptyIt.hasNext());
			TestContext.assertException(NoSuchElementException.class,
					new Runnable() {
						public void run() {
							emptyIt.next();
						}
					});
			TestContext.assertException(IllegalStateException.class,
					new Runnable() {
						public void run() {
							emptyIt.remove();
						}
					});
			final FastBitSet bits = new FastBitSet();
			final int[] expected = { 0, 1, 63, 64, 127 };
			for(int i = 0; i < expected.length; ++i) {
				bits.set(expected[i]);
			}
			final Iterator it = bits.iterator();
			for(int i = 0; i < expected.length; ++i) {
				TestContext.assertTrue(it.hasNext());
				TestContext.assertEquals(expected[i], ((Index) it.next()).intValue());
			}
			TestContext.assertFalse(it.hasNext());
			TestContext.assertException(NoSuchElementException.class,
					new Runnable() {
						public void run() {
							it.next();
						}
					});
			bits.clear();
			bits.set(1);
			bits.set(64);
			bits.set(128);
			final Iterator liveIt = bits.iterator();
			TestContext.assertEquals(1, ((Index) liveIt.next()).intValue());
			bits.clear(64);
			bits.set(130);
			TestContext.assertTrue(liveIt.hasNext());
			TestContext.assertEquals(128, ((Index) liveIt.next()).intValue());
			TestContext.assertTrue(liveIt.hasNext());
			TestContext.assertEquals(130, ((Index) liveIt.next()).intValue());
			TestContext.assertFalse(liveIt.hasNext());
			bits.clear();
			bits.set(5);
			bits.set(65);
			bits.set(129);
			final Iterator rmIt = bits.iterator();
			TestContext.assertEquals(5, ((Index) rmIt.next()).intValue());
			TestContext.assertEquals(65, ((Index) rmIt.next()).intValue());
			rmIt.remove();
			TestContext.assertFalse(bits.get(65));
			TestContext.assertEquals(2, bits.size());
			TestContext.assertException(IllegalStateException.class,
					new Runnable() {
						public void run() {
							rmIt.remove();
						}
					});
			TestContext.assertEquals(129, ((Index) rmIt.next()).intValue());
			TestContext.assertFalse(rmIt.hasNext());
			StackContext.enter();
			try {
				final Iterator stackIt = bits.iterator();
				int count = 0;
				while(stackIt.hasNext()) {
					final Index idx = (Index) stackIt.next();
					TestContext.assertTrue(bits.get(idx.intValue()));
					++count;
				}
				TestContext.assertEquals(2, count);
			}
			finally {
				StackContext.exit();
			}
			TestContext.assertTrue(bits.remove(Index.valueOf(5)));
			TestContext.assertFalse(bits.remove(Index.valueOf(5)));
			bits.set(10);
			bits.set(70);
			bits.delete(bits.head().getNext());
			TestContext.assertFalse(bits.get(10));
			TestContext.assertTrue(bits.get(70));
			TestContext.assertTrue(bits.get(129));
			final FastTable toRemove = new FastTable();
			toRemove.add(Index.valueOf(70));
			TestContext.assertTrue(bits.removeAll(toRemove));
			TestContext.assertFalse(bits.get(70));
			bits.set(200);
			final FastTable toRetain = new FastTable();
			toRetain.add(Index.valueOf(200));
			TestContext.assertTrue(bits.retainAll(toRetain));
			TestContext.assertEquals(1, bits.size());
			TestContext.assertTrue(bits.get(200));
		}
	}
}