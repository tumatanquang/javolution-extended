// SPDX-License-Identifier: AGPL-3.0-or-later
package javolution;
import _templates.javolution.testing.TestCase;
import _templates.javolution.testing.TestContext;
import _templates.java.lang.CloneNotSupportedException;
import _templates.java.lang.IllegalStateException;
import _templates.java.lang.UnsupportedOperationException;
import _templates.java.util.Iterator;
import _templates.java.util.NoSuchElementException;
import _templates.javolution.context.StackContext;
import _templates.javolution.testing.TestSuite;
import _templates.javolution.util.primitive.FastBooleanIterator;
import _templates.javolution.util.primitive.FastIntBooleanMap;
import _templates.javolution.util.primitive.FastIntByteMap;
import _templates.javolution.util.primitive.FastIntCharMap;
import _templates.javolution.util.primitive.FastIntDoubleMap;
import _templates.javolution.util.primitive.FastIntFloatMap;
import _templates.javolution.util.primitive.FastIntIntMap;
import _templates.javolution.util.primitive.FastIntLongMap;
import _templates.javolution.util.primitive.FastIntObjectMap;
import _templates.javolution.util.primitive.FastIntShortMap;
import _templates.javolution.util.primitive.FastLongBooleanMap;
import _templates.javolution.util.primitive.FastLongByteMap;
import _templates.javolution.util.primitive.FastLongCharMap;
import _templates.javolution.util.primitive.FastLongDoubleMap;
import _templates.javolution.util.primitive.FastLongFloatMap;
import _templates.javolution.util.primitive.FastLongIntMap;
import _templates.javolution.util.primitive.FastLongLongMap;
import _templates.javolution.util.primitive.FastLongObjectMap;
import _templates.javolution.util.primitive.FastLongShortMap;
import _templates.javolution.util.primitive.FastBooleanSet;
import _templates.javolution.util.primitive.FastBooleanTable;
import _templates.javolution.util.primitive.FastByteIterator;
import _templates.javolution.util.primitive.FastByteSet;
import _templates.javolution.util.primitive.FastByteTable;
import _templates.javolution.util.primitive.FastCharIterator;
import _templates.javolution.util.primitive.FastCharSet;
import _templates.javolution.util.primitive.FastCharTable;
import _templates.javolution.util.primitive.FastDoubleIterator;
import _templates.javolution.util.primitive.FastDoubleSet;
import _templates.javolution.util.primitive.FastDoubleTable;
import _templates.javolution.util.primitive.FastFloatIterator;
import _templates.javolution.util.primitive.FastFloatSet;
import _templates.javolution.util.primitive.FastFloatTable;
import _templates.javolution.util.primitive.FastIntIterator;
import _templates.javolution.util.primitive.FastIntSet;
import _templates.javolution.util.primitive.FastIntTable;
import _templates.javolution.util.primitive.FastLongIterator;
import _templates.javolution.util.primitive.FastLongSet;
import _templates.javolution.util.primitive.FastLongTable;
import _templates.javolution.util.primitive.FastShortIterator;
import _templates.javolution.util.primitive.FastShortSet;
import _templates.javolution.util.primitive.FastShortTable;
/**
 * Regression coverage for all primitive table, set, and map families.
 */
public final class PrimitiveCollectionTestSuite extends TestSuite {
	private static final int[] CAPACITIES = { 16, 1024, 1025, 2048, 4096 };
	public PrimitiveCollectionTestSuite() {
		addTest(new TableCapacity());
		addTest(new TableSelfInsertion());
		addTest(new SetTombstoneChurn());
		addTest(new SetEmptyFastPaths());
		addTest(new SharedViews());
		addTest(new MapPutGetRemove());
		addTest(new MapTombstoneChurn());
		addTest(new MapEmptyFastPaths());
		addTest(new MapViewsAndIterators());
		addTest(new MapEntrySets());
		addTest(new MapKeySets());
		addTest(new SharedConcurrencyAndEntryObjectMethods());
	}
	private final class TableCapacity extends TestCase {
		public String getName() {
			return "Primitive tables: segmented capacity and trim";
		}
		public void execute() {}
		public void validate() {
			for(int i = 0; i < CAPACITIES.length; ++i) {
				final int capacity = CAPACITIES[i];
				checkBooleanCapacity(capacity);
				checkByteCapacity(capacity);
				checkCharCapacity(capacity);
				checkDoubleCapacity(capacity);
				checkFloatCapacity(capacity);
				checkIntCapacity(capacity);
				checkLongCapacity(capacity);
				checkShortCapacity(capacity);
			}
		}
	}
	private final class TableSelfInsertion extends TestCase {
		public String getName() {
			return "Primitive tables: self insertion";
		}
		public void execute() {}
		public void validate() {
			final int length = 1030;
			final int middle = length >> 2;
			checkBooleanSelfInsertion(0);
			checkBooleanSelfInsertion(middle);
			checkBooleanSelfInsertion(length);
			checkByteSelfInsertion(0);
			checkByteSelfInsertion(middle);
			checkByteSelfInsertion(length);
			checkCharSelfInsertion(0);
			checkCharSelfInsertion(middle);
			checkCharSelfInsertion(length);
			checkDoubleSelfInsertion(0);
			checkDoubleSelfInsertion(middle);
			checkDoubleSelfInsertion(length);
			checkFloatSelfInsertion(0);
			checkFloatSelfInsertion(middle);
			checkFloatSelfInsertion(length);
			checkIntSelfInsertion(0);
			checkIntSelfInsertion(middle);
			checkIntSelfInsertion(length);
			checkLongSelfInsertion(0);
			checkLongSelfInsertion(middle);
			checkLongSelfInsertion(length);
			checkShortSelfInsertion(0);
			checkShortSelfInsertion(middle);
			checkShortSelfInsertion(length);
		}
	}
	private final class SetTombstoneChurn extends TestCase {
		public String getName() {
			return "Primitive sets: bounded probing after tombstone churn";
		}
		public void execute() {}
		public void validate() {
			checkByteSetChurn();
			checkCharSetChurn();
			checkDoubleSetChurn();
			checkFloatSetChurn();
			checkIntSetChurn();
			checkLongSetChurn();
			checkShortSetChurn();
			checkFloatingPointSetSemantics();
		}
	}
	private final class SetEmptyFastPaths extends TestCase {
		public String getName() {
			return "Primitive sets: empty fast paths";
		}
		public void execute() {}
		public void validate() {
			checkBooleanSetEmptyFastPaths();
			checkByteSetEmptyFastPaths();
			checkCharSetEmptyFastPaths();
			checkDoubleSetEmptyFastPaths();
			checkFloatSetEmptyFastPaths();
			checkIntSetEmptyFastPaths();
			checkLongSetEmptyFastPaths();
			checkShortSetEmptyFastPaths();
		}
	}
	private final class SharedViews extends TestCase {
		public String getName() {
			return "Primitive shared views: iterator locking and concurrent writes";
		}
		public void execute() {}
		public void validate() throws Exception {
			checkBooleanSharedTable();
			checkBooleanSharedSet();
			checkByteSharedTable();
			checkByteSharedSet();
			checkCharSharedTable();
			checkCharSharedSet();
			checkDoubleSharedTable();
			checkDoubleSharedSet();
			checkFloatSharedTable();
			checkFloatSharedSet();
			checkIntSharedTable();
			checkIntSharedSet();
			checkLongSharedTable();
			checkLongSharedSet();
			checkShortSharedTable();
			checkShortSharedSet();
			checkConcurrentIntTableWrites();
		}
	}
	private void checkBooleanCapacity(int capacity) {
		final FastBooleanTable table = new FastBooleanTable(capacity);
		for(int i = 0; i < capacity; ++i) {
			table.add((i & 1) != 0);
		}
		TestContext.assertEquals(capacity, table.size());
		for(int i = 0; i < capacity; ++i) {
			TestContext.assertTrue(table.get(i) == ((i & 1) != 0));
		}
		table.trimToSize();
		TestContext.assertEquals(capacity, table.size());
	}
	private void checkBooleanSelfInsertion(int index) {
		final int originalSize = 1030;
		final boolean[] values = new boolean[originalSize];
		for(int i = 0; i < originalSize; ++i) {
			values[i] = (i & 1) != 0;
		}
		final FastBooleanTable table = new FastBooleanTable(values);
		TestContext.assertTrue(table.addAll(index, table));
		TestContext.assertEquals(originalSize << 1, table.size());
		for(int i = 0; i < table.size(); ++i) {
			final int source = i < index ? i
					: i < index + originalSize ? i - index : i - originalSize;
			TestContext.assertTrue(table.get(i) == values[source]);
		}
		table.trimToSize();
	}
	private void checkBooleanSharedTable() {
		final FastBooleanTable table = new FastBooleanTable();
		table.add(false);
		table.add(true);
		final FastBooleanTable shared = (FastBooleanTable) table.shared();
		final FastBooleanIterator iterator = (FastBooleanIterator) shared.iterator();
		TestContext.assertTrue(iterator.hasNext());
		TestContext.assertTrue(iterator.next() == false);
		iterator.remove();
		TestContext.assertEquals(1, shared.size());
		TestContext.assertTrue(shared.get(0) == true);
		final FastBooleanTable source = new FastBooleanTable(new boolean[] { false, true });
		final FastBooleanTable unmodifiable = (FastBooleanTable) source.unmodifiable();
		final FastBooleanTable fromView = new FastBooleanTable();
		TestContext.assertTrue(fromView.addAll(unmodifiable));
		TestContext.assertTrue(source.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(source));
		final FastBooleanTable sourceShared = (FastBooleanTable) source.shared();
		source.add(false);
		TestContext.assertEquals(3, unmodifiable.size());
		TestContext.assertEquals(3, sourceShared.size());
		TestContext.assertTrue(unmodifiable.get(2) == false);
		TestContext.assertTrue(sourceShared.get(2) == false);
		source.remove(2);
		TestContext.assertEquals(2, unmodifiable.size());
		TestContext.assertEquals(2, sourceShared.size());
		final FastBooleanTable fromShared = new FastBooleanTable();
		TestContext.assertTrue(fromShared.addAll((FastBooleanTable) source.shared()));
		final FastBooleanTable unmodifiableOwner = new FastBooleanTable(new boolean[] { false, true });
		TestContext.assertTrue(unmodifiableOwner.addAll(1,
				(FastBooleanTable) unmodifiableOwner.unmodifiable()));
		TestContext.assertTrue(unmodifiableOwner.equals(new FastBooleanTable(new boolean[] { false, false, true, true })));
		final FastBooleanTable sharedOwner = new FastBooleanTable(new boolean[] { false, true });
		final FastBooleanTable ownedShared = (FastBooleanTable) sharedOwner.shared();
		TestContext.assertTrue(sharedOwner.addAll(1,
				ownedShared));
		TestContext.assertTrue(sharedOwner.equals(new FastBooleanTable(new boolean[] { false, false, true, true })));
		final FastBooleanTable receiverBacking = new FastBooleanTable(
				new boolean[] { false, true });
		final FastBooleanTable receiverShared = (FastBooleanTable) receiverBacking.shared();
		TestContext.assertTrue(receiverShared.addAll(1, receiverBacking));
		TestContext.assertTrue(receiverShared.equals(new FastBooleanTable(
				new boolean[] { false, false, true, true })));
		TestContext.assertTrue(source.unmodifiable() == source.unmodifiable());
		final FastBooleanTable sharedUnmod = (FastBooleanTable) sourceShared.unmodifiable();
		TestContext.assertTrue(sharedUnmod == sourceShared.unmodifiable());
		TestContext.assertEquals(source.size(), sharedUnmod.size());
		TestContext.assertTrue(sharedUnmod.equals(source));
		sourceShared.add(true);
		TestContext.assertEquals(3, sharedUnmod.size());
		TestContext.assertTrue(sharedUnmod.get(2) == true);
		sourceShared.remove(2);
		TestContext.assertEquals(2, sharedUnmod.size());
		boolean threwAdd = false;
		try { sharedUnmod.add(true); } catch(final UnsupportedOperationException uoe) { threwAdd = true; }
		TestContext.assertTrue(threwAdd);
		boolean threwClear = false;
		try { sharedUnmod.clear(); } catch(final UnsupportedOperationException uoe) { threwClear = true; }
		TestContext.assertTrue(threwClear);
		final FastBooleanIterator suIt = (FastBooleanIterator) sharedUnmod.iterator();
		TestContext.assertTrue(suIt.hasNext());
		suIt.next();
		boolean threwItRem = false;
		try { suIt.remove(); } catch(final UnsupportedOperationException uoe) { threwItRem = true; }
		TestContext.assertTrue(threwItRem);
		try {
			final FastBooleanTable clonedTbl = (FastBooleanTable) source.clone();
			TestContext.assertTrue(clonedTbl.unmodifiable() != source.unmodifiable());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
		final FastBooleanTable suSelf = new FastBooleanTable(new boolean[] { false, true });
		final FastBooleanTable suSelfShared = (FastBooleanTable) suSelf.shared();
		final FastBooleanTable suView = (FastBooleanTable) suSelfShared.unmodifiable();
		TestContext.assertTrue(suSelf.addAll(1, suView));
		TestContext.assertTrue(suSelf.equals(new FastBooleanTable(new boolean[] { false, false, true, true })));
		TestContext.assertTrue(suSelfShared.addAll(1, suView));
		TestContext.assertTrue(suSelfShared.equals(new FastBooleanTable(new boolean[] { false, false, false, true, true, false, true, true })));
	}
	private void checkBooleanSharedSet() {
		final FastBooleanSet set = new FastBooleanSet();
		set.add(false);
		set.add(true);
		final FastBooleanSet shared = (FastBooleanSet) set.shared();
		final FastBooleanIterator iterator = (FastBooleanIterator) shared.iterator();
		TestContext.assertTrue(iterator.hasNext());
		final boolean removed = iterator.next();
		iterator.remove();
		TestContext.assertFalse(shared.contains(removed));
		TestContext.assertEquals(1, shared.size());
		final FastBooleanSet source = new FastBooleanSet(new boolean[] { false, true });
		final FastBooleanSet unmodifiable = (FastBooleanSet) source.unmodifiable();
		final FastBooleanSet copied = new FastBooleanSet(unmodifiable);
		TestContext.assertTrue(copied.equals(source));
		final FastBooleanSet sourceShared = (FastBooleanSet) source.shared();
		TestContext.assertTrue(source.remove(false));
		TestContext.assertFalse(unmodifiable.contains(false));
		TestContext.assertFalse(sourceShared.contains(false));
		TestContext.assertTrue(source.add(false));
		TestContext.assertTrue(unmodifiable.contains(false));
		TestContext.assertTrue(sourceShared.contains(false));
		final FastBooleanSet target = (FastBooleanSet) new FastBooleanSet().shared();
		TestContext.assertTrue(target.addAll(unmodifiable));
		TestContext.assertTrue(target.containsAll(unmodifiable));
		TestContext.assertTrue(target.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(target));
		TestContext.assertTrue(target.removeAll((FastBooleanSet) source.shared()));
		TestContext.assertEquals(0, target.size());
		TestContext.assertTrue(target.addAll(unmodifiable));
		final FastBooleanSet retained = new FastBooleanSet(new boolean[] { true });
		TestContext.assertTrue(target.retainAll((FastBooleanSet) retained.shared()));
		TestContext.assertEquals(1, target.size());
		TestContext.assertTrue(target.contains(true));
		TestContext.assertTrue(source.unmodifiable() == source.unmodifiable());
		final FastBooleanSet sharedUnmod = (FastBooleanSet) sourceShared.unmodifiable();
		TestContext.assertTrue(sharedUnmod == sourceShared.unmodifiable());
		TestContext.assertEquals(2, sharedUnmod.size());
		TestContext.assertTrue(sourceShared.remove(false));
		TestContext.assertFalse(sharedUnmod.contains(false));
		TestContext.assertTrue(sourceShared.add(false));
		TestContext.assertTrue(sharedUnmod.contains(false));
		boolean threwAdd = false;
		try { sharedUnmod.add(false); } catch(final UnsupportedOperationException uoe) { threwAdd = true; }
		TestContext.assertTrue(threwAdd);
		boolean threwClear = false;
		try { sharedUnmod.clear(); } catch(final UnsupportedOperationException uoe) { threwClear = true; }
		TestContext.assertTrue(threwClear);
		final FastBooleanIterator suIt = (FastBooleanIterator) sharedUnmod.iterator();
		TestContext.assertTrue(suIt.hasNext());
		suIt.next();
		boolean threwItRem = false;
		try { suIt.remove(); } catch(final UnsupportedOperationException uoe) { threwItRem = true; }
		TestContext.assertTrue(threwItRem);
		try {
			final FastBooleanSet clonedSet = (FastBooleanSet) source.clone();
			TestContext.assertTrue(clonedSet.unmodifiable() != source.unmodifiable());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkByteCapacity(int capacity) {
		final FastByteTable table = new FastByteTable(capacity);
		for(int i = 0; i < capacity; ++i) {
			table.add((byte) i);
		}
		TestContext.assertEquals(capacity, table.size());
		for(int i = 0; i < capacity; ++i) {
			TestContext.assertTrue(table.get(i) == (byte) i);
		}
		table.trimToSize();
		TestContext.assertEquals(capacity, table.size());
	}
	private void checkByteSelfInsertion(int index) {
		final int originalSize = 1030;
		final byte[] values = new byte[originalSize];
		for(int i = 0; i < originalSize; ++i) {
			values[i] = (byte) i;
		}
		final FastByteTable table = new FastByteTable(values);
		TestContext.assertTrue(table.addAll(index, table));
		TestContext.assertEquals(originalSize << 1, table.size());
		for(int i = 0; i < table.size(); ++i) {
			final int source = i < index ? i
					: i < index + originalSize ? i - index : i - originalSize;
			TestContext.assertTrue(table.get(i) == values[source]);
		}
		table.trimToSize();
	}
	private void checkByteSharedTable() {
		final FastByteTable table = new FastByteTable();
		table.add((byte) 1);
		table.add((byte) 2);
		final FastByteTable shared = (FastByteTable) table.shared();
		final FastByteIterator iterator = (FastByteIterator) shared.iterator();
		TestContext.assertTrue(iterator.hasNext());
		TestContext.assertTrue(iterator.next() == (byte) 1);
		iterator.remove();
		TestContext.assertEquals(1, shared.size());
		TestContext.assertTrue(shared.get(0) == (byte) 2);
		final FastByteTable source = new FastByteTable(new byte[] { (byte) 1, (byte) 2 });
		final FastByteTable unmodifiable = (FastByteTable) source.unmodifiable();
		final FastByteTable fromView = new FastByteTable();
		TestContext.assertTrue(fromView.addAll(unmodifiable));
		TestContext.assertTrue(source.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(source));
		final FastByteTable sourceShared = (FastByteTable) source.shared();
		source.add((byte) 3);
		TestContext.assertEquals(3, unmodifiable.size());
		TestContext.assertEquals(3, sourceShared.size());
		TestContext.assertTrue(unmodifiable.get(2) == (byte) 3);
		TestContext.assertTrue(sourceShared.get(2) == (byte) 3);
		source.remove(2);
		TestContext.assertEquals(2, unmodifiable.size());
		TestContext.assertEquals(2, sourceShared.size());
		final FastByteTable fromShared = new FastByteTable();
		TestContext.assertTrue(fromShared.addAll((FastByteTable) source.shared()));
		final FastByteTable unmodifiableOwner = new FastByteTable(new byte[] { (byte) 1, (byte) 2 });
		TestContext.assertTrue(unmodifiableOwner.addAll(1,
				(FastByteTable) unmodifiableOwner.unmodifiable()));
		TestContext.assertTrue(unmodifiableOwner.equals(new FastByteTable(new byte[] { (byte) 1, (byte) 1, (byte) 2, (byte) 2 })));
		final FastByteTable sharedOwner = new FastByteTable(new byte[] { (byte) 1, (byte) 2 });
		final FastByteTable ownedShared = (FastByteTable) sharedOwner.shared();
		TestContext.assertTrue(sharedOwner.addAll(1,
				ownedShared));
		TestContext.assertTrue(sharedOwner.equals(new FastByteTable(new byte[] { (byte) 1, (byte) 1, (byte) 2, (byte) 2 })));
		final FastByteTable receiverBacking = new FastByteTable(
				new byte[] { (byte) 1, (byte) 2 });
		final FastByteTable receiverShared = (FastByteTable) receiverBacking.shared();
		TestContext.assertTrue(receiverShared.addAll(1, receiverBacking));
		TestContext.assertTrue(receiverShared.equals(new FastByteTable(
				new byte[] { (byte) 1, (byte) 1, (byte) 2, (byte) 2 })));
		TestContext.assertTrue(source.unmodifiable() == source.unmodifiable());
		final FastByteTable sharedUnmod = (FastByteTable) sourceShared.unmodifiable();
		TestContext.assertTrue(sharedUnmod == sourceShared.unmodifiable());
		TestContext.assertEquals(source.size(), sharedUnmod.size());
		TestContext.assertTrue(sharedUnmod.equals(source));
		sourceShared.add((byte) 3);
		TestContext.assertEquals(3, sharedUnmod.size());
		TestContext.assertTrue(sharedUnmod.get(2) == (byte) 3);
		sourceShared.remove(2);
		TestContext.assertEquals(2, sharedUnmod.size());
		boolean threwAdd = false;
		try { sharedUnmod.add((byte) 3); } catch(final UnsupportedOperationException uoe) { threwAdd = true; }
		TestContext.assertTrue(threwAdd);
		boolean threwClear = false;
		try { sharedUnmod.clear(); } catch(final UnsupportedOperationException uoe) { threwClear = true; }
		TestContext.assertTrue(threwClear);
		final FastByteIterator suIt = (FastByteIterator) sharedUnmod.iterator();
		TestContext.assertTrue(suIt.hasNext());
		suIt.next();
		boolean threwItRem = false;
		try { suIt.remove(); } catch(final UnsupportedOperationException uoe) { threwItRem = true; }
		TestContext.assertTrue(threwItRem);
		try {
			final FastByteTable clonedTbl = (FastByteTable) source.clone();
			TestContext.assertTrue(clonedTbl.unmodifiable() != source.unmodifiable());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
		final FastByteTable suSelf = new FastByteTable(new byte[] { (byte) 1, (byte) 2 });
		final FastByteTable suSelfShared = (FastByteTable) suSelf.shared();
		final FastByteTable suView = (FastByteTable) suSelfShared.unmodifiable();
		TestContext.assertTrue(suSelf.addAll(1, suView));
		TestContext.assertTrue(suSelf.equals(new FastByteTable(new byte[] { (byte) 1, (byte) 1, (byte) 2, (byte) 2 })));
		TestContext.assertTrue(suSelfShared.addAll(1, suView));
		TestContext.assertTrue(suSelfShared.equals(new FastByteTable(new byte[] { (byte) 1, (byte) 1, (byte) 1, (byte) 2, (byte) 2, (byte) 1, (byte) 2, (byte) 2 })));
	}
	private void checkByteSharedSet() {
		final FastByteSet set = new FastByteSet();
		set.add((byte) 1);
		set.add((byte) 2);
		final FastByteSet shared = (FastByteSet) set.shared();
		final FastByteIterator iterator = (FastByteIterator) shared.iterator();
		TestContext.assertTrue(iterator.hasNext());
		final byte removed = iterator.next();
		iterator.remove();
		TestContext.assertFalse(shared.contains(removed));
		TestContext.assertEquals(1, shared.size());
		final FastByteSet source = new FastByteSet(new byte[] { (byte) 1, (byte) 2 });
		final FastByteSet unmodifiable = (FastByteSet) source.unmodifiable();
		final FastByteSet copied = new FastByteSet(unmodifiable);
		TestContext.assertTrue(copied.equals(source));
		final FastByteSet sourceShared = (FastByteSet) source.shared();
		TestContext.assertTrue(source.remove((byte) 1));
		TestContext.assertFalse(unmodifiable.contains((byte) 1));
		TestContext.assertFalse(sourceShared.contains((byte) 1));
		TestContext.assertTrue(source.add((byte) 1));
		TestContext.assertTrue(unmodifiable.contains((byte) 1));
		TestContext.assertTrue(sourceShared.contains((byte) 1));
		final FastByteSet target = (FastByteSet) new FastByteSet().shared();
		TestContext.assertTrue(target.addAll(unmodifiable));
		TestContext.assertTrue(target.containsAll(unmodifiable));
		TestContext.assertTrue(target.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(target));
		TestContext.assertTrue(target.removeAll((FastByteSet) source.shared()));
		TestContext.assertEquals(0, target.size());
		TestContext.assertTrue(target.addAll(unmodifiable));
		final FastByteSet retained = new FastByteSet(new byte[] { (byte) 2 });
		TestContext.assertTrue(target.retainAll((FastByteSet) retained.shared()));
		TestContext.assertEquals(1, target.size());
		TestContext.assertTrue(target.contains((byte) 2));
		TestContext.assertTrue(source.unmodifiable() == source.unmodifiable());
		final FastByteSet sharedUnmod = (FastByteSet) sourceShared.unmodifiable();
		TestContext.assertTrue(sharedUnmod == sourceShared.unmodifiable());
		TestContext.assertEquals(2, sharedUnmod.size());
		TestContext.assertTrue(sourceShared.remove((byte) 1));
		TestContext.assertFalse(sharedUnmod.contains((byte) 1));
		TestContext.assertTrue(sourceShared.add((byte) 1));
		TestContext.assertTrue(sharedUnmod.contains((byte) 1));
		boolean threwAdd = false;
		try { sharedUnmod.add((byte) 1); } catch(final UnsupportedOperationException uoe) { threwAdd = true; }
		TestContext.assertTrue(threwAdd);
		boolean threwClear = false;
		try { sharedUnmod.clear(); } catch(final UnsupportedOperationException uoe) { threwClear = true; }
		TestContext.assertTrue(threwClear);
		final FastByteIterator suIt = (FastByteIterator) sharedUnmod.iterator();
		TestContext.assertTrue(suIt.hasNext());
		suIt.next();
		boolean threwItRem = false;
		try { suIt.remove(); } catch(final UnsupportedOperationException uoe) { threwItRem = true; }
		TestContext.assertTrue(threwItRem);
		try {
			final FastByteSet clonedSet = (FastByteSet) source.clone();
			TestContext.assertTrue(clonedSet.unmodifiable() != source.unmodifiable());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkCharCapacity(int capacity) {
		final FastCharTable table = new FastCharTable(capacity);
		for(int i = 0; i < capacity; ++i) {
			table.add((char) i);
		}
		TestContext.assertEquals(capacity, table.size());
		for(int i = 0; i < capacity; ++i) {
			TestContext.assertTrue(table.get(i) == (char) i);
		}
		table.trimToSize();
		TestContext.assertEquals(capacity, table.size());
	}
	private void checkCharSelfInsertion(int index) {
		final int originalSize = 1030;
		final char[] values = new char[originalSize];
		for(int i = 0; i < originalSize; ++i) {
			values[i] = (char) i;
		}
		final FastCharTable table = new FastCharTable(values);
		TestContext.assertTrue(table.addAll(index, table));
		TestContext.assertEquals(originalSize << 1, table.size());
		for(int i = 0; i < table.size(); ++i) {
			final int source = i < index ? i
					: i < index + originalSize ? i - index : i - originalSize;
			TestContext.assertTrue(table.get(i) == values[source]);
		}
		table.trimToSize();
	}
	private void checkCharSharedTable() {
		final FastCharTable table = new FastCharTable();
		table.add((char) 1);
		table.add((char) 2);
		final FastCharTable shared = (FastCharTable) table.shared();
		final FastCharIterator iterator = (FastCharIterator) shared.iterator();
		TestContext.assertTrue(iterator.hasNext());
		TestContext.assertTrue(iterator.next() == (char) 1);
		iterator.remove();
		TestContext.assertEquals(1, shared.size());
		TestContext.assertTrue(shared.get(0) == (char) 2);
		final FastCharTable source = new FastCharTable(new char[] { (char) 1, (char) 2 });
		final FastCharTable unmodifiable = (FastCharTable) source.unmodifiable();
		final FastCharTable fromView = new FastCharTable();
		TestContext.assertTrue(fromView.addAll(unmodifiable));
		TestContext.assertTrue(source.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(source));
		final FastCharTable sourceShared = (FastCharTable) source.shared();
		source.add((char) 3);
		TestContext.assertEquals(3, unmodifiable.size());
		TestContext.assertEquals(3, sourceShared.size());
		TestContext.assertTrue(unmodifiable.get(2) == (char) 3);
		TestContext.assertTrue(sourceShared.get(2) == (char) 3);
		source.remove(2);
		TestContext.assertEquals(2, unmodifiable.size());
		TestContext.assertEquals(2, sourceShared.size());
		final FastCharTable fromShared = new FastCharTable();
		TestContext.assertTrue(fromShared.addAll((FastCharTable) source.shared()));
		final FastCharTable unmodifiableOwner = new FastCharTable(new char[] { (char) 1, (char) 2 });
		TestContext.assertTrue(unmodifiableOwner.addAll(1,
				(FastCharTable) unmodifiableOwner.unmodifiable()));
		TestContext.assertTrue(unmodifiableOwner.equals(new FastCharTable(new char[] { (char) 1, (char) 1, (char) 2, (char) 2 })));
		final FastCharTable sharedOwner = new FastCharTable(new char[] { (char) 1, (char) 2 });
		final FastCharTable ownedShared = (FastCharTable) sharedOwner.shared();
		TestContext.assertTrue(sharedOwner.addAll(1,
				ownedShared));
		TestContext.assertTrue(sharedOwner.equals(new FastCharTable(new char[] { (char) 1, (char) 1, (char) 2, (char) 2 })));
		final FastCharTable receiverBacking = new FastCharTable(
				new char[] { (char) 1, (char) 2 });
		final FastCharTable receiverShared = (FastCharTable) receiverBacking.shared();
		TestContext.assertTrue(receiverShared.addAll(1, receiverBacking));
		TestContext.assertTrue(receiverShared.equals(new FastCharTable(
				new char[] { (char) 1, (char) 1, (char) 2, (char) 2 })));
		TestContext.assertTrue(source.unmodifiable() == source.unmodifiable());
		final FastCharTable sharedUnmod = (FastCharTable) sourceShared.unmodifiable();
		TestContext.assertTrue(sharedUnmod == sourceShared.unmodifiable());
		TestContext.assertEquals(source.size(), sharedUnmod.size());
		TestContext.assertTrue(sharedUnmod.equals(source));
		sourceShared.add((char) 3);
		TestContext.assertEquals(3, sharedUnmod.size());
		TestContext.assertTrue(sharedUnmod.get(2) == (char) 3);
		sourceShared.remove(2);
		TestContext.assertEquals(2, sharedUnmod.size());
		boolean threwAdd = false;
		try { sharedUnmod.add((char) 3); } catch(final UnsupportedOperationException uoe) { threwAdd = true; }
		TestContext.assertTrue(threwAdd);
		boolean threwClear = false;
		try { sharedUnmod.clear(); } catch(final UnsupportedOperationException uoe) { threwClear = true; }
		TestContext.assertTrue(threwClear);
		final FastCharIterator suIt = (FastCharIterator) sharedUnmod.iterator();
		TestContext.assertTrue(suIt.hasNext());
		suIt.next();
		boolean threwItRem = false;
		try { suIt.remove(); } catch(final UnsupportedOperationException uoe) { threwItRem = true; }
		TestContext.assertTrue(threwItRem);
		try {
			final FastCharTable clonedTbl = (FastCharTable) source.clone();
			TestContext.assertTrue(clonedTbl.unmodifiable() != source.unmodifiable());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
		final FastCharTable suSelf = new FastCharTable(new char[] { (char) 1, (char) 2 });
		final FastCharTable suSelfShared = (FastCharTable) suSelf.shared();
		final FastCharTable suView = (FastCharTable) suSelfShared.unmodifiable();
		TestContext.assertTrue(suSelf.addAll(1, suView));
		TestContext.assertTrue(suSelf.equals(new FastCharTable(new char[] { (char) 1, (char) 1, (char) 2, (char) 2 })));
		TestContext.assertTrue(suSelfShared.addAll(1, suView));
		TestContext.assertTrue(suSelfShared.equals(new FastCharTable(new char[] { (char) 1, (char) 1, (char) 1, (char) 2, (char) 2, (char) 1, (char) 2, (char) 2 })));
	}
	private void checkCharSharedSet() {
		final FastCharSet set = new FastCharSet();
		set.add((char) 1);
		set.add((char) 2);
		final FastCharSet shared = (FastCharSet) set.shared();
		final FastCharIterator iterator = (FastCharIterator) shared.iterator();
		TestContext.assertTrue(iterator.hasNext());
		final char removed = iterator.next();
		iterator.remove();
		TestContext.assertFalse(shared.contains(removed));
		TestContext.assertEquals(1, shared.size());
		final FastCharSet source = new FastCharSet(new char[] { (char) 1, (char) 2 });
		final FastCharSet unmodifiable = (FastCharSet) source.unmodifiable();
		final FastCharSet copied = new FastCharSet(unmodifiable);
		TestContext.assertTrue(copied.equals(source));
		final FastCharSet sourceShared = (FastCharSet) source.shared();
		TestContext.assertTrue(source.remove((char) 1));
		TestContext.assertFalse(unmodifiable.contains((char) 1));
		TestContext.assertFalse(sourceShared.contains((char) 1));
		TestContext.assertTrue(source.add((char) 1));
		TestContext.assertTrue(unmodifiable.contains((char) 1));
		TestContext.assertTrue(sourceShared.contains((char) 1));
		final FastCharSet target = (FastCharSet) new FastCharSet().shared();
		TestContext.assertTrue(target.addAll(unmodifiable));
		TestContext.assertTrue(target.containsAll(unmodifiable));
		TestContext.assertTrue(target.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(target));
		TestContext.assertTrue(target.removeAll((FastCharSet) source.shared()));
		TestContext.assertEquals(0, target.size());
		TestContext.assertTrue(target.addAll(unmodifiable));
		final FastCharSet retained = new FastCharSet(new char[] { (char) 2 });
		TestContext.assertTrue(target.retainAll((FastCharSet) retained.shared()));
		TestContext.assertEquals(1, target.size());
		TestContext.assertTrue(target.contains((char) 2));
		TestContext.assertTrue(source.unmodifiable() == source.unmodifiable());
		final FastCharSet sharedUnmod = (FastCharSet) sourceShared.unmodifiable();
		TestContext.assertTrue(sharedUnmod == sourceShared.unmodifiable());
		TestContext.assertEquals(2, sharedUnmod.size());
		TestContext.assertTrue(sourceShared.remove((char) 1));
		TestContext.assertFalse(sharedUnmod.contains((char) 1));
		TestContext.assertTrue(sourceShared.add((char) 1));
		TestContext.assertTrue(sharedUnmod.contains((char) 1));
		boolean threwAdd = false;
		try { sharedUnmod.add((char) 1); } catch(final UnsupportedOperationException uoe) { threwAdd = true; }
		TestContext.assertTrue(threwAdd);
		boolean threwClear = false;
		try { sharedUnmod.clear(); } catch(final UnsupportedOperationException uoe) { threwClear = true; }
		TestContext.assertTrue(threwClear);
		final FastCharIterator suIt = (FastCharIterator) sharedUnmod.iterator();
		TestContext.assertTrue(suIt.hasNext());
		suIt.next();
		boolean threwItRem = false;
		try { suIt.remove(); } catch(final UnsupportedOperationException uoe) { threwItRem = true; }
		TestContext.assertTrue(threwItRem);
		try {
			final FastCharSet clonedSet = (FastCharSet) source.clone();
			TestContext.assertTrue(clonedSet.unmodifiable() != source.unmodifiable());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkDoubleCapacity(int capacity) {
		final FastDoubleTable table = new FastDoubleTable(capacity);
		for(int i = 0; i < capacity; ++i) {
			table.add((double) i);
		}
		TestContext.assertEquals(capacity, table.size());
		for(int i = 0; i < capacity; ++i) {
			TestContext.assertTrue(table.get(i) == (double) i);
		}
		table.trimToSize();
		TestContext.assertEquals(capacity, table.size());
	}
	private void checkDoubleSelfInsertion(int index) {
		final int originalSize = 1030;
		final double[] values = new double[originalSize];
		for(int i = 0; i < originalSize; ++i) {
			values[i] = (double) i;
		}
		final FastDoubleTable table = new FastDoubleTable(values);
		TestContext.assertTrue(table.addAll(index, table));
		TestContext.assertEquals(originalSize << 1, table.size());
		for(int i = 0; i < table.size(); ++i) {
			final int source = i < index ? i
					: i < index + originalSize ? i - index : i - originalSize;
			TestContext.assertTrue(table.get(i) == values[source]);
		}
		table.trimToSize();
	}
	private void checkDoubleSharedTable() {
		final FastDoubleTable table = new FastDoubleTable();
		table.add(1.0);
		table.add(2.0);
		final FastDoubleTable shared = (FastDoubleTable) table.shared();
		final FastDoubleIterator iterator = (FastDoubleIterator) shared.iterator();
		TestContext.assertTrue(iterator.hasNext());
		TestContext.assertTrue(iterator.next() == 1.0);
		iterator.remove();
		TestContext.assertEquals(1, shared.size());
		TestContext.assertTrue(shared.get(0) == 2.0);
		final FastDoubleTable source = new FastDoubleTable(new double[] { 1.0, 2.0 });
		final FastDoubleTable unmodifiable = (FastDoubleTable) source.unmodifiable();
		final FastDoubleTable fromView = new FastDoubleTable();
		TestContext.assertTrue(fromView.addAll(unmodifiable));
		TestContext.assertTrue(source.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(source));
		final FastDoubleTable sourceShared = (FastDoubleTable) source.shared();
		source.add(3.0);
		TestContext.assertEquals(3, unmodifiable.size());
		TestContext.assertEquals(3, sourceShared.size());
		TestContext.assertTrue(unmodifiable.get(2) == 3.0);
		TestContext.assertTrue(sourceShared.get(2) == 3.0);
		source.remove(2);
		TestContext.assertEquals(2, unmodifiable.size());
		TestContext.assertEquals(2, sourceShared.size());
		final FastDoubleTable fromShared = new FastDoubleTable();
		TestContext.assertTrue(fromShared.addAll((FastDoubleTable) source.shared()));
		final FastDoubleTable unmodifiableOwner = new FastDoubleTable(new double[] { 1.0, 2.0 });
		TestContext.assertTrue(unmodifiableOwner.addAll(1,
				(FastDoubleTable) unmodifiableOwner.unmodifiable()));
		TestContext.assertTrue(unmodifiableOwner.equals(new FastDoubleTable(new double[] { 1.0, 1.0, 2.0, 2.0 })));
		final FastDoubleTable sharedOwner = new FastDoubleTable(new double[] { 1.0, 2.0 });
		final FastDoubleTable ownedShared = (FastDoubleTable) sharedOwner.shared();
		TestContext.assertTrue(sharedOwner.addAll(1,
				ownedShared));
		TestContext.assertTrue(sharedOwner.equals(new FastDoubleTable(new double[] { 1.0, 1.0, 2.0, 2.0 })));
		final FastDoubleTable receiverBacking = new FastDoubleTable(
				new double[] { 1.0, 2.0 });
		final FastDoubleTable receiverShared = (FastDoubleTable) receiverBacking.shared();
		TestContext.assertTrue(receiverShared.addAll(1, receiverBacking));
		TestContext.assertTrue(receiverShared.equals(new FastDoubleTable(
				new double[] { 1.0, 1.0, 2.0, 2.0 })));
		TestContext.assertTrue(source.unmodifiable() == source.unmodifiable());
		final FastDoubleTable sharedUnmod = (FastDoubleTable) sourceShared.unmodifiable();
		TestContext.assertTrue(sharedUnmod == sourceShared.unmodifiable());
		TestContext.assertEquals(source.size(), sharedUnmod.size());
		TestContext.assertTrue(sharedUnmod.equals(source));
		sourceShared.add(3.0);
		TestContext.assertEquals(3, sharedUnmod.size());
		TestContext.assertTrue(sharedUnmod.get(2) == 3.0);
		sourceShared.remove(2);
		TestContext.assertEquals(2, sharedUnmod.size());
		boolean threwAdd = false;
		try { sharedUnmod.add(3.0); } catch(final UnsupportedOperationException uoe) { threwAdd = true; }
		TestContext.assertTrue(threwAdd);
		boolean threwClear = false;
		try { sharedUnmod.clear(); } catch(final UnsupportedOperationException uoe) { threwClear = true; }
		TestContext.assertTrue(threwClear);
		final FastDoubleIterator suIt = (FastDoubleIterator) sharedUnmod.iterator();
		TestContext.assertTrue(suIt.hasNext());
		suIt.next();
		boolean threwItRem = false;
		try { suIt.remove(); } catch(final UnsupportedOperationException uoe) { threwItRem = true; }
		TestContext.assertTrue(threwItRem);
		try {
			final FastDoubleTable clonedTbl = (FastDoubleTable) source.clone();
			TestContext.assertTrue(clonedTbl.unmodifiable() != source.unmodifiable());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
		final FastDoubleTable suSelf = new FastDoubleTable(new double[] { 1.0, 2.0 });
		final FastDoubleTable suSelfShared = (FastDoubleTable) suSelf.shared();
		final FastDoubleTable suView = (FastDoubleTable) suSelfShared.unmodifiable();
		TestContext.assertTrue(suSelf.addAll(1, suView));
		TestContext.assertTrue(suSelf.equals(new FastDoubleTable(new double[] { 1.0, 1.0, 2.0, 2.0 })));
		TestContext.assertTrue(suSelfShared.addAll(1, suView));
		TestContext.assertTrue(suSelfShared.equals(new FastDoubleTable(new double[] { 1.0, 1.0, 1.0, 2.0, 2.0, 1.0, 2.0, 2.0 })));
	}
	private void checkDoubleSharedSet() {
		final FastDoubleSet set = new FastDoubleSet();
		set.add(1.0);
		set.add(2.0);
		final FastDoubleSet shared = (FastDoubleSet) set.shared();
		final FastDoubleIterator iterator = (FastDoubleIterator) shared.iterator();
		TestContext.assertTrue(iterator.hasNext());
		final double removed = iterator.next();
		iterator.remove();
		TestContext.assertFalse(shared.contains(removed));
		TestContext.assertEquals(1, shared.size());
		final FastDoubleSet source = new FastDoubleSet(new double[] { 1.0, 2.0 });
		final FastDoubleSet unmodifiable = (FastDoubleSet) source.unmodifiable();
		final FastDoubleSet copied = new FastDoubleSet(unmodifiable);
		TestContext.assertTrue(copied.equals(source));
		final FastDoubleSet sourceShared = (FastDoubleSet) source.shared();
		TestContext.assertTrue(source.remove(1.0));
		TestContext.assertFalse(unmodifiable.contains(1.0));
		TestContext.assertFalse(sourceShared.contains(1.0));
		TestContext.assertTrue(source.add(1.0));
		TestContext.assertTrue(unmodifiable.contains(1.0));
		TestContext.assertTrue(sourceShared.contains(1.0));
		final FastDoubleSet target = (FastDoubleSet) new FastDoubleSet().shared();
		TestContext.assertTrue(target.addAll(unmodifiable));
		TestContext.assertTrue(target.containsAll(unmodifiable));
		TestContext.assertTrue(target.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(target));
		TestContext.assertTrue(target.removeAll((FastDoubleSet) source.shared()));
		TestContext.assertEquals(0, target.size());
		TestContext.assertTrue(target.addAll(unmodifiable));
		final FastDoubleSet retained = new FastDoubleSet(new double[] { 2.0 });
		TestContext.assertTrue(target.retainAll((FastDoubleSet) retained.shared()));
		TestContext.assertEquals(1, target.size());
		TestContext.assertTrue(target.contains(2.0));
		TestContext.assertTrue(source.unmodifiable() == source.unmodifiable());
		final FastDoubleSet sharedUnmod = (FastDoubleSet) sourceShared.unmodifiable();
		TestContext.assertTrue(sharedUnmod == sourceShared.unmodifiable());
		TestContext.assertEquals(2, sharedUnmod.size());
		TestContext.assertTrue(sourceShared.remove(1.0));
		TestContext.assertFalse(sharedUnmod.contains(1.0));
		TestContext.assertTrue(sourceShared.add(1.0));
		TestContext.assertTrue(sharedUnmod.contains(1.0));
		boolean threwAdd = false;
		try { sharedUnmod.add(1.0); } catch(final UnsupportedOperationException uoe) { threwAdd = true; }
		TestContext.assertTrue(threwAdd);
		boolean threwClear = false;
		try { sharedUnmod.clear(); } catch(final UnsupportedOperationException uoe) { threwClear = true; }
		TestContext.assertTrue(threwClear);
		final FastDoubleIterator suIt = (FastDoubleIterator) sharedUnmod.iterator();
		TestContext.assertTrue(suIt.hasNext());
		suIt.next();
		boolean threwItRem = false;
		try { suIt.remove(); } catch(final UnsupportedOperationException uoe) { threwItRem = true; }
		TestContext.assertTrue(threwItRem);
		try {
			final FastDoubleSet clonedSet = (FastDoubleSet) source.clone();
			TestContext.assertTrue(clonedSet.unmodifiable() != source.unmodifiable());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkFloatCapacity(int capacity) {
		final FastFloatTable table = new FastFloatTable(capacity);
		for(int i = 0; i < capacity; ++i) {
			table.add((float) i);
		}
		TestContext.assertEquals(capacity, table.size());
		for(int i = 0; i < capacity; ++i) {
			TestContext.assertTrue(table.get(i) == (float) i);
		}
		table.trimToSize();
		TestContext.assertEquals(capacity, table.size());
	}
	private void checkFloatSelfInsertion(int index) {
		final int originalSize = 1030;
		final float[] values = new float[originalSize];
		for(int i = 0; i < originalSize; ++i) {
			values[i] = (float) i;
		}
		final FastFloatTable table = new FastFloatTable(values);
		TestContext.assertTrue(table.addAll(index, table));
		TestContext.assertEquals(originalSize << 1, table.size());
		for(int i = 0; i < table.size(); ++i) {
			final int source = i < index ? i
					: i < index + originalSize ? i - index : i - originalSize;
			TestContext.assertTrue(table.get(i) == values[source]);
		}
		table.trimToSize();
	}
	private void checkFloatSharedTable() {
		final FastFloatTable table = new FastFloatTable();
		table.add(1.0f);
		table.add(2.0f);
		final FastFloatTable shared = (FastFloatTable) table.shared();
		final FastFloatIterator iterator = (FastFloatIterator) shared.iterator();
		TestContext.assertTrue(iterator.hasNext());
		TestContext.assertTrue(iterator.next() == 1.0f);
		iterator.remove();
		TestContext.assertEquals(1, shared.size());
		TestContext.assertTrue(shared.get(0) == 2.0f);
		final FastFloatTable source = new FastFloatTable(new float[] { 1.0f, 2.0f });
		final FastFloatTable unmodifiable = (FastFloatTable) source.unmodifiable();
		final FastFloatTable fromView = new FastFloatTable();
		TestContext.assertTrue(fromView.addAll(unmodifiable));
		TestContext.assertTrue(source.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(source));
		final FastFloatTable sourceShared = (FastFloatTable) source.shared();
		source.add(3.0f);
		TestContext.assertEquals(3, unmodifiable.size());
		TestContext.assertEquals(3, sourceShared.size());
		TestContext.assertTrue(unmodifiable.get(2) == 3.0f);
		TestContext.assertTrue(sourceShared.get(2) == 3.0f);
		source.remove(2);
		TestContext.assertEquals(2, unmodifiable.size());
		TestContext.assertEquals(2, sourceShared.size());
		final FastFloatTable fromShared = new FastFloatTable();
		TestContext.assertTrue(fromShared.addAll((FastFloatTable) source.shared()));
		final FastFloatTable unmodifiableOwner = new FastFloatTable(new float[] { 1.0f, 2.0f });
		TestContext.assertTrue(unmodifiableOwner.addAll(1,
				(FastFloatTable) unmodifiableOwner.unmodifiable()));
		TestContext.assertTrue(unmodifiableOwner.equals(new FastFloatTable(new float[] { 1.0f, 1.0f, 2.0f, 2.0f })));
		final FastFloatTable sharedOwner = new FastFloatTable(new float[] { 1.0f, 2.0f });
		final FastFloatTable ownedShared = (FastFloatTable) sharedOwner.shared();
		TestContext.assertTrue(sharedOwner.addAll(1,
				ownedShared));
		TestContext.assertTrue(sharedOwner.equals(new FastFloatTable(new float[] { 1.0f, 1.0f, 2.0f, 2.0f })));
		final FastFloatTable receiverBacking = new FastFloatTable(
				new float[] { 1.0f, 2.0f });
		final FastFloatTable receiverShared = (FastFloatTable) receiverBacking.shared();
		TestContext.assertTrue(receiverShared.addAll(1, receiverBacking));
		TestContext.assertTrue(receiverShared.equals(new FastFloatTable(
				new float[] { 1.0f, 1.0f, 2.0f, 2.0f })));
		TestContext.assertTrue(source.unmodifiable() == source.unmodifiable());
		final FastFloatTable sharedUnmod = (FastFloatTable) sourceShared.unmodifiable();
		TestContext.assertTrue(sharedUnmod == sourceShared.unmodifiable());
		TestContext.assertEquals(source.size(), sharedUnmod.size());
		TestContext.assertTrue(sharedUnmod.equals(source));
		sourceShared.add(3.0f);
		TestContext.assertEquals(3, sharedUnmod.size());
		TestContext.assertTrue(sharedUnmod.get(2) == 3.0f);
		sourceShared.remove(2);
		TestContext.assertEquals(2, sharedUnmod.size());
		boolean threwAdd = false;
		try { sharedUnmod.add(3.0f); } catch(final UnsupportedOperationException uoe) { threwAdd = true; }
		TestContext.assertTrue(threwAdd);
		boolean threwClear = false;
		try { sharedUnmod.clear(); } catch(final UnsupportedOperationException uoe) { threwClear = true; }
		TestContext.assertTrue(threwClear);
		final FastFloatIterator suIt = (FastFloatIterator) sharedUnmod.iterator();
		TestContext.assertTrue(suIt.hasNext());
		suIt.next();
		boolean threwItRem = false;
		try { suIt.remove(); } catch(final UnsupportedOperationException uoe) { threwItRem = true; }
		TestContext.assertTrue(threwItRem);
		try {
			final FastFloatTable clonedTbl = (FastFloatTable) source.clone();
			TestContext.assertTrue(clonedTbl.unmodifiable() != source.unmodifiable());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
		final FastFloatTable suSelf = new FastFloatTable(new float[] { 1.0f, 2.0f });
		final FastFloatTable suSelfShared = (FastFloatTable) suSelf.shared();
		final FastFloatTable suView = (FastFloatTable) suSelfShared.unmodifiable();
		TestContext.assertTrue(suSelf.addAll(1, suView));
		TestContext.assertTrue(suSelf.equals(new FastFloatTable(new float[] { 1.0f, 1.0f, 2.0f, 2.0f })));
		TestContext.assertTrue(suSelfShared.addAll(1, suView));
		TestContext.assertTrue(suSelfShared.equals(new FastFloatTable(new float[] { 1.0f, 1.0f, 1.0f, 2.0f, 2.0f, 1.0f, 2.0f, 2.0f })));
	}
	private void checkFloatSharedSet() {
		final FastFloatSet set = new FastFloatSet();
		set.add(1.0f);
		set.add(2.0f);
		final FastFloatSet shared = (FastFloatSet) set.shared();
		final FastFloatIterator iterator = (FastFloatIterator) shared.iterator();
		TestContext.assertTrue(iterator.hasNext());
		final float removed = iterator.next();
		iterator.remove();
		TestContext.assertFalse(shared.contains(removed));
		TestContext.assertEquals(1, shared.size());
		final FastFloatSet source = new FastFloatSet(new float[] { 1.0f, 2.0f });
		final FastFloatSet unmodifiable = (FastFloatSet) source.unmodifiable();
		final FastFloatSet copied = new FastFloatSet(unmodifiable);
		TestContext.assertTrue(copied.equals(source));
		final FastFloatSet sourceShared = (FastFloatSet) source.shared();
		TestContext.assertTrue(source.remove(1.0f));
		TestContext.assertFalse(unmodifiable.contains(1.0f));
		TestContext.assertFalse(sourceShared.contains(1.0f));
		TestContext.assertTrue(source.add(1.0f));
		TestContext.assertTrue(unmodifiable.contains(1.0f));
		TestContext.assertTrue(sourceShared.contains(1.0f));
		final FastFloatSet target = (FastFloatSet) new FastFloatSet().shared();
		TestContext.assertTrue(target.addAll(unmodifiable));
		TestContext.assertTrue(target.containsAll(unmodifiable));
		TestContext.assertTrue(target.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(target));
		TestContext.assertTrue(target.removeAll((FastFloatSet) source.shared()));
		TestContext.assertEquals(0, target.size());
		TestContext.assertTrue(target.addAll(unmodifiable));
		final FastFloatSet retained = new FastFloatSet(new float[] { 2.0f });
		TestContext.assertTrue(target.retainAll((FastFloatSet) retained.shared()));
		TestContext.assertEquals(1, target.size());
		TestContext.assertTrue(target.contains(2.0f));
		TestContext.assertTrue(source.unmodifiable() == source.unmodifiable());
		final FastFloatSet sharedUnmod = (FastFloatSet) sourceShared.unmodifiable();
		TestContext.assertTrue(sharedUnmod == sourceShared.unmodifiable());
		TestContext.assertEquals(2, sharedUnmod.size());
		TestContext.assertTrue(sourceShared.remove(1.0f));
		TestContext.assertFalse(sharedUnmod.contains(1.0f));
		TestContext.assertTrue(sourceShared.add(1.0f));
		TestContext.assertTrue(sharedUnmod.contains(1.0f));
		boolean threwAdd = false;
		try { sharedUnmod.add(1.0f); } catch(final UnsupportedOperationException uoe) { threwAdd = true; }
		TestContext.assertTrue(threwAdd);
		boolean threwClear = false;
		try { sharedUnmod.clear(); } catch(final UnsupportedOperationException uoe) { threwClear = true; }
		TestContext.assertTrue(threwClear);
		final FastFloatIterator suIt = (FastFloatIterator) sharedUnmod.iterator();
		TestContext.assertTrue(suIt.hasNext());
		suIt.next();
		boolean threwItRem = false;
		try { suIt.remove(); } catch(final UnsupportedOperationException uoe) { threwItRem = true; }
		TestContext.assertTrue(threwItRem);
		try {
			final FastFloatSet clonedSet = (FastFloatSet) source.clone();
			TestContext.assertTrue(clonedSet.unmodifiable() != source.unmodifiable());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkIntCapacity(int capacity) {
		final FastIntTable table = new FastIntTable(capacity);
		for(int i = 0; i < capacity; ++i) {
			table.add(i);
		}
		TestContext.assertEquals(capacity, table.size());
		for(int i = 0; i < capacity; ++i) {
			TestContext.assertTrue(table.get(i) == i);
		}
		table.trimToSize();
		TestContext.assertEquals(capacity, table.size());
	}
	private void checkIntSelfInsertion(int index) {
		final int originalSize = 1030;
		final int[] values = new int[originalSize];
		for(int i = 0; i < originalSize; ++i) {
			values[i] = i;
		}
		final FastIntTable table = new FastIntTable(values);
		TestContext.assertTrue(table.addAll(index, table));
		TestContext.assertEquals(originalSize << 1, table.size());
		for(int i = 0; i < table.size(); ++i) {
			final int source = i < index ? i
					: i < index + originalSize ? i - index : i - originalSize;
			TestContext.assertTrue(table.get(i) == values[source]);
		}
		table.trimToSize();
	}
	private void checkIntSharedTable() {
		final FastIntTable table = new FastIntTable();
		table.add(1);
		table.add(2);
		final FastIntTable shared = (FastIntTable) table.shared();
		final FastIntIterator iterator = (FastIntIterator) shared.iterator();
		TestContext.assertTrue(iterator.hasNext());
		TestContext.assertTrue(iterator.next() == 1);
		iterator.remove();
		TestContext.assertEquals(1, shared.size());
		TestContext.assertTrue(shared.get(0) == 2);
		final FastIntTable source = new FastIntTable(new int[] { 1, 2 });
		final FastIntTable unmodifiable = (FastIntTable) source.unmodifiable();
		final FastIntTable fromView = new FastIntTable();
		TestContext.assertTrue(fromView.addAll(unmodifiable));
		TestContext.assertTrue(source.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(source));
		final FastIntTable sourceShared = (FastIntTable) source.shared();
		source.add(3);
		TestContext.assertEquals(3, unmodifiable.size());
		TestContext.assertEquals(3, sourceShared.size());
		TestContext.assertTrue(unmodifiable.get(2) == 3);
		TestContext.assertTrue(sourceShared.get(2) == 3);
		source.remove(2);
		TestContext.assertEquals(2, unmodifiable.size());
		TestContext.assertEquals(2, sourceShared.size());
		final FastIntTable fromShared = new FastIntTable();
		TestContext.assertTrue(fromShared.addAll((FastIntTable) source.shared()));
		final FastIntTable unmodifiableOwner = new FastIntTable(new int[] { 1, 2 });
		TestContext.assertTrue(unmodifiableOwner.addAll(1,
				(FastIntTable) unmodifiableOwner.unmodifiable()));
		TestContext.assertTrue(unmodifiableOwner.equals(new FastIntTable(new int[] { 1, 1, 2, 2 })));
		final FastIntTable sharedOwner = new FastIntTable(new int[] { 1, 2 });
		final FastIntTable ownedShared = (FastIntTable) sharedOwner.shared();
		TestContext.assertTrue(sharedOwner.addAll(1,
				ownedShared));
		TestContext.assertTrue(sharedOwner.equals(new FastIntTable(new int[] { 1, 1, 2, 2 })));
		final FastIntTable receiverBacking = new FastIntTable(
				new int[] { 1, 2 });
		final FastIntTable receiverShared = (FastIntTable) receiverBacking.shared();
		TestContext.assertTrue(receiverShared.addAll(1, receiverBacking));
		TestContext.assertTrue(receiverShared.equals(new FastIntTable(
				new int[] { 1, 1, 2, 2 })));
		TestContext.assertTrue(source.unmodifiable() == source.unmodifiable());
		final FastIntTable sharedUnmod = (FastIntTable) sourceShared.unmodifiable();
		TestContext.assertTrue(sharedUnmod == sourceShared.unmodifiable());
		TestContext.assertEquals(source.size(), sharedUnmod.size());
		TestContext.assertTrue(sharedUnmod.equals(source));
		sourceShared.add(3);
		TestContext.assertEquals(3, sharedUnmod.size());
		TestContext.assertTrue(sharedUnmod.get(2) == 3);
		sourceShared.remove(2);
		TestContext.assertEquals(2, sharedUnmod.size());
		boolean threwAdd = false;
		try { sharedUnmod.add(3); } catch(final UnsupportedOperationException uoe) { threwAdd = true; }
		TestContext.assertTrue(threwAdd);
		boolean threwClear = false;
		try { sharedUnmod.clear(); } catch(final UnsupportedOperationException uoe) { threwClear = true; }
		TestContext.assertTrue(threwClear);
		final FastIntIterator suIt = (FastIntIterator) sharedUnmod.iterator();
		TestContext.assertTrue(suIt.hasNext());
		suIt.next();
		boolean threwItRem = false;
		try { suIt.remove(); } catch(final UnsupportedOperationException uoe) { threwItRem = true; }
		TestContext.assertTrue(threwItRem);
		try {
			final FastIntTable clonedTbl = (FastIntTable) source.clone();
			TestContext.assertTrue(clonedTbl.unmodifiable() != source.unmodifiable());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
		final FastIntTable suSelf = new FastIntTable(new int[] { 1, 2 });
		final FastIntTable suSelfShared = (FastIntTable) suSelf.shared();
		final FastIntTable suView = (FastIntTable) suSelfShared.unmodifiable();
		TestContext.assertTrue(suSelf.addAll(1, suView));
		TestContext.assertTrue(suSelf.equals(new FastIntTable(new int[] { 1, 1, 2, 2 })));
		TestContext.assertTrue(suSelfShared.addAll(1, suView));
		TestContext.assertTrue(suSelfShared.equals(new FastIntTable(new int[] { 1, 1, 1, 2, 2, 1, 2, 2 })));
	}
	private void checkIntSharedSet() {
		final FastIntSet set = new FastIntSet();
		set.add(1);
		set.add(2);
		final FastIntSet shared = (FastIntSet) set.shared();
		final FastIntIterator iterator = (FastIntIterator) shared.iterator();
		TestContext.assertTrue(iterator.hasNext());
		final int removed = iterator.next();
		iterator.remove();
		TestContext.assertFalse(shared.contains(removed));
		TestContext.assertEquals(1, shared.size());
		final FastIntSet source = new FastIntSet(new int[] { 1, 2 });
		final FastIntSet unmodifiable = (FastIntSet) source.unmodifiable();
		final FastIntSet copied = new FastIntSet(unmodifiable);
		TestContext.assertTrue(copied.equals(source));
		final FastIntSet sourceShared = (FastIntSet) source.shared();
		TestContext.assertTrue(source.remove(1));
		TestContext.assertFalse(unmodifiable.contains(1));
		TestContext.assertFalse(sourceShared.contains(1));
		TestContext.assertTrue(source.add(1));
		TestContext.assertTrue(unmodifiable.contains(1));
		TestContext.assertTrue(sourceShared.contains(1));
		final FastIntSet target = (FastIntSet) new FastIntSet().shared();
		TestContext.assertTrue(target.addAll(unmodifiable));
		TestContext.assertTrue(target.containsAll(unmodifiable));
		TestContext.assertTrue(target.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(target));
		TestContext.assertTrue(target.removeAll((FastIntSet) source.shared()));
		TestContext.assertEquals(0, target.size());
		TestContext.assertTrue(target.addAll(unmodifiable));
		final FastIntSet retained = new FastIntSet(new int[] { 2 });
		TestContext.assertTrue(target.retainAll((FastIntSet) retained.shared()));
		TestContext.assertEquals(1, target.size());
		TestContext.assertTrue(target.contains(2));
		TestContext.assertTrue(source.unmodifiable() == source.unmodifiable());
		final FastIntSet sharedUnmod = (FastIntSet) sourceShared.unmodifiable();
		TestContext.assertTrue(sharedUnmod == sourceShared.unmodifiable());
		TestContext.assertEquals(2, sharedUnmod.size());
		TestContext.assertTrue(sourceShared.remove(1));
		TestContext.assertFalse(sharedUnmod.contains(1));
		TestContext.assertTrue(sourceShared.add(1));
		TestContext.assertTrue(sharedUnmod.contains(1));
		boolean threwAdd = false;
		try { sharedUnmod.add(1); } catch(final UnsupportedOperationException uoe) { threwAdd = true; }
		TestContext.assertTrue(threwAdd);
		boolean threwClear = false;
		try { sharedUnmod.clear(); } catch(final UnsupportedOperationException uoe) { threwClear = true; }
		TestContext.assertTrue(threwClear);
		final FastIntIterator suIt = (FastIntIterator) sharedUnmod.iterator();
		TestContext.assertTrue(suIt.hasNext());
		suIt.next();
		boolean threwItRem = false;
		try { suIt.remove(); } catch(final UnsupportedOperationException uoe) { threwItRem = true; }
		TestContext.assertTrue(threwItRem);
		try {
			final FastIntSet clonedSet = (FastIntSet) source.clone();
			TestContext.assertTrue(clonedSet.unmodifiable() != source.unmodifiable());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkLongCapacity(int capacity) {
		final FastLongTable table = new FastLongTable(capacity);
		for(int i = 0; i < capacity; ++i) {
			table.add((long) i);
		}
		TestContext.assertEquals(capacity, table.size());
		for(int i = 0; i < capacity; ++i) {
			TestContext.assertTrue(table.get(i) == (long) i);
		}
		table.trimToSize();
		TestContext.assertEquals(capacity, table.size());
	}
	private void checkLongSelfInsertion(int index) {
		final int originalSize = 1030;
		final long[] values = new long[originalSize];
		for(int i = 0; i < originalSize; ++i) {
			values[i] = (long) i;
		}
		final FastLongTable table = new FastLongTable(values);
		TestContext.assertTrue(table.addAll(index, table));
		TestContext.assertEquals(originalSize << 1, table.size());
		for(int i = 0; i < table.size(); ++i) {
			final int source = i < index ? i
					: i < index + originalSize ? i - index : i - originalSize;
			TestContext.assertTrue(table.get(i) == values[source]);
		}
		table.trimToSize();
	}
	private void checkLongSharedTable() {
		final FastLongTable table = new FastLongTable();
		table.add(1L);
		table.add(2L);
		final FastLongTable shared = (FastLongTable) table.shared();
		final FastLongIterator iterator = (FastLongIterator) shared.iterator();
		TestContext.assertTrue(iterator.hasNext());
		TestContext.assertTrue(iterator.next() == 1L);
		iterator.remove();
		TestContext.assertEquals(1, shared.size());
		TestContext.assertTrue(shared.get(0) == 2L);
		final FastLongTable source = new FastLongTable(new long[] { 1L, 2L });
		final FastLongTable unmodifiable = (FastLongTable) source.unmodifiable();
		final FastLongTable fromView = new FastLongTable();
		TestContext.assertTrue(fromView.addAll(unmodifiable));
		TestContext.assertTrue(source.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(source));
		final FastLongTable sourceShared = (FastLongTable) source.shared();
		source.add(3L);
		TestContext.assertEquals(3, unmodifiable.size());
		TestContext.assertEquals(3, sourceShared.size());
		TestContext.assertTrue(unmodifiable.get(2) == 3L);
		TestContext.assertTrue(sourceShared.get(2) == 3L);
		source.remove(2);
		TestContext.assertEquals(2, unmodifiable.size());
		TestContext.assertEquals(2, sourceShared.size());
		final FastLongTable fromShared = new FastLongTable();
		TestContext.assertTrue(fromShared.addAll((FastLongTable) source.shared()));
		final FastLongTable unmodifiableOwner = new FastLongTable(new long[] { 1L, 2L });
		TestContext.assertTrue(unmodifiableOwner.addAll(1,
				(FastLongTable) unmodifiableOwner.unmodifiable()));
		TestContext.assertTrue(unmodifiableOwner.equals(new FastLongTable(new long[] { 1L, 1L, 2L, 2L })));
		final FastLongTable sharedOwner = new FastLongTable(new long[] { 1L, 2L });
		final FastLongTable ownedShared = (FastLongTable) sharedOwner.shared();
		TestContext.assertTrue(sharedOwner.addAll(1,
				ownedShared));
		TestContext.assertTrue(sharedOwner.equals(new FastLongTable(new long[] { 1L, 1L, 2L, 2L })));
		final FastLongTable receiverBacking = new FastLongTable(
				new long[] { 1L, 2L });
		final FastLongTable receiverShared = (FastLongTable) receiverBacking.shared();
		TestContext.assertTrue(receiverShared.addAll(1, receiverBacking));
		TestContext.assertTrue(receiverShared.equals(new FastLongTable(
				new long[] { 1L, 1L, 2L, 2L })));
		TestContext.assertTrue(source.unmodifiable() == source.unmodifiable());
		final FastLongTable sharedUnmod = (FastLongTable) sourceShared.unmodifiable();
		TestContext.assertTrue(sharedUnmod == sourceShared.unmodifiable());
		TestContext.assertEquals(source.size(), sharedUnmod.size());
		TestContext.assertTrue(sharedUnmod.equals(source));
		sourceShared.add(3L);
		TestContext.assertEquals(3, sharedUnmod.size());
		TestContext.assertTrue(sharedUnmod.get(2) == 3L);
		sourceShared.remove(2);
		TestContext.assertEquals(2, sharedUnmod.size());
		boolean threwAdd = false;
		try { sharedUnmod.add(3L); } catch(final UnsupportedOperationException uoe) { threwAdd = true; }
		TestContext.assertTrue(threwAdd);
		boolean threwClear = false;
		try { sharedUnmod.clear(); } catch(final UnsupportedOperationException uoe) { threwClear = true; }
		TestContext.assertTrue(threwClear);
		final FastLongIterator suIt = (FastLongIterator) sharedUnmod.iterator();
		TestContext.assertTrue(suIt.hasNext());
		suIt.next();
		boolean threwItRem = false;
		try { suIt.remove(); } catch(final UnsupportedOperationException uoe) { threwItRem = true; }
		TestContext.assertTrue(threwItRem);
		try {
			final FastLongTable clonedTbl = (FastLongTable) source.clone();
			TestContext.assertTrue(clonedTbl.unmodifiable() != source.unmodifiable());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
		final FastLongTable suSelf = new FastLongTable(new long[] { 1L, 2L });
		final FastLongTable suSelfShared = (FastLongTable) suSelf.shared();
		final FastLongTable suView = (FastLongTable) suSelfShared.unmodifiable();
		TestContext.assertTrue(suSelf.addAll(1, suView));
		TestContext.assertTrue(suSelf.equals(new FastLongTable(new long[] { 1L, 1L, 2L, 2L })));
		TestContext.assertTrue(suSelfShared.addAll(1, suView));
		TestContext.assertTrue(suSelfShared.equals(new FastLongTable(new long[] { 1L, 1L, 1L, 2L, 2L, 1L, 2L, 2L })));
	}
	private void checkLongSharedSet() {
		final FastLongSet set = new FastLongSet();
		set.add(1L);
		set.add(2L);
		final FastLongSet shared = (FastLongSet) set.shared();
		final FastLongIterator iterator = (FastLongIterator) shared.iterator();
		TestContext.assertTrue(iterator.hasNext());
		final long removed = iterator.next();
		iterator.remove();
		TestContext.assertFalse(shared.contains(removed));
		TestContext.assertEquals(1, shared.size());
		final FastLongSet source = new FastLongSet(new long[] { 1L, 2L });
		final FastLongSet unmodifiable = (FastLongSet) source.unmodifiable();
		final FastLongSet copied = new FastLongSet(unmodifiable);
		TestContext.assertTrue(copied.equals(source));
		final FastLongSet sourceShared = (FastLongSet) source.shared();
		TestContext.assertTrue(source.remove(1L));
		TestContext.assertFalse(unmodifiable.contains(1L));
		TestContext.assertFalse(sourceShared.contains(1L));
		TestContext.assertTrue(source.add(1L));
		TestContext.assertTrue(unmodifiable.contains(1L));
		TestContext.assertTrue(sourceShared.contains(1L));
		final FastLongSet target = (FastLongSet) new FastLongSet().shared();
		TestContext.assertTrue(target.addAll(unmodifiable));
		TestContext.assertTrue(target.containsAll(unmodifiable));
		TestContext.assertTrue(target.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(target));
		TestContext.assertTrue(target.removeAll((FastLongSet) source.shared()));
		TestContext.assertEquals(0, target.size());
		TestContext.assertTrue(target.addAll(unmodifiable));
		final FastLongSet retained = new FastLongSet(new long[] { 2L });
		TestContext.assertTrue(target.retainAll((FastLongSet) retained.shared()));
		TestContext.assertEquals(1, target.size());
		TestContext.assertTrue(target.contains(2L));
		TestContext.assertTrue(source.unmodifiable() == source.unmodifiable());
		final FastLongSet sharedUnmod = (FastLongSet) sourceShared.unmodifiable();
		TestContext.assertTrue(sharedUnmod == sourceShared.unmodifiable());
		TestContext.assertEquals(2, sharedUnmod.size());
		TestContext.assertTrue(sourceShared.remove(1L));
		TestContext.assertFalse(sharedUnmod.contains(1L));
		TestContext.assertTrue(sourceShared.add(1L));
		TestContext.assertTrue(sharedUnmod.contains(1L));
		boolean threwAdd = false;
		try { sharedUnmod.add(1L); } catch(final UnsupportedOperationException uoe) { threwAdd = true; }
		TestContext.assertTrue(threwAdd);
		boolean threwClear = false;
		try { sharedUnmod.clear(); } catch(final UnsupportedOperationException uoe) { threwClear = true; }
		TestContext.assertTrue(threwClear);
		final FastLongIterator suIt = (FastLongIterator) sharedUnmod.iterator();
		TestContext.assertTrue(suIt.hasNext());
		suIt.next();
		boolean threwItRem = false;
		try { suIt.remove(); } catch(final UnsupportedOperationException uoe) { threwItRem = true; }
		TestContext.assertTrue(threwItRem);
		try {
			final FastLongSet clonedSet = (FastLongSet) source.clone();
			TestContext.assertTrue(clonedSet.unmodifiable() != source.unmodifiable());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkShortCapacity(int capacity) {
		final FastShortTable table = new FastShortTable(capacity);
		for(int i = 0; i < capacity; ++i) {
			table.add((short) i);
		}
		TestContext.assertEquals(capacity, table.size());
		for(int i = 0; i < capacity; ++i) {
			TestContext.assertTrue(table.get(i) == (short) i);
		}
		table.trimToSize();
		TestContext.assertEquals(capacity, table.size());
	}
	private void checkShortSelfInsertion(int index) {
		final int originalSize = 1030;
		final short[] values = new short[originalSize];
		for(int i = 0; i < originalSize; ++i) {
			values[i] = (short) i;
		}
		final FastShortTable table = new FastShortTable(values);
		TestContext.assertTrue(table.addAll(index, table));
		TestContext.assertEquals(originalSize << 1, table.size());
		for(int i = 0; i < table.size(); ++i) {
			final int source = i < index ? i
					: i < index + originalSize ? i - index : i - originalSize;
			TestContext.assertTrue(table.get(i) == values[source]);
		}
		table.trimToSize();
	}
	private void checkShortSharedTable() {
		final FastShortTable table = new FastShortTable();
		table.add((short) 1);
		table.add((short) 2);
		final FastShortTable shared = (FastShortTable) table.shared();
		final FastShortIterator iterator = (FastShortIterator) shared.iterator();
		TestContext.assertTrue(iterator.hasNext());
		TestContext.assertTrue(iterator.next() == (short) 1);
		iterator.remove();
		TestContext.assertEquals(1, shared.size());
		TestContext.assertTrue(shared.get(0) == (short) 2);
		final FastShortTable source = new FastShortTable(new short[] { (short) 1, (short) 2 });
		final FastShortTable unmodifiable = (FastShortTable) source.unmodifiable();
		final FastShortTable fromView = new FastShortTable();
		TestContext.assertTrue(fromView.addAll(unmodifiable));
		TestContext.assertTrue(source.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(source));
		final FastShortTable sourceShared = (FastShortTable) source.shared();
		source.add((short) 3);
		TestContext.assertEquals(3, unmodifiable.size());
		TestContext.assertEquals(3, sourceShared.size());
		TestContext.assertTrue(unmodifiable.get(2) == (short) 3);
		TestContext.assertTrue(sourceShared.get(2) == (short) 3);
		source.remove(2);
		TestContext.assertEquals(2, unmodifiable.size());
		TestContext.assertEquals(2, sourceShared.size());
		final FastShortTable fromShared = new FastShortTable();
		TestContext.assertTrue(fromShared.addAll((FastShortTable) source.shared()));
		final FastShortTable unmodifiableOwner = new FastShortTable(new short[] { (short) 1, (short) 2 });
		TestContext.assertTrue(unmodifiableOwner.addAll(1,
				(FastShortTable) unmodifiableOwner.unmodifiable()));
		TestContext.assertTrue(unmodifiableOwner.equals(new FastShortTable(new short[] { (short) 1, (short) 1, (short) 2, (short) 2 })));
		final FastShortTable sharedOwner = new FastShortTable(new short[] { (short) 1, (short) 2 });
		final FastShortTable ownedShared = (FastShortTable) sharedOwner.shared();
		TestContext.assertTrue(sharedOwner.addAll(1,
				ownedShared));
		TestContext.assertTrue(sharedOwner.equals(new FastShortTable(new short[] { (short) 1, (short) 1, (short) 2, (short) 2 })));
		final FastShortTable receiverBacking = new FastShortTable(
				new short[] { (short) 1, (short) 2 });
		final FastShortTable receiverShared = (FastShortTable) receiverBacking.shared();
		TestContext.assertTrue(receiverShared.addAll(1, receiverBacking));
		TestContext.assertTrue(receiverShared.equals(new FastShortTable(
				new short[] { (short) 1, (short) 1, (short) 2, (short) 2 })));
		TestContext.assertTrue(source.unmodifiable() == source.unmodifiable());
		final FastShortTable sharedUnmod = (FastShortTable) sourceShared.unmodifiable();
		TestContext.assertTrue(sharedUnmod == sourceShared.unmodifiable());
		TestContext.assertEquals(source.size(), sharedUnmod.size());
		TestContext.assertTrue(sharedUnmod.equals(source));
		sourceShared.add((short) 3);
		TestContext.assertEquals(3, sharedUnmod.size());
		TestContext.assertTrue(sharedUnmod.get(2) == (short) 3);
		sourceShared.remove(2);
		TestContext.assertEquals(2, sharedUnmod.size());
		boolean threwAdd = false;
		try { sharedUnmod.add((short) 3); } catch(final UnsupportedOperationException uoe) { threwAdd = true; }
		TestContext.assertTrue(threwAdd);
		boolean threwClear = false;
		try { sharedUnmod.clear(); } catch(final UnsupportedOperationException uoe) { threwClear = true; }
		TestContext.assertTrue(threwClear);
		final FastShortIterator suIt = (FastShortIterator) sharedUnmod.iterator();
		TestContext.assertTrue(suIt.hasNext());
		suIt.next();
		boolean threwItRem = false;
		try { suIt.remove(); } catch(final UnsupportedOperationException uoe) { threwItRem = true; }
		TestContext.assertTrue(threwItRem);
		try {
			final FastShortTable clonedTbl = (FastShortTable) source.clone();
			TestContext.assertTrue(clonedTbl.unmodifiable() != source.unmodifiable());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
		final FastShortTable suSelf = new FastShortTable(new short[] { (short) 1, (short) 2 });
		final FastShortTable suSelfShared = (FastShortTable) suSelf.shared();
		final FastShortTable suView = (FastShortTable) suSelfShared.unmodifiable();
		TestContext.assertTrue(suSelf.addAll(1, suView));
		TestContext.assertTrue(suSelf.equals(new FastShortTable(new short[] { (short) 1, (short) 1, (short) 2, (short) 2 })));
		TestContext.assertTrue(suSelfShared.addAll(1, suView));
		TestContext.assertTrue(suSelfShared.equals(new FastShortTable(new short[] { (short) 1, (short) 1, (short) 1, (short) 2, (short) 2, (short) 1, (short) 2, (short) 2 })));
	}
	private void checkShortSharedSet() {
		final FastShortSet set = new FastShortSet();
		set.add((short) 1);
		set.add((short) 2);
		final FastShortSet shared = (FastShortSet) set.shared();
		final FastShortIterator iterator = (FastShortIterator) shared.iterator();
		TestContext.assertTrue(iterator.hasNext());
		final short removed = iterator.next();
		iterator.remove();
		TestContext.assertFalse(shared.contains(removed));
		TestContext.assertEquals(1, shared.size());
		final FastShortSet source = new FastShortSet(new short[] { (short) 1, (short) 2 });
		final FastShortSet unmodifiable = (FastShortSet) source.unmodifiable();
		final FastShortSet copied = new FastShortSet(unmodifiable);
		TestContext.assertTrue(copied.equals(source));
		final FastShortSet sourceShared = (FastShortSet) source.shared();
		TestContext.assertTrue(source.remove((short) 1));
		TestContext.assertFalse(unmodifiable.contains((short) 1));
		TestContext.assertFalse(sourceShared.contains((short) 1));
		TestContext.assertTrue(source.add((short) 1));
		TestContext.assertTrue(unmodifiable.contains((short) 1));
		TestContext.assertTrue(sourceShared.contains((short) 1));
		final FastShortSet target = (FastShortSet) new FastShortSet().shared();
		TestContext.assertTrue(target.addAll(unmodifiable));
		TestContext.assertTrue(target.containsAll(unmodifiable));
		TestContext.assertTrue(target.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(target));
		TestContext.assertTrue(target.removeAll((FastShortSet) source.shared()));
		TestContext.assertEquals(0, target.size());
		TestContext.assertTrue(target.addAll(unmodifiable));
		final FastShortSet retained = new FastShortSet(new short[] { (short) 2 });
		TestContext.assertTrue(target.retainAll((FastShortSet) retained.shared()));
		TestContext.assertEquals(1, target.size());
		TestContext.assertTrue(target.contains((short) 2));
		TestContext.assertTrue(source.unmodifiable() == source.unmodifiable());
		final FastShortSet sharedUnmod = (FastShortSet) sourceShared.unmodifiable();
		TestContext.assertTrue(sharedUnmod == sourceShared.unmodifiable());
		TestContext.assertEquals(2, sharedUnmod.size());
		TestContext.assertTrue(sourceShared.remove((short) 1));
		TestContext.assertFalse(sharedUnmod.contains((short) 1));
		TestContext.assertTrue(sourceShared.add((short) 1));
		TestContext.assertTrue(sharedUnmod.contains((short) 1));
		boolean threwAdd = false;
		try { sharedUnmod.add((short) 1); } catch(final UnsupportedOperationException uoe) { threwAdd = true; }
		TestContext.assertTrue(threwAdd);
		boolean threwClear = false;
		try { sharedUnmod.clear(); } catch(final UnsupportedOperationException uoe) { threwClear = true; }
		TestContext.assertTrue(threwClear);
		final FastShortIterator suIt = (FastShortIterator) sharedUnmod.iterator();
		TestContext.assertTrue(suIt.hasNext());
		suIt.next();
		boolean threwItRem = false;
		try { suIt.remove(); } catch(final UnsupportedOperationException uoe) { threwItRem = true; }
		TestContext.assertTrue(threwItRem);
		try {
			final FastShortSet clonedSet = (FastShortSet) source.clone();
			TestContext.assertTrue(clonedSet.unmodifiable() != source.unmodifiable());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkBooleanSetEmptyFastPaths() {
		final boolean[] emptyValues = new boolean[0];
		final boolean[] presentValues = new boolean[] { true };
		final FastBooleanSet emptySource = new FastBooleanSet();
		final FastBooleanSet source = new FastBooleanSet(presentValues);
		final FastBooleanSet set = new FastBooleanSet();
		TestContext.assertTrue(set.containsAll((boolean[]) null));
		TestContext.assertTrue(set.containsAll(emptyValues));
		TestContext.assertTrue(set.containsAll((FastBooleanSet) null));
		TestContext.assertTrue(set.containsAll(emptySource));
		TestContext.assertFalse(set.containsAll(presentValues));
		TestContext.assertFalse(set.containsAll(source));
		TestContext.assertFalse(set.contains(true));
		TestContext.assertFalse(set.remove(true));
		set.clear();
		final boolean[] firstEmptyArray = set.toArray();
		TestContext.assertEquals(0, firstEmptyArray.length);
		TestContext.assertFalse(firstEmptyArray == set.toArray());
		TestContext.assertEquals(0, set.hashCode());
		TestContext.assertFalse(set.iterator().hasNext());
		final FastBooleanSet shared = (FastBooleanSet) set.shared();
		final FastBooleanSet unmodifiable = (FastBooleanSet) set.unmodifiable();
		final FastBooleanSet emptyView = (FastBooleanSet) emptySource.shared();
		final FastBooleanSet sourceView = (FastBooleanSet) source.unmodifiable();
		TestContext.assertTrue(shared.containsAll((boolean[]) null));
		TestContext.assertTrue(unmodifiable.containsAll((FastBooleanSet) null));
		TestContext.assertTrue(shared.containsAll(emptyValues));
		TestContext.assertTrue(unmodifiable.containsAll(emptyView));
		TestContext.assertFalse(shared.containsAll(presentValues));
		TestContext.assertFalse(unmodifiable.containsAll(sourceView));
		TestContext.assertFalse(shared.contains(true));
		TestContext.assertFalse(shared.remove(true));
		TestContext.assertFalse(unmodifiable.contains(true));
		TestContext.assertEquals(0, shared.toArray().length);
		TestContext.assertEquals(0, unmodifiable.toArray().length);
		TestContext.assertEquals(0, shared.hashCode());
		TestContext.assertEquals(0, unmodifiable.hashCode());
		TestContext.assertFalse(shared.iterator().hasNext());
		TestContext.assertFalse(unmodifiable.iterator().hasNext());
		shared.clear();
		TestContext.assertTrue(shared.add(true));
		TestContext.assertTrue(set.containsAll(presentValues));
		TestContext.assertTrue(shared.containsAll(sourceView));
		TestContext.assertTrue(unmodifiable.containsAll(sourceView));
	}
	private void checkByteSetEmptyFastPaths() {
		final byte[] emptyValues = new byte[0];
		final byte[] presentValues = new byte[] { (byte) 7 };
		final FastByteSet emptySource = new FastByteSet();
		final FastByteSet source = new FastByteSet(presentValues);
		final FastByteSet set = new FastByteSet(16);
		TestContext.assertTrue(set.containsAll((byte[]) null));
		TestContext.assertTrue(set.containsAll(emptyValues));
		TestContext.assertTrue(set.containsAll((FastByteSet) null));
		TestContext.assertTrue(set.containsAll(emptySource));
		TestContext.assertFalse(set.containsAll(presentValues));
		TestContext.assertFalse(set.containsAll(source));
		TestContext.assertFalse(set.contains((byte) 7));
		TestContext.assertFalse(set.remove((byte) 7));
		set.clear();
		final byte[] firstEmptyArray = set.toArray();
		TestContext.assertEquals(0, firstEmptyArray.length);
		TestContext.assertFalse(firstEmptyArray == set.toArray());
		TestContext.assertEquals(0, set.hashCode());
		TestContext.assertFalse(set.iterator().hasNext());
		TestContext.assertTrue(set.add((byte) 1));
		TestContext.assertTrue(set.add((byte) 2));
		TestContext.assertTrue(set.remove((byte) 1));
		TestContext.assertTrue(set.remove((byte) 2));
		TestContext.assertEquals(0, set.size());
		TestContext.assertFalse(set.contains((byte) 7));
		TestContext.assertFalse(set.remove((byte) 7));
		TestContext.assertEquals(0, set.toArray().length);
		TestContext.assertEquals(0, set.hashCode());
		TestContext.assertFalse(set.iterator().hasNext());
		final FastByteSet shared = (FastByteSet) set.shared();
		final FastByteSet unmodifiable = (FastByteSet) set.unmodifiable();
		final FastByteSet emptyView = (FastByteSet) emptySource.shared();
		final FastByteSet sourceView = (FastByteSet) source.unmodifiable();
		TestContext.assertTrue(shared.containsAll((byte[]) null));
		TestContext.assertTrue(unmodifiable.containsAll((FastByteSet) null));
		TestContext.assertTrue(shared.containsAll(emptyValues));
		TestContext.assertTrue(unmodifiable.containsAll(emptyView));
		TestContext.assertFalse(shared.containsAll(presentValues));
		TestContext.assertFalse(unmodifiable.containsAll(sourceView));
		TestContext.assertFalse(shared.contains((byte) 7));
		TestContext.assertFalse(shared.remove((byte) 7));
		TestContext.assertFalse(unmodifiable.contains((byte) 7));
		TestContext.assertEquals(0, shared.toArray().length);
		TestContext.assertEquals(0, unmodifiable.toArray().length);
		TestContext.assertEquals(0, shared.hashCode());
		TestContext.assertEquals(0, unmodifiable.hashCode());
		TestContext.assertFalse(shared.iterator().hasNext());
		TestContext.assertFalse(unmodifiable.iterator().hasNext());
		shared.clear();
		TestContext.assertTrue(shared.add((byte) 7));
		TestContext.assertTrue(set.containsAll(presentValues));
		TestContext.assertTrue(shared.containsAll(sourceView));
		TestContext.assertTrue(unmodifiable.containsAll(sourceView));
	}
	private void checkCharSetEmptyFastPaths() {
		final char[] emptyValues = new char[0];
		final char[] presentValues = new char[] { (char) 7 };
		final FastCharSet emptySource = new FastCharSet();
		final FastCharSet source = new FastCharSet(presentValues);
		final FastCharSet set = new FastCharSet(16);
		TestContext.assertTrue(set.containsAll((char[]) null));
		TestContext.assertTrue(set.containsAll(emptyValues));
		TestContext.assertTrue(set.containsAll((FastCharSet) null));
		TestContext.assertTrue(set.containsAll(emptySource));
		TestContext.assertFalse(set.containsAll(presentValues));
		TestContext.assertFalse(set.containsAll(source));
		TestContext.assertFalse(set.contains((char) 7));
		TestContext.assertFalse(set.remove((char) 7));
		set.clear();
		final char[] firstEmptyArray = set.toArray();
		TestContext.assertEquals(0, firstEmptyArray.length);
		TestContext.assertFalse(firstEmptyArray == set.toArray());
		TestContext.assertEquals(0, set.hashCode());
		TestContext.assertFalse(set.iterator().hasNext());
		TestContext.assertTrue(set.add((char) 1));
		TestContext.assertTrue(set.add((char) 2));
		TestContext.assertTrue(set.remove((char) 1));
		TestContext.assertTrue(set.remove((char) 2));
		TestContext.assertEquals(0, set.size());
		TestContext.assertFalse(set.contains((char) 7));
		TestContext.assertFalse(set.remove((char) 7));
		TestContext.assertEquals(0, set.toArray().length);
		TestContext.assertEquals(0, set.hashCode());
		TestContext.assertFalse(set.iterator().hasNext());
		final FastCharSet shared = (FastCharSet) set.shared();
		final FastCharSet unmodifiable = (FastCharSet) set.unmodifiable();
		final FastCharSet emptyView = (FastCharSet) emptySource.shared();
		final FastCharSet sourceView = (FastCharSet) source.unmodifiable();
		TestContext.assertTrue(shared.containsAll((char[]) null));
		TestContext.assertTrue(unmodifiable.containsAll((FastCharSet) null));
		TestContext.assertTrue(shared.containsAll(emptyValues));
		TestContext.assertTrue(unmodifiable.containsAll(emptyView));
		TestContext.assertFalse(shared.containsAll(presentValues));
		TestContext.assertFalse(unmodifiable.containsAll(sourceView));
		TestContext.assertFalse(shared.contains((char) 7));
		TestContext.assertFalse(shared.remove((char) 7));
		TestContext.assertFalse(unmodifiable.contains((char) 7));
		TestContext.assertEquals(0, shared.toArray().length);
		TestContext.assertEquals(0, unmodifiable.toArray().length);
		TestContext.assertEquals(0, shared.hashCode());
		TestContext.assertEquals(0, unmodifiable.hashCode());
		TestContext.assertFalse(shared.iterator().hasNext());
		TestContext.assertFalse(unmodifiable.iterator().hasNext());
		shared.clear();
		TestContext.assertTrue(shared.add((char) 7));
		TestContext.assertTrue(set.containsAll(presentValues));
		TestContext.assertTrue(shared.containsAll(sourceView));
		TestContext.assertTrue(unmodifiable.containsAll(sourceView));
	}
	private void checkDoubleSetEmptyFastPaths() {
		final double[] emptyValues = new double[0];
		final double[] presentValues = new double[] { 7.25 };
		final FastDoubleSet emptySource = new FastDoubleSet();
		final FastDoubleSet source = new FastDoubleSet(presentValues);
		final FastDoubleSet set = new FastDoubleSet(16);
		TestContext.assertTrue(set.containsAll((double[]) null));
		TestContext.assertTrue(set.containsAll(emptyValues));
		TestContext.assertTrue(set.containsAll((FastDoubleSet) null));
		TestContext.assertTrue(set.containsAll(emptySource));
		TestContext.assertFalse(set.containsAll(presentValues));
		TestContext.assertFalse(set.containsAll(source));
		TestContext.assertFalse(set.contains(7.25));
		TestContext.assertFalse(set.remove(7.25));
		set.clear();
		final double[] firstEmptyArray = set.toArray();
		TestContext.assertEquals(0, firstEmptyArray.length);
		TestContext.assertFalse(firstEmptyArray == set.toArray());
		TestContext.assertEquals(0, set.hashCode());
		TestContext.assertFalse(set.iterator().hasNext());
		TestContext.assertTrue(set.add(1.25));
		TestContext.assertTrue(set.add(2.25));
		TestContext.assertTrue(set.remove(1.25));
		TestContext.assertTrue(set.remove(2.25));
		TestContext.assertEquals(0, set.size());
		TestContext.assertFalse(set.contains(7.25));
		TestContext.assertFalse(set.remove(7.25));
		TestContext.assertEquals(0, set.toArray().length);
		TestContext.assertEquals(0, set.hashCode());
		TestContext.assertFalse(set.iterator().hasNext());
		final FastDoubleSet shared = (FastDoubleSet) set.shared();
		final FastDoubleSet unmodifiable = (FastDoubleSet) set.unmodifiable();
		final FastDoubleSet emptyView = (FastDoubleSet) emptySource.shared();
		final FastDoubleSet sourceView = (FastDoubleSet) source.unmodifiable();
		TestContext.assertTrue(shared.containsAll((double[]) null));
		TestContext.assertTrue(unmodifiable.containsAll((FastDoubleSet) null));
		TestContext.assertTrue(shared.containsAll(emptyValues));
		TestContext.assertTrue(unmodifiable.containsAll(emptyView));
		TestContext.assertFalse(shared.containsAll(presentValues));
		TestContext.assertFalse(unmodifiable.containsAll(sourceView));
		TestContext.assertFalse(shared.contains(7.25));
		TestContext.assertFalse(shared.remove(7.25));
		TestContext.assertFalse(unmodifiable.contains(7.25));
		TestContext.assertEquals(0, shared.toArray().length);
		TestContext.assertEquals(0, unmodifiable.toArray().length);
		TestContext.assertEquals(0, shared.hashCode());
		TestContext.assertEquals(0, unmodifiable.hashCode());
		TestContext.assertFalse(shared.iterator().hasNext());
		TestContext.assertFalse(unmodifiable.iterator().hasNext());
		shared.clear();
		TestContext.assertTrue(shared.add(7.25));
		TestContext.assertTrue(set.containsAll(presentValues));
		TestContext.assertTrue(shared.containsAll(sourceView));
		TestContext.assertTrue(unmodifiable.containsAll(sourceView));
	}
	private void checkFloatSetEmptyFastPaths() {
		final float[] emptyValues = new float[0];
		final float[] presentValues = new float[] { 7.25f };
		final FastFloatSet emptySource = new FastFloatSet();
		final FastFloatSet source = new FastFloatSet(presentValues);
		final FastFloatSet set = new FastFloatSet(16);
		TestContext.assertTrue(set.containsAll((float[]) null));
		TestContext.assertTrue(set.containsAll(emptyValues));
		TestContext.assertTrue(set.containsAll((FastFloatSet) null));
		TestContext.assertTrue(set.containsAll(emptySource));
		TestContext.assertFalse(set.containsAll(presentValues));
		TestContext.assertFalse(set.containsAll(source));
		TestContext.assertFalse(set.contains(7.25f));
		TestContext.assertFalse(set.remove(7.25f));
		set.clear();
		final float[] firstEmptyArray = set.toArray();
		TestContext.assertEquals(0, firstEmptyArray.length);
		TestContext.assertFalse(firstEmptyArray == set.toArray());
		TestContext.assertEquals(0, set.hashCode());
		TestContext.assertFalse(set.iterator().hasNext());
		TestContext.assertTrue(set.add(1.25f));
		TestContext.assertTrue(set.add(2.25f));
		TestContext.assertTrue(set.remove(1.25f));
		TestContext.assertTrue(set.remove(2.25f));
		TestContext.assertEquals(0, set.size());
		TestContext.assertFalse(set.contains(7.25f));
		TestContext.assertFalse(set.remove(7.25f));
		TestContext.assertEquals(0, set.toArray().length);
		TestContext.assertEquals(0, set.hashCode());
		TestContext.assertFalse(set.iterator().hasNext());
		final FastFloatSet shared = (FastFloatSet) set.shared();
		final FastFloatSet unmodifiable = (FastFloatSet) set.unmodifiable();
		final FastFloatSet emptyView = (FastFloatSet) emptySource.shared();
		final FastFloatSet sourceView = (FastFloatSet) source.unmodifiable();
		TestContext.assertTrue(shared.containsAll((float[]) null));
		TestContext.assertTrue(unmodifiable.containsAll((FastFloatSet) null));
		TestContext.assertTrue(shared.containsAll(emptyValues));
		TestContext.assertTrue(unmodifiable.containsAll(emptyView));
		TestContext.assertFalse(shared.containsAll(presentValues));
		TestContext.assertFalse(unmodifiable.containsAll(sourceView));
		TestContext.assertFalse(shared.contains(7.25f));
		TestContext.assertFalse(shared.remove(7.25f));
		TestContext.assertFalse(unmodifiable.contains(7.25f));
		TestContext.assertEquals(0, shared.toArray().length);
		TestContext.assertEquals(0, unmodifiable.toArray().length);
		TestContext.assertEquals(0, shared.hashCode());
		TestContext.assertEquals(0, unmodifiable.hashCode());
		TestContext.assertFalse(shared.iterator().hasNext());
		TestContext.assertFalse(unmodifiable.iterator().hasNext());
		shared.clear();
		TestContext.assertTrue(shared.add(7.25f));
		TestContext.assertTrue(set.containsAll(presentValues));
		TestContext.assertTrue(shared.containsAll(sourceView));
		TestContext.assertTrue(unmodifiable.containsAll(sourceView));
	}
	private void checkIntSetEmptyFastPaths() {
		final int[] emptyValues = new int[0];
		final int[] presentValues = new int[] { 7 };
		final FastIntSet emptySource = new FastIntSet();
		final FastIntSet source = new FastIntSet(presentValues);
		final FastIntSet set = new FastIntSet(16);
		TestContext.assertTrue(set.containsAll((int[]) null));
		TestContext.assertTrue(set.containsAll(emptyValues));
		TestContext.assertTrue(set.containsAll((FastIntSet) null));
		TestContext.assertTrue(set.containsAll(emptySource));
		TestContext.assertFalse(set.containsAll(presentValues));
		TestContext.assertFalse(set.containsAll(source));
		TestContext.assertFalse(set.contains(7));
		TestContext.assertFalse(set.remove(7));
		set.clear();
		final int[] firstEmptyArray = set.toArray();
		TestContext.assertEquals(0, firstEmptyArray.length);
		TestContext.assertFalse(firstEmptyArray == set.toArray());
		TestContext.assertEquals(0, set.hashCode());
		TestContext.assertFalse(set.iterator().hasNext());
		TestContext.assertTrue(set.add(1));
		TestContext.assertTrue(set.add(2));
		TestContext.assertTrue(set.remove(1));
		TestContext.assertTrue(set.remove(2));
		TestContext.assertEquals(0, set.size());
		TestContext.assertFalse(set.contains(7));
		TestContext.assertFalse(set.remove(7));
		TestContext.assertEquals(0, set.toArray().length);
		TestContext.assertEquals(0, set.hashCode());
		TestContext.assertFalse(set.iterator().hasNext());
		final FastIntSet shared = (FastIntSet) set.shared();
		final FastIntSet unmodifiable = (FastIntSet) set.unmodifiable();
		final FastIntSet emptyView = (FastIntSet) emptySource.shared();
		final FastIntSet sourceView = (FastIntSet) source.unmodifiable();
		TestContext.assertTrue(shared.containsAll((int[]) null));
		TestContext.assertTrue(unmodifiable.containsAll((FastIntSet) null));
		TestContext.assertTrue(shared.containsAll(emptyValues));
		TestContext.assertTrue(unmodifiable.containsAll(emptyView));
		TestContext.assertFalse(shared.containsAll(presentValues));
		TestContext.assertFalse(unmodifiable.containsAll(sourceView));
		TestContext.assertFalse(shared.contains(7));
		TestContext.assertFalse(shared.remove(7));
		TestContext.assertFalse(unmodifiable.contains(7));
		TestContext.assertEquals(0, shared.toArray().length);
		TestContext.assertEquals(0, unmodifiable.toArray().length);
		TestContext.assertEquals(0, shared.hashCode());
		TestContext.assertEquals(0, unmodifiable.hashCode());
		TestContext.assertFalse(shared.iterator().hasNext());
		TestContext.assertFalse(unmodifiable.iterator().hasNext());
		shared.clear();
		TestContext.assertTrue(shared.add(7));
		TestContext.assertTrue(set.containsAll(presentValues));
		TestContext.assertTrue(shared.containsAll(sourceView));
		TestContext.assertTrue(unmodifiable.containsAll(sourceView));
	}
	private void checkLongSetEmptyFastPaths() {
		final long[] emptyValues = new long[0];
		final long[] presentValues = new long[] { 7L };
		final FastLongSet emptySource = new FastLongSet();
		final FastLongSet source = new FastLongSet(presentValues);
		final FastLongSet set = new FastLongSet(16);
		TestContext.assertTrue(set.containsAll((long[]) null));
		TestContext.assertTrue(set.containsAll(emptyValues));
		TestContext.assertTrue(set.containsAll((FastLongSet) null));
		TestContext.assertTrue(set.containsAll(emptySource));
		TestContext.assertFalse(set.containsAll(presentValues));
		TestContext.assertFalse(set.containsAll(source));
		TestContext.assertFalse(set.contains(7L));
		TestContext.assertFalse(set.remove(7L));
		set.clear();
		final long[] firstEmptyArray = set.toArray();
		TestContext.assertEquals(0, firstEmptyArray.length);
		TestContext.assertFalse(firstEmptyArray == set.toArray());
		TestContext.assertEquals(0, set.hashCode());
		TestContext.assertFalse(set.iterator().hasNext());
		TestContext.assertTrue(set.add(1L));
		TestContext.assertTrue(set.add(2L));
		TestContext.assertTrue(set.remove(1L));
		TestContext.assertTrue(set.remove(2L));
		TestContext.assertEquals(0, set.size());
		TestContext.assertFalse(set.contains(7L));
		TestContext.assertFalse(set.remove(7L));
		TestContext.assertEquals(0, set.toArray().length);
		TestContext.assertEquals(0, set.hashCode());
		TestContext.assertFalse(set.iterator().hasNext());
		final FastLongSet shared = (FastLongSet) set.shared();
		final FastLongSet unmodifiable = (FastLongSet) set.unmodifiable();
		final FastLongSet emptyView = (FastLongSet) emptySource.shared();
		final FastLongSet sourceView = (FastLongSet) source.unmodifiable();
		TestContext.assertTrue(shared.containsAll((long[]) null));
		TestContext.assertTrue(unmodifiable.containsAll((FastLongSet) null));
		TestContext.assertTrue(shared.containsAll(emptyValues));
		TestContext.assertTrue(unmodifiable.containsAll(emptyView));
		TestContext.assertFalse(shared.containsAll(presentValues));
		TestContext.assertFalse(unmodifiable.containsAll(sourceView));
		TestContext.assertFalse(shared.contains(7L));
		TestContext.assertFalse(shared.remove(7L));
		TestContext.assertFalse(unmodifiable.contains(7L));
		TestContext.assertEquals(0, shared.toArray().length);
		TestContext.assertEquals(0, unmodifiable.toArray().length);
		TestContext.assertEquals(0, shared.hashCode());
		TestContext.assertEquals(0, unmodifiable.hashCode());
		TestContext.assertFalse(shared.iterator().hasNext());
		TestContext.assertFalse(unmodifiable.iterator().hasNext());
		shared.clear();
		TestContext.assertTrue(shared.add(7L));
		TestContext.assertTrue(set.containsAll(presentValues));
		TestContext.assertTrue(shared.containsAll(sourceView));
		TestContext.assertTrue(unmodifiable.containsAll(sourceView));
	}
	private void checkShortSetEmptyFastPaths() {
		final short[] emptyValues = new short[0];
		final short[] presentValues = new short[] { (short) 7 };
		final FastShortSet emptySource = new FastShortSet();
		final FastShortSet source = new FastShortSet(presentValues);
		final FastShortSet set = new FastShortSet(16);
		TestContext.assertTrue(set.containsAll((short[]) null));
		TestContext.assertTrue(set.containsAll(emptyValues));
		TestContext.assertTrue(set.containsAll((FastShortSet) null));
		TestContext.assertTrue(set.containsAll(emptySource));
		TestContext.assertFalse(set.containsAll(presentValues));
		TestContext.assertFalse(set.containsAll(source));
		TestContext.assertFalse(set.contains((short) 7));
		TestContext.assertFalse(set.remove((short) 7));
		set.clear();
		final short[] firstEmptyArray = set.toArray();
		TestContext.assertEquals(0, firstEmptyArray.length);
		TestContext.assertFalse(firstEmptyArray == set.toArray());
		TestContext.assertEquals(0, set.hashCode());
		TestContext.assertFalse(set.iterator().hasNext());
		TestContext.assertTrue(set.add((short) 1));
		TestContext.assertTrue(set.add((short) 2));
		TestContext.assertTrue(set.remove((short) 1));
		TestContext.assertTrue(set.remove((short) 2));
		TestContext.assertEquals(0, set.size());
		TestContext.assertFalse(set.contains((short) 7));
		TestContext.assertFalse(set.remove((short) 7));
		TestContext.assertEquals(0, set.toArray().length);
		TestContext.assertEquals(0, set.hashCode());
		TestContext.assertFalse(set.iterator().hasNext());
		final FastShortSet shared = (FastShortSet) set.shared();
		final FastShortSet unmodifiable = (FastShortSet) set.unmodifiable();
		final FastShortSet emptyView = (FastShortSet) emptySource.shared();
		final FastShortSet sourceView = (FastShortSet) source.unmodifiable();
		TestContext.assertTrue(shared.containsAll((short[]) null));
		TestContext.assertTrue(unmodifiable.containsAll((FastShortSet) null));
		TestContext.assertTrue(shared.containsAll(emptyValues));
		TestContext.assertTrue(unmodifiable.containsAll(emptyView));
		TestContext.assertFalse(shared.containsAll(presentValues));
		TestContext.assertFalse(unmodifiable.containsAll(sourceView));
		TestContext.assertFalse(shared.contains((short) 7));
		TestContext.assertFalse(shared.remove((short) 7));
		TestContext.assertFalse(unmodifiable.contains((short) 7));
		TestContext.assertEquals(0, shared.toArray().length);
		TestContext.assertEquals(0, unmodifiable.toArray().length);
		TestContext.assertEquals(0, shared.hashCode());
		TestContext.assertEquals(0, unmodifiable.hashCode());
		TestContext.assertFalse(shared.iterator().hasNext());
		TestContext.assertFalse(unmodifiable.iterator().hasNext());
		shared.clear();
		TestContext.assertTrue(shared.add((short) 7));
		TestContext.assertTrue(set.containsAll(presentValues));
		TestContext.assertTrue(shared.containsAll(sourceView));
		TestContext.assertTrue(unmodifiable.containsAll(sourceView));
	}

	private void checkByteSetChurn() {
		final FastByteSet set = new FastByteSet(16);
		for(int round = 0; round < 256; ++round) {
			for(int i = 0; i < 8; ++i) {
				final byte value = (byte) (round * 13 + i);
				TestContext.assertTrue(set.add(value));
			}
			for(int i = 0; i < 8; ++i) {
				final byte value = (byte) (round * 13 + i);
				TestContext.assertTrue(set.remove(value));
			}
			TestContext.assertFalse(set.contains((byte) (round * 13 + 31)));
		}
		TestContext.assertEquals(0, set.size());
		TestContext.assertTrue(set.add((byte) 7));
		TestContext.assertTrue(set.add((byte) 9));
		final FastByteIterator iterator = (FastByteIterator) set.iterator();
		TestContext.assertTrue(iterator.hasNext());
		final byte returned = iterator.next();
		set.ensureCapacity(128);
		final int sizeBeforeRemove = set.size();
		iterator.remove();
		TestContext.assertFalse(set.contains(returned));
		TestContext.assertEquals(sizeBeforeRemove - 1, set.size());
	}
	private void checkCharSetChurn() {
		final FastCharSet set = new FastCharSet(16);
		for(int round = 0; round < 256; ++round) {
			for(int i = 0; i < 8; ++i) {
				final char value = (char) (round * 13 + i);
				TestContext.assertTrue(set.add(value));
			}
			for(int i = 0; i < 8; ++i) {
				final char value = (char) (round * 13 + i);
				TestContext.assertTrue(set.remove(value));
			}
			TestContext.assertFalse(set.contains((char) (round * 13 + 31)));
		}
		TestContext.assertEquals(0, set.size());
		TestContext.assertTrue(set.add((char) 7));
		TestContext.assertTrue(set.add((char) 9));
		final FastCharIterator iterator = (FastCharIterator) set.iterator();
		TestContext.assertTrue(iterator.hasNext());
		final char returned = iterator.next();
		set.ensureCapacity(128);
		final int sizeBeforeRemove = set.size();
		iterator.remove();
		TestContext.assertFalse(set.contains(returned));
		TestContext.assertEquals(sizeBeforeRemove - 1, set.size());
	}
	private void checkDoubleSetChurn() {
		final FastDoubleSet set = new FastDoubleSet(16);
		for(int round = 0; round < 256; ++round) {
			for(int i = 0; i < 8; ++i) {
				final double value = round * 13.0 + i + 0.25;
				TestContext.assertTrue(set.add(value));
			}
			for(int i = 0; i < 8; ++i) {
				final double value = round * 13.0 + i + 0.25;
				TestContext.assertTrue(set.remove(value));
			}
			TestContext.assertFalse(set.contains(round * 13.0 + 31.25));
		}
		TestContext.assertEquals(0, set.size());
		TestContext.assertTrue(set.add(7.25));
		TestContext.assertTrue(set.add(9.25));
		final FastDoubleIterator iterator = (FastDoubleIterator) set.iterator();
		TestContext.assertTrue(iterator.hasNext());
		final double returned = iterator.next();
		set.ensureCapacity(128);
		final int sizeBeforeRemove = set.size();
		iterator.remove();
		TestContext.assertFalse(set.contains(returned));
		TestContext.assertEquals(sizeBeforeRemove - 1, set.size());
	}
	private void checkFloatSetChurn() {
		final FastFloatSet set = new FastFloatSet(16);
		for(int round = 0; round < 256; ++round) {
			for(int i = 0; i < 8; ++i) {
				final float value = round * 13.0f + i + 0.25f;
				TestContext.assertTrue(set.add(value));
			}
			for(int i = 0; i < 8; ++i) {
				final float value = round * 13.0f + i + 0.25f;
				TestContext.assertTrue(set.remove(value));
			}
			TestContext.assertFalse(set.contains(round * 13.0f + 31.25f));
		}
		TestContext.assertEquals(0, set.size());
		TestContext.assertTrue(set.add(7.25f));
		TestContext.assertTrue(set.add(9.25f));
		final FastFloatIterator iterator = (FastFloatIterator) set.iterator();
		TestContext.assertTrue(iterator.hasNext());
		final float returned = iterator.next();
		set.ensureCapacity(128);
		final int sizeBeforeRemove = set.size();
		iterator.remove();
		TestContext.assertFalse(set.contains(returned));
		TestContext.assertEquals(sizeBeforeRemove - 1, set.size());
	}
	private void checkIntSetChurn() {
		final FastIntSet set = new FastIntSet(16);
		for(int round = 0; round < 256; ++round) {
			for(int i = 0; i < 8; ++i) {
				final int value = round * 13 + i;
				TestContext.assertTrue(set.add(value));
			}
			for(int i = 0; i < 8; ++i) {
				final int value = round * 13 + i;
				TestContext.assertTrue(set.remove(value));
			}
			TestContext.assertFalse(set.contains(round * 13 + 31));
		}
		TestContext.assertEquals(0, set.size());
		TestContext.assertTrue(set.add(7));
		TestContext.assertTrue(set.add(9));
		final FastIntIterator iterator = (FastIntIterator) set.iterator();
		TestContext.assertTrue(iterator.hasNext());
		final int returned = iterator.next();
		set.ensureCapacity(128);
		final int sizeBeforeRemove = set.size();
		iterator.remove();
		TestContext.assertFalse(set.contains(returned));
		TestContext.assertEquals(sizeBeforeRemove - 1, set.size());
	}
	private void checkLongSetChurn() {
		final FastLongSet set = new FastLongSet(16);
		for(int round = 0; round < 256; ++round) {
			for(int i = 0; i < 8; ++i) {
				final long value = round * 13L + i;
				TestContext.assertTrue(set.add(value));
			}
			for(int i = 0; i < 8; ++i) {
				final long value = round * 13L + i;
				TestContext.assertTrue(set.remove(value));
			}
			TestContext.assertFalse(set.contains(round * 13L + 31L));
		}
		TestContext.assertEquals(0, set.size());
		TestContext.assertTrue(set.add(7L));
		TestContext.assertTrue(set.add(9L));
		final FastLongIterator iterator = (FastLongIterator) set.iterator();
		TestContext.assertTrue(iterator.hasNext());
		final long returned = iterator.next();
		set.ensureCapacity(128);
		final int sizeBeforeRemove = set.size();
		iterator.remove();
		TestContext.assertFalse(set.contains(returned));
		TestContext.assertEquals(sizeBeforeRemove - 1, set.size());
	}
	private void checkShortSetChurn() {
		final FastShortSet set = new FastShortSet(16);
		for(int round = 0; round < 256; ++round) {
			for(int i = 0; i < 8; ++i) {
				final short value = (short) (round * 13 + i);
				TestContext.assertTrue(set.add(value));
			}
			for(int i = 0; i < 8; ++i) {
				final short value = (short) (round * 13 + i);
				TestContext.assertTrue(set.remove(value));
			}
			TestContext.assertFalse(set.contains((short) (round * 13 + 31)));
		}
		TestContext.assertEquals(0, set.size());
		TestContext.assertTrue(set.add((short) 7));
		TestContext.assertTrue(set.add((short) 9));
		final FastShortIterator iterator = (FastShortIterator) set.iterator();
		TestContext.assertTrue(iterator.hasNext());
		final short returned = iterator.next();
		set.ensureCapacity(128);
		final int sizeBeforeRemove = set.size();
		iterator.remove();
		TestContext.assertFalse(set.contains(returned));
		TestContext.assertEquals(sizeBeforeRemove - 1, set.size());
	}
	private void checkFloatingPointSetSemantics() {
		final FastFloatSet floats = new FastFloatSet();
		TestContext.assertTrue(floats.add(Float.NaN));
		TestContext.assertFalse(floats.add(Float.intBitsToFloat(0x7f800001)));
		TestContext.assertTrue(floats.add(0.0f));
		TestContext.assertTrue(floats.add(-0.0f));
		TestContext.assertEquals(3, floats.size());
		final FastDoubleSet doubles = new FastDoubleSet();
		TestContext.assertTrue(doubles.add(Double.NaN));
		TestContext.assertFalse(doubles.add(Double.longBitsToDouble(0x7ff0000000000001L)));
		TestContext.assertTrue(doubles.add(0.0));
		TestContext.assertTrue(doubles.add(-0.0));
		TestContext.assertEquals(3, doubles.size());
	}
	private void checkConcurrentIntTableWrites() throws InterruptedException {
		final FastIntTable shared = (FastIntTable) new FastIntTable().shared();
		final Thread first = new Thread(new Runnable() {
			public void run() {
				for(int i = 0; i < 1000; ++i) {
					shared.add(i);
				}
			}
		});
		final Thread second = new Thread(new Runnable() {
			public void run() {
				for(int i = 1000; i < 2000; ++i) {
					shared.add(i);
				}
			}
		});
		first.start();
		second.start();
		first.join();
		second.join();
		TestContext.assertEquals(2000, shared.size());
	}
	private final class MapPutGetRemove extends TestCase {
		public String getName() {
			return "Primitive maps: put, get, remove, bulk and edge semantics";
		}
		public void execute() {}
		public void validate() {
			checkIntBooleanMapPutGetRemove();
			checkIntByteMapPutGetRemove();
			checkIntCharMapPutGetRemove();
			checkIntDoubleMapPutGetRemove();
			checkIntFloatMapPutGetRemove();
			checkIntIntMapPutGetRemove();
			checkIntLongMapPutGetRemove();
			checkIntShortMapPutGetRemove();
			checkIntObjectMapPutGetRemove();
			checkLongBooleanMapPutGetRemove();
			checkLongByteMapPutGetRemove();
			checkLongCharMapPutGetRemove();
			checkLongDoubleMapPutGetRemove();
			checkLongFloatMapPutGetRemove();
			checkLongIntMapPutGetRemove();
			checkLongLongMapPutGetRemove();
			checkLongShortMapPutGetRemove();
			checkLongObjectMapPutGetRemove();
			checkMapEdgeSemantics();
		}
	}
	private final class MapTombstoneChurn extends TestCase {
		public String getName() {
			return "Primitive maps: tombstone churn, capacity and iterator remove";
		}
		public void execute() {}
		public void validate() {
			checkIntBooleanMapChurn();
			checkIntByteMapChurn();
			checkIntCharMapChurn();
			checkIntDoubleMapChurn();
			checkIntFloatMapChurn();
			checkIntIntMapChurn();
			checkIntLongMapChurn();
			checkIntShortMapChurn();
			checkIntObjectMapChurn();
			checkLongBooleanMapChurn();
			checkLongByteMapChurn();
			checkLongCharMapChurn();
			checkLongDoubleMapChurn();
			checkLongFloatMapChurn();
			checkLongIntMapChurn();
			checkLongLongMapChurn();
			checkLongShortMapChurn();
			checkLongObjectMapChurn();
		}
	}
	private final class MapEmptyFastPaths extends TestCase {
		public String getName() {
			return "Primitive maps: empty fast paths and tombstone clear";
		}
		public void execute() {}
		public void validate() {
			checkIntBooleanMapEmptyFastPaths();
			checkIntByteMapEmptyFastPaths();
			checkIntCharMapEmptyFastPaths();
			checkIntDoubleMapEmptyFastPaths();
			checkIntFloatMapEmptyFastPaths();
			checkIntIntMapEmptyFastPaths();
			checkIntLongMapEmptyFastPaths();
			checkIntShortMapEmptyFastPaths();
			checkIntObjectMapEmptyFastPaths();
			checkLongBooleanMapEmptyFastPaths();
			checkLongByteMapEmptyFastPaths();
			checkLongCharMapEmptyFastPaths();
			checkLongDoubleMapEmptyFastPaths();
			checkLongFloatMapEmptyFastPaths();
			checkLongIntMapEmptyFastPaths();
			checkLongLongMapEmptyFastPaths();
			checkLongShortMapEmptyFastPaths();
			checkLongObjectMapEmptyFastPaths();
		}
	}
	private final class MapViewsAndIterators extends TestCase {
		public String getName() {
			return "Primitive maps: views, iterators and concurrent writes";
		}
		public void execute() {}
		public void validate() throws Exception {
			checkIntBooleanMapViews();
			checkIntByteMapViews();
			checkIntCharMapViews();
			checkIntDoubleMapViews();
			checkIntFloatMapViews();
			checkIntIntMapViews();
			checkIntLongMapViews();
			checkIntShortMapViews();
			checkIntObjectMapViews();
			checkLongBooleanMapViews();
			checkLongByteMapViews();
			checkLongCharMapViews();
			checkLongDoubleMapViews();
			checkLongFloatMapViews();
			checkLongIntMapViews();
			checkLongLongMapViews();
			checkLongShortMapViews();
			checkLongObjectMapViews();
			checkConcurrentMapWrites();
		}
	}
	private final class MapKeySets extends TestCase {
		public String getName() {
			return "Primitive maps: live zero-GC keySet() views";
		}
		public void execute() {}
		public void validate() {
			checkIntBooleanMapKeySet();
			checkIntByteMapKeySet();
			checkIntCharMapKeySet();
			checkIntDoubleMapKeySet();
			checkIntFloatMapKeySet();
			checkIntIntMapKeySet();
			checkIntLongMapKeySet();
			checkIntShortMapKeySet();
			checkIntObjectMapKeySet();
			checkLongBooleanMapKeySet();
			checkLongByteMapKeySet();
			checkLongCharMapKeySet();
			checkLongDoubleMapKeySet();
			checkLongFloatMapKeySet();
			checkLongIntMapKeySet();
			checkLongLongMapKeySet();
			checkLongShortMapKeySet();
			checkLongObjectMapKeySet();
		}
	}
	private final class MapEntrySets extends TestCase {
		public String getName() {
			return "Primitive maps: live entrySet(), entryIterator(), flyweight Entry, and containsEntry()";
		}
		public void execute() {}
		public void validate() {
			checkIntBooleanMapEntrySet();
			checkIntByteMapEntrySet();
			checkIntCharMapEntrySet();
			checkIntDoubleMapEntrySet();
			checkIntFloatMapEntrySet();
			checkIntIntMapEntrySet();
			checkIntLongMapEntrySet();
			checkIntShortMapEntrySet();
			checkIntObjectMapEntrySet();
			checkLongBooleanMapEntrySet();
			checkLongByteMapEntrySet();
			checkLongCharMapEntrySet();
			checkLongDoubleMapEntrySet();
			checkLongFloatMapEntrySet();
			checkLongIntMapEntrySet();
			checkLongLongMapEntrySet();
			checkLongShortMapEntrySet();
			checkLongObjectMapEntrySet();
		}
	}
	private void checkIntBooleanMapPutGetRemove() {
		final int k1 = Integer.MIN_VALUE;
		final int k2 = 0;
		final int k3 = 1;
		final int k4 = Integer.MAX_VALUE;
		final int kAbsent = 424242;
		final boolean v1 = true;
		final boolean v2 = false;
		final boolean v3 = true;
		final boolean v4 = false;
		final boolean fallback = true;
		final boolean wrongVal = true;
		final FastIntBooleanMap map = new FastIntBooleanMap();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue((map.get(k1) == false));
		TestContext.assertTrue((map.get(k1, fallback) == fallback));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((map.put(k1, v1) == false));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		TestContext.assertTrue(map.containsValue(v1));
		TestContext.assertTrue((map.get(k1) == true));
		TestContext.assertTrue((map.put(k1, v2) == true));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue((map.get(k1) == false));
		TestContext.assertFalse(map.putIfAbsent(k1, v1));
		TestContext.assertTrue((map.get(k1) == false));
		TestContext.assertTrue(map.putIfAbsent(k3, v3));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue((map.get(k3, fallback) == true));
		final int[] bulkKeys = new int[] { k2, k4 };
		final boolean[] bulkVals = new boolean[] { v2, v4 };
		TestContext.assertTrue(map.putAll(bulkKeys, bulkVals));
		TestContext.assertEquals(4, map.size());
		TestContext.assertFalse(map.putAll(bulkKeys, bulkVals));
		TestContext.assertFalse(map.putAll((int[]) null, (boolean[]) null));
		boolean threw = false;
		try {
			map.putAll(new int[] { k1 }, bulkVals);
		}
		catch(final IllegalArgumentException ex) {
			threw = true;
		}
		TestContext.assertTrue(threw);
		final FastIntBooleanMap copy = new FastIntBooleanMap(map);
		TestContext.assertTrue(map.equals(copy));
		TestContext.assertTrue(copy.equals(map));
		TestContext.assertEquals(map.hashCode(), copy.hashCode());
		TestContext.assertFalse(map.putAll(copy));
		TestContext.assertFalse(map.putAll(map));
		final FastIntBooleanMap fromArrays = new FastIntBooleanMap(bulkKeys, bulkVals);
		TestContext.assertEquals(2, fromArrays.size());
		TestContext.assertTrue(fromArrays.containsKey(k2));
		TestContext.assertTrue(fromArrays.containsKey(k4));
		TestContext.assertEquals(4, map.keys().length);
		TestContext.assertEquals(4, map.values().length);
		final FastIntSet ks = map.keySet();
		TestContext.assertEquals(4, ks.size());
		TestContext.assertTrue(ks.contains(k1));
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(map.toString().indexOf('=') >= 0);
		try {
			final FastIntBooleanMap cloned = (FastIntBooleanMap) map.clone();
			TestContext.assertTrue(map.equals(cloned));
			cloned.put(kAbsent, v1);
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException ex) {
			TestContext.assertTrue(false);
		}
		TestContext.assertFalse(map.removeEntry(k1, wrongVal));
		TestContext.assertTrue(map.removeEntry(k1, v2));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((map.remove(kAbsent, fallback) == fallback));
		TestContext.assertTrue((map.remove(k3) == true));
		TestContext.assertTrue(map.removeKey(k2));
		TestContext.assertFalse(map.removeKey(kAbsent));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k4));
		TestContext.assertTrue((map.put(k1, v1) == false));
		TestContext.assertTrue(map.removeAllKeys(new int[] { k1 }));
		final FastIntSet remSet = new FastIntSet(new int[] { k4 });
		TestContext.assertTrue(map.putIfAbsent(k2, v2));
		TestContext.assertTrue(map.retainAllKeys(remSet));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeAllKeys(remSet));
		TestContext.assertEquals(0, map.size());
	}
	private void checkIntBooleanMapChurn() {
		final FastIntBooleanMap map = new FastIntBooleanMap(16);
		for(int round = 0; round < 256; ++round) {
			for(int i = 0; i < 8; ++i) {
				final int key = (round * 13 + i);
				final boolean val = ((i & 1) != 0);
				TestContext.assertTrue(map.putIfAbsent(key, val));
			}
			for(int i = 0; i < 8; ++i) {
				final int key = (round * 13 + i);
				TestContext.assertTrue(map.removeKey(key));
			}
			TestContext.assertFalse(map.containsKey((round * 13 + 31)));
		}
		TestContext.assertEquals(0, map.size());
		final int keep = 987654321;
		for(int i = 0; i < 50; ++i) {
			map.put(keep, true);
		}
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeKey(keep));
		TestContext.assertTrue(map.putIfAbsent(7, true));
		TestContext.assertTrue(map.putIfAbsent(9, false));
		final FastIntIterator it = (FastIntIterator) map.keyIterator();
		TestContext.assertTrue(it.hasNext());
		final int returned = it.next();
		map.ensureCapacity(128);
		final int sizeBeforeRemove = map.size();
		it.remove();
		TestContext.assertFalse(map.containsKey(returned));
		TestContext.assertEquals(sizeBeforeRemove - 1, map.size());
		map.trimToSize();
		TestContext.assertEquals(1, map.size());
	}
	private void checkIntBooleanMapEmptyFastPaths() {
		final boolean fallback = true;
		final int[] emptyKeys = new int[0];
		final boolean[] emptyVals = new boolean[0];
		final FastIntSet emptySet = new FastIntSet();
		final FastIntBooleanMap emptySource = new FastIntBooleanMap();
		final FastIntBooleanMap map = new FastIntBooleanMap(16);
		TestContext.assertTrue((map.get(7) == false));
		TestContext.assertTrue((map.get(7, fallback) == fallback));
		TestContext.assertFalse(map.containsKey(7));
		TestContext.assertFalse(map.containsValue(true));
		TestContext.assertTrue((map.remove(7) == false));
		TestContext.assertTrue((map.remove(7, fallback) == fallback));
		TestContext.assertFalse(map.removeKey(7));
		TestContext.assertFalse(map.removeEntry(7, true));
		TestContext.assertFalse(map.removeAllKeys((int[]) null));
		TestContext.assertFalse(map.removeAllKeys(emptyKeys));
		TestContext.assertFalse(map.removeAllKeys((FastIntSet) null));
		TestContext.assertFalse(map.removeAllKeys(emptySet));
		TestContext.assertFalse(map.retainAllKeys((FastIntSet) null));
		TestContext.assertFalse(map.retainAllKeys(emptySet));
		TestContext.assertFalse(map.putAll((FastIntBooleanMap) null));
		TestContext.assertFalse(map.putAll(emptySource));
		TestContext.assertFalse(map.putAll(emptyKeys, emptyVals));
		map.clear();
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertTrue(map.keySet().isEmpty());
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		TestContext.assertTrue(map.putIfAbsent(1, true));
		TestContext.assertTrue(map.putIfAbsent(Integer.MAX_VALUE, false));
		TestContext.assertTrue(map.removeKey(1));
		TestContext.assertTrue(map.removeKey(Integer.MAX_VALUE));
		TestContext.assertEquals(0, map.size());
		TestContext.assertFalse(map.containsKey(1));
		TestContext.assertFalse(map.containsValue(true));
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		final FastIntBooleanMap shared = (FastIntBooleanMap) map.shared();
		final FastIntBooleanMap unmodifiable = (FastIntBooleanMap) map.unmodifiable();
		TestContext.assertTrue((shared.get(7, fallback) == fallback));
		TestContext.assertTrue((unmodifiable.get(7, fallback) == fallback));
		TestContext.assertFalse(shared.containsKey(7));
		TestContext.assertFalse(unmodifiable.containsKey(7));
		TestContext.assertEquals(0, shared.keys().length);
		TestContext.assertEquals(0, unmodifiable.keys().length);
		TestContext.assertEquals("{}", shared.toString());
		TestContext.assertEquals("{}", unmodifiable.toString());
		TestContext.assertFalse(shared.keyIterator().hasNext());
		TestContext.assertFalse(unmodifiable.valueIterator().hasNext());
		shared.clear();
		TestContext.assertTrue(shared.putIfAbsent(7, true));
		TestContext.assertTrue(unmodifiable.containsKey(7));
	}
	private void checkIntBooleanMapViews() {
		final FastIntBooleanMap source = new FastIntBooleanMap();
		source.put(Integer.MIN_VALUE, true);
		source.put(1, false);
		final FastIntBooleanMap shared = (FastIntBooleanMap) source.shared();
		final FastIntBooleanMap unmodifiable = (FastIntBooleanMap) source.unmodifiable();
		final FastIntBooleanMap sharedUnmod = (FastIntBooleanMap) shared.unmodifiable();
		TestContext.assertTrue(source.equals(shared));
		TestContext.assertTrue(shared.equals(source));
		TestContext.assertTrue(source.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(source));
		TestContext.assertTrue(shared.equals(sharedUnmod));
		TestContext.assertTrue(sharedUnmod.equals(shared));
		TestContext.assertEquals(source.hashCode(), shared.hashCode());
		TestContext.assertEquals(source.hashCode(), unmodifiable.hashCode());
		TestContext.assertEquals(source.hashCode(), sharedUnmod.hashCode());
		final FastIntIterator kit = (FastIntIterator) shared.keyIterator();
		boolean badRemove = false;
		try { kit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		int kCount = 0;
		while(kit.hasNext()) { kit.next(); ++kCount; }
		TestContext.assertEquals(2, kCount);
		boolean noMore = false;
		try { kit.next(); } catch(final NoSuchElementException ex) { noMore = true; }
		TestContext.assertTrue(noMore);
		final FastBooleanIterator vit = (FastBooleanIterator) shared.valueIterator();
		TestContext.assertTrue(vit.hasNext());
		vit.next();
		shared.ensureCapacity(64);
		vit.remove();
		TestContext.assertEquals(1, unmodifiable.size());
		TestContext.assertEquals(1, sharedUnmod.size());
		badRemove = false;
		try { vit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		final FastIntIterator ukit = (FastIntIterator) unmodifiable.keyIterator();
		ukit.next();
		int rejected = 0;
		try { ukit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		final FastBooleanIterator uvit = (FastBooleanIterator) sharedUnmod.valueIterator();
		uvit.next();
		try { uvit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.put(7, true); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putIfAbsent(7, true); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(new int[] { 7 }, new boolean[] { true }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(source); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Integer.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Integer.MIN_VALUE, true); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeKey(Integer.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeEntry(Integer.MIN_VALUE, true); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new int[] { Integer.MIN_VALUE }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new FastIntSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.retainAllKeys(new FastIntSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.clear(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.reset(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.trimToSize(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.shared(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		TestContext.assertEquals(18, rejected);
	}
	private void checkIntByteMapPutGetRemove() {
		final int k1 = Integer.MIN_VALUE;
		final int k2 = 0;
		final int k3 = 1;
		final int k4 = Integer.MAX_VALUE;
		final int kAbsent = 424242;
		final byte v1 = (byte) 11;
		final byte v2 = (byte) -22;
		final byte v3 = (byte) 0;
		final byte v4 = (byte) 127;
		final byte fallback = (byte) 99;
		final byte wrongVal = (byte) 55;
		final FastIntByteMap map = new FastIntByteMap();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue((map.get(k1) == (byte) 0));
		TestContext.assertTrue((map.get(k1, fallback) == fallback));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((map.put(k1, v1) == (byte) 0));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		TestContext.assertTrue(map.containsValue(v1));
		TestContext.assertTrue((map.get(k1) == (byte) 11));
		TestContext.assertTrue((map.put(k1, v2) == (byte) 11));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue((map.get(k1) == (byte) -22));
		TestContext.assertFalse(map.putIfAbsent(k1, v1));
		TestContext.assertTrue((map.get(k1) == (byte) -22));
		TestContext.assertTrue(map.putIfAbsent(k3, v3));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue((map.get(k3, fallback) == (byte) 0));
		TestContext.assertFalse(map.containsValue((byte) 55));
		final int[] bulkKeys = new int[] { k2, k4 };
		final byte[] bulkVals = new byte[] { v2, v4 };
		TestContext.assertTrue(map.putAll(bulkKeys, bulkVals));
		TestContext.assertEquals(4, map.size());
		TestContext.assertFalse(map.putAll(bulkKeys, bulkVals));
		TestContext.assertFalse(map.putAll((int[]) null, (byte[]) null));
		boolean threw = false;
		try {
			map.putAll(new int[] { k1 }, bulkVals);
		}
		catch(final IllegalArgumentException ex) {
			threw = true;
		}
		TestContext.assertTrue(threw);
		final FastIntByteMap copy = new FastIntByteMap(map);
		TestContext.assertTrue(map.equals(copy));
		TestContext.assertTrue(copy.equals(map));
		TestContext.assertEquals(map.hashCode(), copy.hashCode());
		TestContext.assertFalse(map.putAll(copy));
		TestContext.assertFalse(map.putAll(map));
		final FastIntByteMap fromArrays = new FastIntByteMap(bulkKeys, bulkVals);
		TestContext.assertEquals(2, fromArrays.size());
		TestContext.assertTrue(fromArrays.containsKey(k2));
		TestContext.assertTrue(fromArrays.containsKey(k4));
		TestContext.assertEquals(4, map.keys().length);
		TestContext.assertEquals(4, map.values().length);
		final FastIntSet ks = map.keySet();
		TestContext.assertEquals(4, ks.size());
		TestContext.assertTrue(ks.contains(k1));
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(map.toString().indexOf('=') >= 0);
		try {
			final FastIntByteMap cloned = (FastIntByteMap) map.clone();
			TestContext.assertTrue(map.equals(cloned));
			cloned.put(kAbsent, v1);
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException ex) {
			TestContext.assertTrue(false);
		}
		TestContext.assertFalse(map.removeEntry(k1, wrongVal));
		TestContext.assertTrue(map.removeEntry(k1, v2));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((map.remove(kAbsent, fallback) == fallback));
		TestContext.assertTrue((map.remove(k3) == (byte) 0));
		TestContext.assertTrue(map.removeKey(k2));
		TestContext.assertFalse(map.removeKey(kAbsent));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k4));
		TestContext.assertTrue((map.put(k1, v1) == (byte) 0));
		TestContext.assertTrue(map.removeAllKeys(new int[] { k1 }));
		final FastIntSet remSet = new FastIntSet(new int[] { k4 });
		TestContext.assertTrue(map.putIfAbsent(k2, v2));
		TestContext.assertTrue(map.retainAllKeys(remSet));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeAllKeys(remSet));
		TestContext.assertEquals(0, map.size());
	}
	private void checkIntByteMapChurn() {
		final FastIntByteMap map = new FastIntByteMap(16);
		for(int round = 0; round < 256; ++round) {
			for(int i = 0; i < 8; ++i) {
				final int key = (round * 13 + i);
				final byte val = ((byte) (round * 7 + i));
				TestContext.assertTrue(map.putIfAbsent(key, val));
			}
			for(int i = 0; i < 8; ++i) {
				final int key = (round * 13 + i);
				TestContext.assertTrue(map.removeKey(key));
			}
			TestContext.assertFalse(map.containsKey((round * 13 + 31)));
		}
		TestContext.assertEquals(0, map.size());
		final int keep = 987654321;
		for(int i = 0; i < 50; ++i) {
			map.put(keep, (byte) 11);
		}
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeKey(keep));
		TestContext.assertTrue(map.putIfAbsent(7, (byte) 11));
		TestContext.assertTrue(map.putIfAbsent(9, (byte) -22));
		final FastIntIterator it = (FastIntIterator) map.keyIterator();
		TestContext.assertTrue(it.hasNext());
		final int returned = it.next();
		map.ensureCapacity(128);
		final int sizeBeforeRemove = map.size();
		it.remove();
		TestContext.assertFalse(map.containsKey(returned));
		TestContext.assertEquals(sizeBeforeRemove - 1, map.size());
		map.trimToSize();
		TestContext.assertEquals(1, map.size());
	}
	private void checkIntByteMapEmptyFastPaths() {
		final byte fallback = (byte) 99;
		final int[] emptyKeys = new int[0];
		final byte[] emptyVals = new byte[0];
		final FastIntSet emptySet = new FastIntSet();
		final FastIntByteMap emptySource = new FastIntByteMap();
		final FastIntByteMap map = new FastIntByteMap(16);
		TestContext.assertTrue((map.get(7) == (byte) 0));
		TestContext.assertTrue((map.get(7, fallback) == fallback));
		TestContext.assertFalse(map.containsKey(7));
		TestContext.assertFalse(map.containsValue((byte) 11));
		TestContext.assertTrue((map.remove(7) == (byte) 0));
		TestContext.assertTrue((map.remove(7, fallback) == fallback));
		TestContext.assertFalse(map.removeKey(7));
		TestContext.assertFalse(map.removeEntry(7, (byte) 11));
		TestContext.assertFalse(map.removeAllKeys((int[]) null));
		TestContext.assertFalse(map.removeAllKeys(emptyKeys));
		TestContext.assertFalse(map.removeAllKeys((FastIntSet) null));
		TestContext.assertFalse(map.removeAllKeys(emptySet));
		TestContext.assertFalse(map.retainAllKeys((FastIntSet) null));
		TestContext.assertFalse(map.retainAllKeys(emptySet));
		TestContext.assertFalse(map.putAll((FastIntByteMap) null));
		TestContext.assertFalse(map.putAll(emptySource));
		TestContext.assertFalse(map.putAll(emptyKeys, emptyVals));
		map.clear();
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertTrue(map.keySet().isEmpty());
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		TestContext.assertTrue(map.putIfAbsent(1, (byte) 11));
		TestContext.assertTrue(map.putIfAbsent(Integer.MAX_VALUE, (byte) -22));
		TestContext.assertTrue(map.removeKey(1));
		TestContext.assertTrue(map.removeKey(Integer.MAX_VALUE));
		TestContext.assertEquals(0, map.size());
		TestContext.assertFalse(map.containsKey(1));
		TestContext.assertFalse(map.containsValue((byte) 11));
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		final FastIntByteMap shared = (FastIntByteMap) map.shared();
		final FastIntByteMap unmodifiable = (FastIntByteMap) map.unmodifiable();
		TestContext.assertTrue((shared.get(7, fallback) == fallback));
		TestContext.assertTrue((unmodifiable.get(7, fallback) == fallback));
		TestContext.assertFalse(shared.containsKey(7));
		TestContext.assertFalse(unmodifiable.containsKey(7));
		TestContext.assertEquals(0, shared.keys().length);
		TestContext.assertEquals(0, unmodifiable.keys().length);
		TestContext.assertEquals("{}", shared.toString());
		TestContext.assertEquals("{}", unmodifiable.toString());
		TestContext.assertFalse(shared.keyIterator().hasNext());
		TestContext.assertFalse(unmodifiable.valueIterator().hasNext());
		shared.clear();
		TestContext.assertTrue(shared.putIfAbsent(7, (byte) 11));
		TestContext.assertTrue(unmodifiable.containsKey(7));
	}
	private void checkIntByteMapViews() {
		final FastIntByteMap source = new FastIntByteMap();
		source.put(Integer.MIN_VALUE, (byte) 11);
		source.put(1, (byte) -22);
		final FastIntByteMap shared = (FastIntByteMap) source.shared();
		final FastIntByteMap unmodifiable = (FastIntByteMap) source.unmodifiable();
		final FastIntByteMap sharedUnmod = (FastIntByteMap) shared.unmodifiable();
		TestContext.assertTrue(source.equals(shared));
		TestContext.assertTrue(shared.equals(source));
		TestContext.assertTrue(source.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(source));
		TestContext.assertTrue(shared.equals(sharedUnmod));
		TestContext.assertTrue(sharedUnmod.equals(shared));
		TestContext.assertEquals(source.hashCode(), shared.hashCode());
		TestContext.assertEquals(source.hashCode(), unmodifiable.hashCode());
		TestContext.assertEquals(source.hashCode(), sharedUnmod.hashCode());
		final FastIntIterator kit = (FastIntIterator) shared.keyIterator();
		boolean badRemove = false;
		try { kit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		int kCount = 0;
		while(kit.hasNext()) { kit.next(); ++kCount; }
		TestContext.assertEquals(2, kCount);
		boolean noMore = false;
		try { kit.next(); } catch(final NoSuchElementException ex) { noMore = true; }
		TestContext.assertTrue(noMore);
		final FastByteIterator vit = (FastByteIterator) shared.valueIterator();
		TestContext.assertTrue(vit.hasNext());
		vit.next();
		shared.ensureCapacity(64);
		vit.remove();
		TestContext.assertEquals(1, unmodifiable.size());
		TestContext.assertEquals(1, sharedUnmod.size());
		badRemove = false;
		try { vit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		final FastIntIterator ukit = (FastIntIterator) unmodifiable.keyIterator();
		ukit.next();
		int rejected = 0;
		try { ukit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		final FastByteIterator uvit = (FastByteIterator) sharedUnmod.valueIterator();
		uvit.next();
		try { uvit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.put(7, (byte) 11); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putIfAbsent(7, (byte) 11); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(new int[] { 7 }, new byte[] { (byte) 11 }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(source); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Integer.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Integer.MIN_VALUE, (byte) 99); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeKey(Integer.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeEntry(Integer.MIN_VALUE, (byte) 11); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new int[] { Integer.MIN_VALUE }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new FastIntSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.retainAllKeys(new FastIntSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.clear(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.reset(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.trimToSize(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.shared(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		TestContext.assertEquals(18, rejected);
	}
	private void checkIntCharMapPutGetRemove() {
		final int k1 = Integer.MIN_VALUE;
		final int k2 = 0;
		final int k3 = 1;
		final int k4 = Integer.MAX_VALUE;
		final int kAbsent = 424242;
		final char v1 = 'A';
		final char v2 = 'Z';
		final char v3 = '\0';
		final char v4 = 'm';
		final char fallback = '!';
		final char wrongVal = '~';
		final FastIntCharMap map = new FastIntCharMap();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue((map.get(k1) == '\0'));
		TestContext.assertTrue((map.get(k1, fallback) == fallback));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((map.put(k1, v1) == '\0'));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		TestContext.assertTrue(map.containsValue(v1));
		TestContext.assertTrue((map.get(k1) == 'A'));
		TestContext.assertTrue((map.put(k1, v2) == 'A'));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue((map.get(k1) == 'Z'));
		TestContext.assertFalse(map.putIfAbsent(k1, v1));
		TestContext.assertTrue((map.get(k1) == 'Z'));
		TestContext.assertTrue(map.putIfAbsent(k3, v3));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue((map.get(k3, fallback) == '\0'));
		TestContext.assertFalse(map.containsValue('~'));
		final int[] bulkKeys = new int[] { k2, k4 };
		final char[] bulkVals = new char[] { v2, v4 };
		TestContext.assertTrue(map.putAll(bulkKeys, bulkVals));
		TestContext.assertEquals(4, map.size());
		TestContext.assertFalse(map.putAll(bulkKeys, bulkVals));
		TestContext.assertFalse(map.putAll((int[]) null, (char[]) null));
		boolean threw = false;
		try {
			map.putAll(new int[] { k1 }, bulkVals);
		}
		catch(final IllegalArgumentException ex) {
			threw = true;
		}
		TestContext.assertTrue(threw);
		final FastIntCharMap copy = new FastIntCharMap(map);
		TestContext.assertTrue(map.equals(copy));
		TestContext.assertTrue(copy.equals(map));
		TestContext.assertEquals(map.hashCode(), copy.hashCode());
		TestContext.assertFalse(map.putAll(copy));
		TestContext.assertFalse(map.putAll(map));
		final FastIntCharMap fromArrays = new FastIntCharMap(bulkKeys, bulkVals);
		TestContext.assertEquals(2, fromArrays.size());
		TestContext.assertTrue(fromArrays.containsKey(k2));
		TestContext.assertTrue(fromArrays.containsKey(k4));
		TestContext.assertEquals(4, map.keys().length);
		TestContext.assertEquals(4, map.values().length);
		final FastIntSet ks = map.keySet();
		TestContext.assertEquals(4, ks.size());
		TestContext.assertTrue(ks.contains(k1));
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(map.toString().indexOf('=') >= 0);
		try {
			final FastIntCharMap cloned = (FastIntCharMap) map.clone();
			TestContext.assertTrue(map.equals(cloned));
			cloned.put(kAbsent, v1);
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException ex) {
			TestContext.assertTrue(false);
		}
		TestContext.assertFalse(map.removeEntry(k1, wrongVal));
		TestContext.assertTrue(map.removeEntry(k1, v2));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((map.remove(kAbsent, fallback) == fallback));
		TestContext.assertTrue((map.remove(k3) == '\0'));
		TestContext.assertTrue(map.removeKey(k2));
		TestContext.assertFalse(map.removeKey(kAbsent));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k4));
		TestContext.assertTrue((map.put(k1, v1) == '\0'));
		TestContext.assertTrue(map.removeAllKeys(new int[] { k1 }));
		final FastIntSet remSet = new FastIntSet(new int[] { k4 });
		TestContext.assertTrue(map.putIfAbsent(k2, v2));
		TestContext.assertTrue(map.retainAllKeys(remSet));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeAllKeys(remSet));
		TestContext.assertEquals(0, map.size());
	}
	private void checkIntCharMapChurn() {
		final FastIntCharMap map = new FastIntCharMap(16);
		for(int round = 0; round < 256; ++round) {
			for(int i = 0; i < 8; ++i) {
				final int key = (round * 13 + i);
				final char val = ((char) ('a' + ((round + i) % 26)));
				TestContext.assertTrue(map.putIfAbsent(key, val));
			}
			for(int i = 0; i < 8; ++i) {
				final int key = (round * 13 + i);
				TestContext.assertTrue(map.removeKey(key));
			}
			TestContext.assertFalse(map.containsKey((round * 13 + 31)));
		}
		TestContext.assertEquals(0, map.size());
		final int keep = 987654321;
		for(int i = 0; i < 50; ++i) {
			map.put(keep, 'A');
		}
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeKey(keep));
		TestContext.assertTrue(map.putIfAbsent(7, 'A'));
		TestContext.assertTrue(map.putIfAbsent(9, 'Z'));
		final FastIntIterator it = (FastIntIterator) map.keyIterator();
		TestContext.assertTrue(it.hasNext());
		final int returned = it.next();
		map.ensureCapacity(128);
		final int sizeBeforeRemove = map.size();
		it.remove();
		TestContext.assertFalse(map.containsKey(returned));
		TestContext.assertEquals(sizeBeforeRemove - 1, map.size());
		map.trimToSize();
		TestContext.assertEquals(1, map.size());
	}
	private void checkIntCharMapEmptyFastPaths() {
		final char fallback = '!';
		final int[] emptyKeys = new int[0];
		final char[] emptyVals = new char[0];
		final FastIntSet emptySet = new FastIntSet();
		final FastIntCharMap emptySource = new FastIntCharMap();
		final FastIntCharMap map = new FastIntCharMap(16);
		TestContext.assertTrue((map.get(7) == '\0'));
		TestContext.assertTrue((map.get(7, fallback) == fallback));
		TestContext.assertFalse(map.containsKey(7));
		TestContext.assertFalse(map.containsValue('A'));
		TestContext.assertTrue((map.remove(7) == '\0'));
		TestContext.assertTrue((map.remove(7, fallback) == fallback));
		TestContext.assertFalse(map.removeKey(7));
		TestContext.assertFalse(map.removeEntry(7, 'A'));
		TestContext.assertFalse(map.removeAllKeys((int[]) null));
		TestContext.assertFalse(map.removeAllKeys(emptyKeys));
		TestContext.assertFalse(map.removeAllKeys((FastIntSet) null));
		TestContext.assertFalse(map.removeAllKeys(emptySet));
		TestContext.assertFalse(map.retainAllKeys((FastIntSet) null));
		TestContext.assertFalse(map.retainAllKeys(emptySet));
		TestContext.assertFalse(map.putAll((FastIntCharMap) null));
		TestContext.assertFalse(map.putAll(emptySource));
		TestContext.assertFalse(map.putAll(emptyKeys, emptyVals));
		map.clear();
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertTrue(map.keySet().isEmpty());
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		TestContext.assertTrue(map.putIfAbsent(1, 'A'));
		TestContext.assertTrue(map.putIfAbsent(Integer.MAX_VALUE, 'Z'));
		TestContext.assertTrue(map.removeKey(1));
		TestContext.assertTrue(map.removeKey(Integer.MAX_VALUE));
		TestContext.assertEquals(0, map.size());
		TestContext.assertFalse(map.containsKey(1));
		TestContext.assertFalse(map.containsValue('A'));
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		final FastIntCharMap shared = (FastIntCharMap) map.shared();
		final FastIntCharMap unmodifiable = (FastIntCharMap) map.unmodifiable();
		TestContext.assertTrue((shared.get(7, fallback) == fallback));
		TestContext.assertTrue((unmodifiable.get(7, fallback) == fallback));
		TestContext.assertFalse(shared.containsKey(7));
		TestContext.assertFalse(unmodifiable.containsKey(7));
		TestContext.assertEquals(0, shared.keys().length);
		TestContext.assertEquals(0, unmodifiable.keys().length);
		TestContext.assertEquals("{}", shared.toString());
		TestContext.assertEquals("{}", unmodifiable.toString());
		TestContext.assertFalse(shared.keyIterator().hasNext());
		TestContext.assertFalse(unmodifiable.valueIterator().hasNext());
		shared.clear();
		TestContext.assertTrue(shared.putIfAbsent(7, 'A'));
		TestContext.assertTrue(unmodifiable.containsKey(7));
	}
	private void checkIntCharMapViews() {
		final FastIntCharMap source = new FastIntCharMap();
		source.put(Integer.MIN_VALUE, 'A');
		source.put(1, 'Z');
		final FastIntCharMap shared = (FastIntCharMap) source.shared();
		final FastIntCharMap unmodifiable = (FastIntCharMap) source.unmodifiable();
		final FastIntCharMap sharedUnmod = (FastIntCharMap) shared.unmodifiable();
		TestContext.assertTrue(source.equals(shared));
		TestContext.assertTrue(shared.equals(source));
		TestContext.assertTrue(source.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(source));
		TestContext.assertTrue(shared.equals(sharedUnmod));
		TestContext.assertTrue(sharedUnmod.equals(shared));
		TestContext.assertEquals(source.hashCode(), shared.hashCode());
		TestContext.assertEquals(source.hashCode(), unmodifiable.hashCode());
		TestContext.assertEquals(source.hashCode(), sharedUnmod.hashCode());
		final FastIntIterator kit = (FastIntIterator) shared.keyIterator();
		boolean badRemove = false;
		try { kit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		int kCount = 0;
		while(kit.hasNext()) { kit.next(); ++kCount; }
		TestContext.assertEquals(2, kCount);
		boolean noMore = false;
		try { kit.next(); } catch(final NoSuchElementException ex) { noMore = true; }
		TestContext.assertTrue(noMore);
		final FastCharIterator vit = (FastCharIterator) shared.valueIterator();
		TestContext.assertTrue(vit.hasNext());
		vit.next();
		shared.ensureCapacity(64);
		vit.remove();
		TestContext.assertEquals(1, unmodifiable.size());
		TestContext.assertEquals(1, sharedUnmod.size());
		badRemove = false;
		try { vit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		final FastIntIterator ukit = (FastIntIterator) unmodifiable.keyIterator();
		ukit.next();
		int rejected = 0;
		try { ukit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		final FastCharIterator uvit = (FastCharIterator) sharedUnmod.valueIterator();
		uvit.next();
		try { uvit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.put(7, 'A'); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putIfAbsent(7, 'A'); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(new int[] { 7 }, new char[] { 'A' }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(source); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Integer.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Integer.MIN_VALUE, '!'); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeKey(Integer.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeEntry(Integer.MIN_VALUE, 'A'); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new int[] { Integer.MIN_VALUE }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new FastIntSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.retainAllKeys(new FastIntSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.clear(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.reset(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.trimToSize(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.shared(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		TestContext.assertEquals(18, rejected);
	}
	private void checkIntDoubleMapPutGetRemove() {
		final int k1 = Integer.MIN_VALUE;
		final int k2 = 0;
		final int k3 = 1;
		final int k4 = Integer.MAX_VALUE;
		final int kAbsent = 424242;
		final double v1 = 1.25d;
		final double v2 = -2.5d;
		final double v3 = 0.0d;
		final double v4 = 3.75d;
		final double fallback = 9.5d;
		final double wrongVal = 88.5d;
		final FastIntDoubleMap map = new FastIntDoubleMap();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue((Double.doubleToLongBits(map.get(k1)) == Double.doubleToLongBits(0.0d)));
		TestContext.assertTrue((Double.doubleToLongBits(map.get(k1, fallback)) == Double.doubleToLongBits(fallback)));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((Double.doubleToLongBits(map.put(k1, v1)) == Double.doubleToLongBits(0.0d)));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		TestContext.assertTrue(map.containsValue(v1));
		TestContext.assertTrue((Double.doubleToLongBits(map.get(k1)) == Double.doubleToLongBits(1.25d)));
		TestContext.assertTrue((Double.doubleToLongBits(map.put(k1, v2)) == Double.doubleToLongBits(1.25d)));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue((Double.doubleToLongBits(map.get(k1)) == Double.doubleToLongBits(-2.5d)));
		TestContext.assertFalse(map.putIfAbsent(k1, v1));
		TestContext.assertTrue((Double.doubleToLongBits(map.get(k1)) == Double.doubleToLongBits(-2.5d)));
		TestContext.assertTrue(map.putIfAbsent(k3, v3));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue((Double.doubleToLongBits(map.get(k3, fallback)) == Double.doubleToLongBits(0.0d)));
		TestContext.assertFalse(map.containsValue(88.5d));
		final int[] bulkKeys = new int[] { k2, k4 };
		final double[] bulkVals = new double[] { v2, v4 };
		TestContext.assertTrue(map.putAll(bulkKeys, bulkVals));
		TestContext.assertEquals(4, map.size());
		TestContext.assertFalse(map.putAll(bulkKeys, bulkVals));
		TestContext.assertFalse(map.putAll((int[]) null, (double[]) null));
		boolean threw = false;
		try {
			map.putAll(new int[] { k1 }, bulkVals);
		}
		catch(final IllegalArgumentException ex) {
			threw = true;
		}
		TestContext.assertTrue(threw);
		final FastIntDoubleMap copy = new FastIntDoubleMap(map);
		TestContext.assertTrue(map.equals(copy));
		TestContext.assertTrue(copy.equals(map));
		TestContext.assertEquals(map.hashCode(), copy.hashCode());
		TestContext.assertFalse(map.putAll(copy));
		TestContext.assertFalse(map.putAll(map));
		final FastIntDoubleMap fromArrays = new FastIntDoubleMap(bulkKeys, bulkVals);
		TestContext.assertEquals(2, fromArrays.size());
		TestContext.assertTrue(fromArrays.containsKey(k2));
		TestContext.assertTrue(fromArrays.containsKey(k4));
		TestContext.assertEquals(4, map.keys().length);
		TestContext.assertEquals(4, map.values().length);
		final FastIntSet ks = map.keySet();
		TestContext.assertEquals(4, ks.size());
		TestContext.assertTrue(ks.contains(k1));
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(map.toString().indexOf('=') >= 0);
		try {
			final FastIntDoubleMap cloned = (FastIntDoubleMap) map.clone();
			TestContext.assertTrue(map.equals(cloned));
			cloned.put(kAbsent, v1);
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException ex) {
			TestContext.assertTrue(false);
		}
		TestContext.assertFalse(map.removeEntry(k1, wrongVal));
		TestContext.assertTrue(map.removeEntry(k1, v2));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((Double.doubleToLongBits(map.remove(kAbsent, fallback)) == Double.doubleToLongBits(fallback)));
		TestContext.assertTrue((Double.doubleToLongBits(map.remove(k3)) == Double.doubleToLongBits(0.0d)));
		TestContext.assertTrue(map.removeKey(k2));
		TestContext.assertFalse(map.removeKey(kAbsent));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k4));
		TestContext.assertTrue((Double.doubleToLongBits(map.put(k1, v1)) == Double.doubleToLongBits(0.0d)));
		TestContext.assertTrue(map.removeAllKeys(new int[] { k1 }));
		final FastIntSet remSet = new FastIntSet(new int[] { k4 });
		TestContext.assertTrue(map.putIfAbsent(k2, v2));
		TestContext.assertTrue(map.retainAllKeys(remSet));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeAllKeys(remSet));
		TestContext.assertEquals(0, map.size());
	}
	private void checkIntDoubleMapChurn() {
		final FastIntDoubleMap map = new FastIntDoubleMap(16);
		for(int round = 0; round < 256; ++round) {
			for(int i = 0; i < 8; ++i) {
				final int key = (round * 13 + i);
				final double val = (round * 1.5d + i + 0.25d);
				TestContext.assertTrue(map.putIfAbsent(key, val));
			}
			for(int i = 0; i < 8; ++i) {
				final int key = (round * 13 + i);
				TestContext.assertTrue(map.removeKey(key));
			}
			TestContext.assertFalse(map.containsKey((round * 13 + 31)));
		}
		TestContext.assertEquals(0, map.size());
		final int keep = 987654321;
		for(int i = 0; i < 50; ++i) {
			map.put(keep, 1.25d);
		}
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeKey(keep));
		TestContext.assertTrue(map.putIfAbsent(7, 1.25d));
		TestContext.assertTrue(map.putIfAbsent(9, -2.5d));
		final FastIntIterator it = (FastIntIterator) map.keyIterator();
		TestContext.assertTrue(it.hasNext());
		final int returned = it.next();
		map.ensureCapacity(128);
		final int sizeBeforeRemove = map.size();
		it.remove();
		TestContext.assertFalse(map.containsKey(returned));
		TestContext.assertEquals(sizeBeforeRemove - 1, map.size());
		map.trimToSize();
		TestContext.assertEquals(1, map.size());
	}
	private void checkIntDoubleMapEmptyFastPaths() {
		final double fallback = 9.5d;
		final int[] emptyKeys = new int[0];
		final double[] emptyVals = new double[0];
		final FastIntSet emptySet = new FastIntSet();
		final FastIntDoubleMap emptySource = new FastIntDoubleMap();
		final FastIntDoubleMap map = new FastIntDoubleMap(16);
		TestContext.assertTrue((Double.doubleToLongBits(map.get(7)) == Double.doubleToLongBits(0.0d)));
		TestContext.assertTrue((Double.doubleToLongBits(map.get(7, fallback)) == Double.doubleToLongBits(fallback)));
		TestContext.assertFalse(map.containsKey(7));
		TestContext.assertFalse(map.containsValue(1.25d));
		TestContext.assertTrue((Double.doubleToLongBits(map.remove(7)) == Double.doubleToLongBits(0.0d)));
		TestContext.assertTrue((Double.doubleToLongBits(map.remove(7, fallback)) == Double.doubleToLongBits(fallback)));
		TestContext.assertFalse(map.removeKey(7));
		TestContext.assertFalse(map.removeEntry(7, 1.25d));
		TestContext.assertFalse(map.removeAllKeys((int[]) null));
		TestContext.assertFalse(map.removeAllKeys(emptyKeys));
		TestContext.assertFalse(map.removeAllKeys((FastIntSet) null));
		TestContext.assertFalse(map.removeAllKeys(emptySet));
		TestContext.assertFalse(map.retainAllKeys((FastIntSet) null));
		TestContext.assertFalse(map.retainAllKeys(emptySet));
		TestContext.assertFalse(map.putAll((FastIntDoubleMap) null));
		TestContext.assertFalse(map.putAll(emptySource));
		TestContext.assertFalse(map.putAll(emptyKeys, emptyVals));
		map.clear();
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertTrue(map.keySet().isEmpty());
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		TestContext.assertTrue(map.putIfAbsent(1, 1.25d));
		TestContext.assertTrue(map.putIfAbsent(Integer.MAX_VALUE, -2.5d));
		TestContext.assertTrue(map.removeKey(1));
		TestContext.assertTrue(map.removeKey(Integer.MAX_VALUE));
		TestContext.assertEquals(0, map.size());
		TestContext.assertFalse(map.containsKey(1));
		TestContext.assertFalse(map.containsValue(1.25d));
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		final FastIntDoubleMap shared = (FastIntDoubleMap) map.shared();
		final FastIntDoubleMap unmodifiable = (FastIntDoubleMap) map.unmodifiable();
		TestContext.assertTrue((Double.doubleToLongBits(shared.get(7, fallback)) == Double.doubleToLongBits(fallback)));
		TestContext.assertTrue((Double.doubleToLongBits(unmodifiable.get(7, fallback)) == Double.doubleToLongBits(fallback)));
		TestContext.assertFalse(shared.containsKey(7));
		TestContext.assertFalse(unmodifiable.containsKey(7));
		TestContext.assertEquals(0, shared.keys().length);
		TestContext.assertEquals(0, unmodifiable.keys().length);
		TestContext.assertEquals("{}", shared.toString());
		TestContext.assertEquals("{}", unmodifiable.toString());
		TestContext.assertFalse(shared.keyIterator().hasNext());
		TestContext.assertFalse(unmodifiable.valueIterator().hasNext());
		shared.clear();
		TestContext.assertTrue(shared.putIfAbsent(7, 1.25d));
		TestContext.assertTrue(unmodifiable.containsKey(7));
	}
	private void checkIntDoubleMapViews() {
		final FastIntDoubleMap source = new FastIntDoubleMap();
		source.put(Integer.MIN_VALUE, 1.25d);
		source.put(1, -2.5d);
		final FastIntDoubleMap shared = (FastIntDoubleMap) source.shared();
		final FastIntDoubleMap unmodifiable = (FastIntDoubleMap) source.unmodifiable();
		final FastIntDoubleMap sharedUnmod = (FastIntDoubleMap) shared.unmodifiable();
		TestContext.assertTrue(source.equals(shared));
		TestContext.assertTrue(shared.equals(source));
		TestContext.assertTrue(source.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(source));
		TestContext.assertTrue(shared.equals(sharedUnmod));
		TestContext.assertTrue(sharedUnmod.equals(shared));
		TestContext.assertEquals(source.hashCode(), shared.hashCode());
		TestContext.assertEquals(source.hashCode(), unmodifiable.hashCode());
		TestContext.assertEquals(source.hashCode(), sharedUnmod.hashCode());
		final FastIntIterator kit = (FastIntIterator) shared.keyIterator();
		boolean badRemove = false;
		try { kit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		int kCount = 0;
		while(kit.hasNext()) { kit.next(); ++kCount; }
		TestContext.assertEquals(2, kCount);
		boolean noMore = false;
		try { kit.next(); } catch(final NoSuchElementException ex) { noMore = true; }
		TestContext.assertTrue(noMore);
		final FastDoubleIterator vit = (FastDoubleIterator) shared.valueIterator();
		TestContext.assertTrue(vit.hasNext());
		vit.next();
		shared.ensureCapacity(64);
		vit.remove();
		TestContext.assertEquals(1, unmodifiable.size());
		TestContext.assertEquals(1, sharedUnmod.size());
		badRemove = false;
		try { vit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		final FastIntIterator ukit = (FastIntIterator) unmodifiable.keyIterator();
		ukit.next();
		int rejected = 0;
		try { ukit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		final FastDoubleIterator uvit = (FastDoubleIterator) sharedUnmod.valueIterator();
		uvit.next();
		try { uvit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.put(7, 1.25d); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putIfAbsent(7, 1.25d); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(new int[] { 7 }, new double[] { 1.25d }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(source); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Integer.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Integer.MIN_VALUE, 9.5d); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeKey(Integer.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeEntry(Integer.MIN_VALUE, 1.25d); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new int[] { Integer.MIN_VALUE }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new FastIntSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.retainAllKeys(new FastIntSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.clear(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.reset(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.trimToSize(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.shared(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		TestContext.assertEquals(18, rejected);
	}
	private void checkIntFloatMapPutGetRemove() {
		final int k1 = Integer.MIN_VALUE;
		final int k2 = 0;
		final int k3 = 1;
		final int k4 = Integer.MAX_VALUE;
		final int kAbsent = 424242;
		final float v1 = 1.25f;
		final float v2 = -2.5f;
		final float v3 = 0.0f;
		final float v4 = 3.75f;
		final float fallback = 9.5f;
		final float wrongVal = 88.5f;
		final FastIntFloatMap map = new FastIntFloatMap();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue((Float.floatToIntBits(map.get(k1)) == Float.floatToIntBits(0.0f)));
		TestContext.assertTrue((Float.floatToIntBits(map.get(k1, fallback)) == Float.floatToIntBits(fallback)));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((Float.floatToIntBits(map.put(k1, v1)) == Float.floatToIntBits(0.0f)));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		TestContext.assertTrue(map.containsValue(v1));
		TestContext.assertTrue((Float.floatToIntBits(map.get(k1)) == Float.floatToIntBits(1.25f)));
		TestContext.assertTrue((Float.floatToIntBits(map.put(k1, v2)) == Float.floatToIntBits(1.25f)));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue((Float.floatToIntBits(map.get(k1)) == Float.floatToIntBits(-2.5f)));
		TestContext.assertFalse(map.putIfAbsent(k1, v1));
		TestContext.assertTrue((Float.floatToIntBits(map.get(k1)) == Float.floatToIntBits(-2.5f)));
		TestContext.assertTrue(map.putIfAbsent(k3, v3));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue((Float.floatToIntBits(map.get(k3, fallback)) == Float.floatToIntBits(0.0f)));
		TestContext.assertFalse(map.containsValue(88.5f));
		final int[] bulkKeys = new int[] { k2, k4 };
		final float[] bulkVals = new float[] { v2, v4 };
		TestContext.assertTrue(map.putAll(bulkKeys, bulkVals));
		TestContext.assertEquals(4, map.size());
		TestContext.assertFalse(map.putAll(bulkKeys, bulkVals));
		TestContext.assertFalse(map.putAll((int[]) null, (float[]) null));
		boolean threw = false;
		try {
			map.putAll(new int[] { k1 }, bulkVals);
		}
		catch(final IllegalArgumentException ex) {
			threw = true;
		}
		TestContext.assertTrue(threw);
		final FastIntFloatMap copy = new FastIntFloatMap(map);
		TestContext.assertTrue(map.equals(copy));
		TestContext.assertTrue(copy.equals(map));
		TestContext.assertEquals(map.hashCode(), copy.hashCode());
		TestContext.assertFalse(map.putAll(copy));
		TestContext.assertFalse(map.putAll(map));
		final FastIntFloatMap fromArrays = new FastIntFloatMap(bulkKeys, bulkVals);
		TestContext.assertEquals(2, fromArrays.size());
		TestContext.assertTrue(fromArrays.containsKey(k2));
		TestContext.assertTrue(fromArrays.containsKey(k4));
		TestContext.assertEquals(4, map.keys().length);
		TestContext.assertEquals(4, map.values().length);
		final FastIntSet ks = map.keySet();
		TestContext.assertEquals(4, ks.size());
		TestContext.assertTrue(ks.contains(k1));
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(map.toString().indexOf('=') >= 0);
		try {
			final FastIntFloatMap cloned = (FastIntFloatMap) map.clone();
			TestContext.assertTrue(map.equals(cloned));
			cloned.put(kAbsent, v1);
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException ex) {
			TestContext.assertTrue(false);
		}
		TestContext.assertFalse(map.removeEntry(k1, wrongVal));
		TestContext.assertTrue(map.removeEntry(k1, v2));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((Float.floatToIntBits(map.remove(kAbsent, fallback)) == Float.floatToIntBits(fallback)));
		TestContext.assertTrue((Float.floatToIntBits(map.remove(k3)) == Float.floatToIntBits(0.0f)));
		TestContext.assertTrue(map.removeKey(k2));
		TestContext.assertFalse(map.removeKey(kAbsent));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k4));
		TestContext.assertTrue((Float.floatToIntBits(map.put(k1, v1)) == Float.floatToIntBits(0.0f)));
		TestContext.assertTrue(map.removeAllKeys(new int[] { k1 }));
		final FastIntSet remSet = new FastIntSet(new int[] { k4 });
		TestContext.assertTrue(map.putIfAbsent(k2, v2));
		TestContext.assertTrue(map.retainAllKeys(remSet));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeAllKeys(remSet));
		TestContext.assertEquals(0, map.size());
	}
	private void checkIntFloatMapChurn() {
		final FastIntFloatMap map = new FastIntFloatMap(16);
		for(int round = 0; round < 256; ++round) {
			for(int i = 0; i < 8; ++i) {
				final int key = (round * 13 + i);
				final float val = (round * 1.5f + i + 0.25f);
				TestContext.assertTrue(map.putIfAbsent(key, val));
			}
			for(int i = 0; i < 8; ++i) {
				final int key = (round * 13 + i);
				TestContext.assertTrue(map.removeKey(key));
			}
			TestContext.assertFalse(map.containsKey((round * 13 + 31)));
		}
		TestContext.assertEquals(0, map.size());
		final int keep = 987654321;
		for(int i = 0; i < 50; ++i) {
			map.put(keep, 1.25f);
		}
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeKey(keep));
		TestContext.assertTrue(map.putIfAbsent(7, 1.25f));
		TestContext.assertTrue(map.putIfAbsent(9, -2.5f));
		final FastIntIterator it = (FastIntIterator) map.keyIterator();
		TestContext.assertTrue(it.hasNext());
		final int returned = it.next();
		map.ensureCapacity(128);
		final int sizeBeforeRemove = map.size();
		it.remove();
		TestContext.assertFalse(map.containsKey(returned));
		TestContext.assertEquals(sizeBeforeRemove - 1, map.size());
		map.trimToSize();
		TestContext.assertEquals(1, map.size());
	}
	private void checkIntFloatMapEmptyFastPaths() {
		final float fallback = 9.5f;
		final int[] emptyKeys = new int[0];
		final float[] emptyVals = new float[0];
		final FastIntSet emptySet = new FastIntSet();
		final FastIntFloatMap emptySource = new FastIntFloatMap();
		final FastIntFloatMap map = new FastIntFloatMap(16);
		TestContext.assertTrue((Float.floatToIntBits(map.get(7)) == Float.floatToIntBits(0.0f)));
		TestContext.assertTrue((Float.floatToIntBits(map.get(7, fallback)) == Float.floatToIntBits(fallback)));
		TestContext.assertFalse(map.containsKey(7));
		TestContext.assertFalse(map.containsValue(1.25f));
		TestContext.assertTrue((Float.floatToIntBits(map.remove(7)) == Float.floatToIntBits(0.0f)));
		TestContext.assertTrue((Float.floatToIntBits(map.remove(7, fallback)) == Float.floatToIntBits(fallback)));
		TestContext.assertFalse(map.removeKey(7));
		TestContext.assertFalse(map.removeEntry(7, 1.25f));
		TestContext.assertFalse(map.removeAllKeys((int[]) null));
		TestContext.assertFalse(map.removeAllKeys(emptyKeys));
		TestContext.assertFalse(map.removeAllKeys((FastIntSet) null));
		TestContext.assertFalse(map.removeAllKeys(emptySet));
		TestContext.assertFalse(map.retainAllKeys((FastIntSet) null));
		TestContext.assertFalse(map.retainAllKeys(emptySet));
		TestContext.assertFalse(map.putAll((FastIntFloatMap) null));
		TestContext.assertFalse(map.putAll(emptySource));
		TestContext.assertFalse(map.putAll(emptyKeys, emptyVals));
		map.clear();
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertTrue(map.keySet().isEmpty());
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		TestContext.assertTrue(map.putIfAbsent(1, 1.25f));
		TestContext.assertTrue(map.putIfAbsent(Integer.MAX_VALUE, -2.5f));
		TestContext.assertTrue(map.removeKey(1));
		TestContext.assertTrue(map.removeKey(Integer.MAX_VALUE));
		TestContext.assertEquals(0, map.size());
		TestContext.assertFalse(map.containsKey(1));
		TestContext.assertFalse(map.containsValue(1.25f));
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		final FastIntFloatMap shared = (FastIntFloatMap) map.shared();
		final FastIntFloatMap unmodifiable = (FastIntFloatMap) map.unmodifiable();
		TestContext.assertTrue((Float.floatToIntBits(shared.get(7, fallback)) == Float.floatToIntBits(fallback)));
		TestContext.assertTrue((Float.floatToIntBits(unmodifiable.get(7, fallback)) == Float.floatToIntBits(fallback)));
		TestContext.assertFalse(shared.containsKey(7));
		TestContext.assertFalse(unmodifiable.containsKey(7));
		TestContext.assertEquals(0, shared.keys().length);
		TestContext.assertEquals(0, unmodifiable.keys().length);
		TestContext.assertEquals("{}", shared.toString());
		TestContext.assertEquals("{}", unmodifiable.toString());
		TestContext.assertFalse(shared.keyIterator().hasNext());
		TestContext.assertFalse(unmodifiable.valueIterator().hasNext());
		shared.clear();
		TestContext.assertTrue(shared.putIfAbsent(7, 1.25f));
		TestContext.assertTrue(unmodifiable.containsKey(7));
	}
	private void checkIntFloatMapViews() {
		final FastIntFloatMap source = new FastIntFloatMap();
		source.put(Integer.MIN_VALUE, 1.25f);
		source.put(1, -2.5f);
		final FastIntFloatMap shared = (FastIntFloatMap) source.shared();
		final FastIntFloatMap unmodifiable = (FastIntFloatMap) source.unmodifiable();
		final FastIntFloatMap sharedUnmod = (FastIntFloatMap) shared.unmodifiable();
		TestContext.assertTrue(source.equals(shared));
		TestContext.assertTrue(shared.equals(source));
		TestContext.assertTrue(source.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(source));
		TestContext.assertTrue(shared.equals(sharedUnmod));
		TestContext.assertTrue(sharedUnmod.equals(shared));
		TestContext.assertEquals(source.hashCode(), shared.hashCode());
		TestContext.assertEquals(source.hashCode(), unmodifiable.hashCode());
		TestContext.assertEquals(source.hashCode(), sharedUnmod.hashCode());
		final FastIntIterator kit = (FastIntIterator) shared.keyIterator();
		boolean badRemove = false;
		try { kit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		int kCount = 0;
		while(kit.hasNext()) { kit.next(); ++kCount; }
		TestContext.assertEquals(2, kCount);
		boolean noMore = false;
		try { kit.next(); } catch(final NoSuchElementException ex) { noMore = true; }
		TestContext.assertTrue(noMore);
		final FastFloatIterator vit = (FastFloatIterator) shared.valueIterator();
		TestContext.assertTrue(vit.hasNext());
		vit.next();
		shared.ensureCapacity(64);
		vit.remove();
		TestContext.assertEquals(1, unmodifiable.size());
		TestContext.assertEquals(1, sharedUnmod.size());
		badRemove = false;
		try { vit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		final FastIntIterator ukit = (FastIntIterator) unmodifiable.keyIterator();
		ukit.next();
		int rejected = 0;
		try { ukit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		final FastFloatIterator uvit = (FastFloatIterator) sharedUnmod.valueIterator();
		uvit.next();
		try { uvit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.put(7, 1.25f); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putIfAbsent(7, 1.25f); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(new int[] { 7 }, new float[] { 1.25f }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(source); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Integer.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Integer.MIN_VALUE, 9.5f); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeKey(Integer.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeEntry(Integer.MIN_VALUE, 1.25f); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new int[] { Integer.MIN_VALUE }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new FastIntSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.retainAllKeys(new FastIntSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.clear(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.reset(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.trimToSize(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.shared(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		TestContext.assertEquals(18, rejected);
	}
	private void checkIntIntMapPutGetRemove() {
		final int k1 = Integer.MIN_VALUE;
		final int k2 = 0;
		final int k3 = 1;
		final int k4 = Integer.MAX_VALUE;
		final int kAbsent = 424242;
		final int v1 = 11;
		final int v2 = -22;
		final int v3 = 0;
		final int v4 = 333;
		final int fallback = 99;
		final int wrongVal = 555;
		final FastIntIntMap map = new FastIntIntMap();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue((map.get(k1) == 0));
		TestContext.assertTrue((map.get(k1, fallback) == fallback));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((map.put(k1, v1) == 0));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		TestContext.assertTrue(map.containsValue(v1));
		TestContext.assertTrue((map.get(k1) == 11));
		TestContext.assertTrue((map.put(k1, v2) == 11));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue((map.get(k1) == -22));
		TestContext.assertFalse(map.putIfAbsent(k1, v1));
		TestContext.assertTrue((map.get(k1) == -22));
		TestContext.assertTrue(map.putIfAbsent(k3, v3));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue((map.get(k3, fallback) == 0));
		TestContext.assertFalse(map.containsValue(555));
		final int[] bulkKeys = new int[] { k2, k4 };
		final int[] bulkVals = new int[] { v2, v4 };
		TestContext.assertTrue(map.putAll(bulkKeys, bulkVals));
		TestContext.assertEquals(4, map.size());
		TestContext.assertFalse(map.putAll(bulkKeys, bulkVals));
		TestContext.assertFalse(map.putAll((int[]) null, (int[]) null));
		boolean threw = false;
		try {
			map.putAll(new int[] { k1 }, bulkVals);
		}
		catch(final IllegalArgumentException ex) {
			threw = true;
		}
		TestContext.assertTrue(threw);
		final FastIntIntMap copy = new FastIntIntMap(map);
		TestContext.assertTrue(map.equals(copy));
		TestContext.assertTrue(copy.equals(map));
		TestContext.assertEquals(map.hashCode(), copy.hashCode());
		TestContext.assertFalse(map.putAll(copy));
		TestContext.assertFalse(map.putAll(map));
		final FastIntIntMap fromArrays = new FastIntIntMap(bulkKeys, bulkVals);
		TestContext.assertEquals(2, fromArrays.size());
		TestContext.assertTrue(fromArrays.containsKey(k2));
		TestContext.assertTrue(fromArrays.containsKey(k4));
		TestContext.assertEquals(4, map.keys().length);
		TestContext.assertEquals(4, map.values().length);
		final FastIntSet ks = map.keySet();
		TestContext.assertEquals(4, ks.size());
		TestContext.assertTrue(ks.contains(k1));
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(map.toString().indexOf('=') >= 0);
		try {
			final FastIntIntMap cloned = (FastIntIntMap) map.clone();
			TestContext.assertTrue(map.equals(cloned));
			cloned.put(kAbsent, v1);
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException ex) {
			TestContext.assertTrue(false);
		}
		TestContext.assertFalse(map.removeEntry(k1, wrongVal));
		TestContext.assertTrue(map.removeEntry(k1, v2));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((map.remove(kAbsent, fallback) == fallback));
		TestContext.assertTrue((map.remove(k3) == 0));
		TestContext.assertTrue(map.removeKey(k2));
		TestContext.assertFalse(map.removeKey(kAbsent));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k4));
		TestContext.assertTrue((map.put(k1, v1) == 0));
		TestContext.assertTrue(map.removeAllKeys(new int[] { k1 }));
		final FastIntSet remSet = new FastIntSet(new int[] { k4 });
		TestContext.assertTrue(map.putIfAbsent(k2, v2));
		TestContext.assertTrue(map.retainAllKeys(remSet));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeAllKeys(remSet));
		TestContext.assertEquals(0, map.size());
	}
	private void checkIntIntMapChurn() {
		final FastIntIntMap map = new FastIntIntMap(16);
		for(int round = 0; round < 256; ++round) {
			for(int i = 0; i < 8; ++i) {
				final int key = (round * 13 + i);
				final int val = (round * 7 + i);
				TestContext.assertTrue(map.putIfAbsent(key, val));
			}
			for(int i = 0; i < 8; ++i) {
				final int key = (round * 13 + i);
				TestContext.assertTrue(map.removeKey(key));
			}
			TestContext.assertFalse(map.containsKey((round * 13 + 31)));
		}
		TestContext.assertEquals(0, map.size());
		final int keep = 987654321;
		for(int i = 0; i < 50; ++i) {
			map.put(keep, 11);
		}
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeKey(keep));
		TestContext.assertTrue(map.putIfAbsent(7, 11));
		TestContext.assertTrue(map.putIfAbsent(9, -22));
		final FastIntIterator it = (FastIntIterator) map.keyIterator();
		TestContext.assertTrue(it.hasNext());
		final int returned = it.next();
		map.ensureCapacity(128);
		final int sizeBeforeRemove = map.size();
		it.remove();
		TestContext.assertFalse(map.containsKey(returned));
		TestContext.assertEquals(sizeBeforeRemove - 1, map.size());
		map.trimToSize();
		TestContext.assertEquals(1, map.size());
	}
	private void checkIntIntMapEmptyFastPaths() {
		final int fallback = 99;
		final int[] emptyKeys = new int[0];
		final int[] emptyVals = new int[0];
		final FastIntSet emptySet = new FastIntSet();
		final FastIntIntMap emptySource = new FastIntIntMap();
		final FastIntIntMap map = new FastIntIntMap(16);
		TestContext.assertTrue((map.get(7) == 0));
		TestContext.assertTrue((map.get(7, fallback) == fallback));
		TestContext.assertFalse(map.containsKey(7));
		TestContext.assertFalse(map.containsValue(11));
		TestContext.assertTrue((map.remove(7) == 0));
		TestContext.assertTrue((map.remove(7, fallback) == fallback));
		TestContext.assertFalse(map.removeKey(7));
		TestContext.assertFalse(map.removeEntry(7, 11));
		TestContext.assertFalse(map.removeAllKeys((int[]) null));
		TestContext.assertFalse(map.removeAllKeys(emptyKeys));
		TestContext.assertFalse(map.removeAllKeys((FastIntSet) null));
		TestContext.assertFalse(map.removeAllKeys(emptySet));
		TestContext.assertFalse(map.retainAllKeys((FastIntSet) null));
		TestContext.assertFalse(map.retainAllKeys(emptySet));
		TestContext.assertFalse(map.putAll((FastIntIntMap) null));
		TestContext.assertFalse(map.putAll(emptySource));
		TestContext.assertFalse(map.putAll(emptyKeys, emptyVals));
		map.clear();
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertTrue(map.keySet().isEmpty());
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		TestContext.assertTrue(map.putIfAbsent(1, 11));
		TestContext.assertTrue(map.putIfAbsent(Integer.MAX_VALUE, -22));
		TestContext.assertTrue(map.removeKey(1));
		TestContext.assertTrue(map.removeKey(Integer.MAX_VALUE));
		TestContext.assertEquals(0, map.size());
		TestContext.assertFalse(map.containsKey(1));
		TestContext.assertFalse(map.containsValue(11));
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		final FastIntIntMap shared = (FastIntIntMap) map.shared();
		final FastIntIntMap unmodifiable = (FastIntIntMap) map.unmodifiable();
		TestContext.assertTrue((shared.get(7, fallback) == fallback));
		TestContext.assertTrue((unmodifiable.get(7, fallback) == fallback));
		TestContext.assertFalse(shared.containsKey(7));
		TestContext.assertFalse(unmodifiable.containsKey(7));
		TestContext.assertEquals(0, shared.keys().length);
		TestContext.assertEquals(0, unmodifiable.keys().length);
		TestContext.assertEquals("{}", shared.toString());
		TestContext.assertEquals("{}", unmodifiable.toString());
		TestContext.assertFalse(shared.keyIterator().hasNext());
		TestContext.assertFalse(unmodifiable.valueIterator().hasNext());
		shared.clear();
		TestContext.assertTrue(shared.putIfAbsent(7, 11));
		TestContext.assertTrue(unmodifiable.containsKey(7));
	}
	private void checkIntIntMapViews() {
		final FastIntIntMap source = new FastIntIntMap();
		source.put(Integer.MIN_VALUE, 11);
		source.put(1, -22);
		final FastIntIntMap shared = (FastIntIntMap) source.shared();
		final FastIntIntMap unmodifiable = (FastIntIntMap) source.unmodifiable();
		final FastIntIntMap sharedUnmod = (FastIntIntMap) shared.unmodifiable();
		TestContext.assertTrue(source.equals(shared));
		TestContext.assertTrue(shared.equals(source));
		TestContext.assertTrue(source.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(source));
		TestContext.assertTrue(shared.equals(sharedUnmod));
		TestContext.assertTrue(sharedUnmod.equals(shared));
		TestContext.assertEquals(source.hashCode(), shared.hashCode());
		TestContext.assertEquals(source.hashCode(), unmodifiable.hashCode());
		TestContext.assertEquals(source.hashCode(), sharedUnmod.hashCode());
		final FastIntIterator kit = (FastIntIterator) shared.keyIterator();
		boolean badRemove = false;
		try { kit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		int kCount = 0;
		while(kit.hasNext()) { kit.next(); ++kCount; }
		TestContext.assertEquals(2, kCount);
		boolean noMore = false;
		try { kit.next(); } catch(final NoSuchElementException ex) { noMore = true; }
		TestContext.assertTrue(noMore);
		final FastIntIterator vit = (FastIntIterator) shared.valueIterator();
		TestContext.assertTrue(vit.hasNext());
		vit.next();
		shared.ensureCapacity(64);
		vit.remove();
		TestContext.assertEquals(1, unmodifiable.size());
		TestContext.assertEquals(1, sharedUnmod.size());
		badRemove = false;
		try { vit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		final FastIntIterator ukit = (FastIntIterator) unmodifiable.keyIterator();
		ukit.next();
		int rejected = 0;
		try { ukit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		final FastIntIterator uvit = (FastIntIterator) sharedUnmod.valueIterator();
		uvit.next();
		try { uvit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.put(7, 11); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putIfAbsent(7, 11); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(new int[] { 7 }, new int[] { 11 }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(source); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Integer.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Integer.MIN_VALUE, 99); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeKey(Integer.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeEntry(Integer.MIN_VALUE, 11); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new int[] { Integer.MIN_VALUE }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new FastIntSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.retainAllKeys(new FastIntSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.clear(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.reset(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.trimToSize(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.shared(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		TestContext.assertEquals(18, rejected);
	}
	private void checkIntLongMapPutGetRemove() {
		final int k1 = Integer.MIN_VALUE;
		final int k2 = 0;
		final int k3 = 1;
		final int k4 = Integer.MAX_VALUE;
		final int kAbsent = 424242;
		final long v1 = 11L;
		final long v2 = -22L;
		final long v3 = 0L;
		final long v4 = 0x200000001L;
		final long fallback = 99L;
		final long wrongVal = 555L;
		final FastIntLongMap map = new FastIntLongMap();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue((map.get(k1) == 0L));
		TestContext.assertTrue((map.get(k1, fallback) == fallback));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((map.put(k1, v1) == 0L));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		TestContext.assertTrue(map.containsValue(v1));
		TestContext.assertTrue((map.get(k1) == 11L));
		TestContext.assertTrue((map.put(k1, v2) == 11L));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue((map.get(k1) == -22L));
		TestContext.assertFalse(map.putIfAbsent(k1, v1));
		TestContext.assertTrue((map.get(k1) == -22L));
		TestContext.assertTrue(map.putIfAbsent(k3, v3));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue((map.get(k3, fallback) == 0L));
		TestContext.assertFalse(map.containsValue(555L));
		final int[] bulkKeys = new int[] { k2, k4 };
		final long[] bulkVals = new long[] { v2, v4 };
		TestContext.assertTrue(map.putAll(bulkKeys, bulkVals));
		TestContext.assertEquals(4, map.size());
		TestContext.assertFalse(map.putAll(bulkKeys, bulkVals));
		TestContext.assertFalse(map.putAll((int[]) null, (long[]) null));
		boolean threw = false;
		try {
			map.putAll(new int[] { k1 }, bulkVals);
		}
		catch(final IllegalArgumentException ex) {
			threw = true;
		}
		TestContext.assertTrue(threw);
		final FastIntLongMap copy = new FastIntLongMap(map);
		TestContext.assertTrue(map.equals(copy));
		TestContext.assertTrue(copy.equals(map));
		TestContext.assertEquals(map.hashCode(), copy.hashCode());
		TestContext.assertFalse(map.putAll(copy));
		TestContext.assertFalse(map.putAll(map));
		final FastIntLongMap fromArrays = new FastIntLongMap(bulkKeys, bulkVals);
		TestContext.assertEquals(2, fromArrays.size());
		TestContext.assertTrue(fromArrays.containsKey(k2));
		TestContext.assertTrue(fromArrays.containsKey(k4));
		TestContext.assertEquals(4, map.keys().length);
		TestContext.assertEquals(4, map.values().length);
		final FastIntSet ks = map.keySet();
		TestContext.assertEquals(4, ks.size());
		TestContext.assertTrue(ks.contains(k1));
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(map.toString().indexOf('=') >= 0);
		try {
			final FastIntLongMap cloned = (FastIntLongMap) map.clone();
			TestContext.assertTrue(map.equals(cloned));
			cloned.put(kAbsent, v1);
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException ex) {
			TestContext.assertTrue(false);
		}
		TestContext.assertFalse(map.removeEntry(k1, wrongVal));
		TestContext.assertTrue(map.removeEntry(k1, v2));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((map.remove(kAbsent, fallback) == fallback));
		TestContext.assertTrue((map.remove(k3) == 0L));
		TestContext.assertTrue(map.removeKey(k2));
		TestContext.assertFalse(map.removeKey(kAbsent));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k4));
		TestContext.assertTrue((map.put(k1, v1) == 0L));
		TestContext.assertTrue(map.removeAllKeys(new int[] { k1 }));
		final FastIntSet remSet = new FastIntSet(new int[] { k4 });
		TestContext.assertTrue(map.putIfAbsent(k2, v2));
		TestContext.assertTrue(map.retainAllKeys(remSet));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeAllKeys(remSet));
		TestContext.assertEquals(0, map.size());
	}
	private void checkIntLongMapChurn() {
		final FastIntLongMap map = new FastIntLongMap(16);
		for(int round = 0; round < 256; ++round) {
			for(int i = 0; i < 8; ++i) {
				final int key = (round * 13 + i);
				final long val = (round * 7L + i);
				TestContext.assertTrue(map.putIfAbsent(key, val));
			}
			for(int i = 0; i < 8; ++i) {
				final int key = (round * 13 + i);
				TestContext.assertTrue(map.removeKey(key));
			}
			TestContext.assertFalse(map.containsKey((round * 13 + 31)));
		}
		TestContext.assertEquals(0, map.size());
		final int keep = 987654321;
		for(int i = 0; i < 50; ++i) {
			map.put(keep, 11L);
		}
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeKey(keep));
		TestContext.assertTrue(map.putIfAbsent(7, 11L));
		TestContext.assertTrue(map.putIfAbsent(9, -22L));
		final FastIntIterator it = (FastIntIterator) map.keyIterator();
		TestContext.assertTrue(it.hasNext());
		final int returned = it.next();
		map.ensureCapacity(128);
		final int sizeBeforeRemove = map.size();
		it.remove();
		TestContext.assertFalse(map.containsKey(returned));
		TestContext.assertEquals(sizeBeforeRemove - 1, map.size());
		map.trimToSize();
		TestContext.assertEquals(1, map.size());
	}
	private void checkIntLongMapEmptyFastPaths() {
		final long fallback = 99L;
		final int[] emptyKeys = new int[0];
		final long[] emptyVals = new long[0];
		final FastIntSet emptySet = new FastIntSet();
		final FastIntLongMap emptySource = new FastIntLongMap();
		final FastIntLongMap map = new FastIntLongMap(16);
		TestContext.assertTrue((map.get(7) == 0L));
		TestContext.assertTrue((map.get(7, fallback) == fallback));
		TestContext.assertFalse(map.containsKey(7));
		TestContext.assertFalse(map.containsValue(11L));
		TestContext.assertTrue((map.remove(7) == 0L));
		TestContext.assertTrue((map.remove(7, fallback) == fallback));
		TestContext.assertFalse(map.removeKey(7));
		TestContext.assertFalse(map.removeEntry(7, 11L));
		TestContext.assertFalse(map.removeAllKeys((int[]) null));
		TestContext.assertFalse(map.removeAllKeys(emptyKeys));
		TestContext.assertFalse(map.removeAllKeys((FastIntSet) null));
		TestContext.assertFalse(map.removeAllKeys(emptySet));
		TestContext.assertFalse(map.retainAllKeys((FastIntSet) null));
		TestContext.assertFalse(map.retainAllKeys(emptySet));
		TestContext.assertFalse(map.putAll((FastIntLongMap) null));
		TestContext.assertFalse(map.putAll(emptySource));
		TestContext.assertFalse(map.putAll(emptyKeys, emptyVals));
		map.clear();
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertTrue(map.keySet().isEmpty());
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		TestContext.assertTrue(map.putIfAbsent(1, 11L));
		TestContext.assertTrue(map.putIfAbsent(Integer.MAX_VALUE, -22L));
		TestContext.assertTrue(map.removeKey(1));
		TestContext.assertTrue(map.removeKey(Integer.MAX_VALUE));
		TestContext.assertEquals(0, map.size());
		TestContext.assertFalse(map.containsKey(1));
		TestContext.assertFalse(map.containsValue(11L));
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		final FastIntLongMap shared = (FastIntLongMap) map.shared();
		final FastIntLongMap unmodifiable = (FastIntLongMap) map.unmodifiable();
		TestContext.assertTrue((shared.get(7, fallback) == fallback));
		TestContext.assertTrue((unmodifiable.get(7, fallback) == fallback));
		TestContext.assertFalse(shared.containsKey(7));
		TestContext.assertFalse(unmodifiable.containsKey(7));
		TestContext.assertEquals(0, shared.keys().length);
		TestContext.assertEquals(0, unmodifiable.keys().length);
		TestContext.assertEquals("{}", shared.toString());
		TestContext.assertEquals("{}", unmodifiable.toString());
		TestContext.assertFalse(shared.keyIterator().hasNext());
		TestContext.assertFalse(unmodifiable.valueIterator().hasNext());
		shared.clear();
		TestContext.assertTrue(shared.putIfAbsent(7, 11L));
		TestContext.assertTrue(unmodifiable.containsKey(7));
	}
	private void checkIntLongMapViews() {
		final FastIntLongMap source = new FastIntLongMap();
		source.put(Integer.MIN_VALUE, 11L);
		source.put(1, -22L);
		final FastIntLongMap shared = (FastIntLongMap) source.shared();
		final FastIntLongMap unmodifiable = (FastIntLongMap) source.unmodifiable();
		final FastIntLongMap sharedUnmod = (FastIntLongMap) shared.unmodifiable();
		TestContext.assertTrue(source.equals(shared));
		TestContext.assertTrue(shared.equals(source));
		TestContext.assertTrue(source.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(source));
		TestContext.assertTrue(shared.equals(sharedUnmod));
		TestContext.assertTrue(sharedUnmod.equals(shared));
		TestContext.assertEquals(source.hashCode(), shared.hashCode());
		TestContext.assertEquals(source.hashCode(), unmodifiable.hashCode());
		TestContext.assertEquals(source.hashCode(), sharedUnmod.hashCode());
		final FastIntIterator kit = (FastIntIterator) shared.keyIterator();
		boolean badRemove = false;
		try { kit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		int kCount = 0;
		while(kit.hasNext()) { kit.next(); ++kCount; }
		TestContext.assertEquals(2, kCount);
		boolean noMore = false;
		try { kit.next(); } catch(final NoSuchElementException ex) { noMore = true; }
		TestContext.assertTrue(noMore);
		final FastLongIterator vit = (FastLongIterator) shared.valueIterator();
		TestContext.assertTrue(vit.hasNext());
		vit.next();
		shared.ensureCapacity(64);
		vit.remove();
		TestContext.assertEquals(1, unmodifiable.size());
		TestContext.assertEquals(1, sharedUnmod.size());
		badRemove = false;
		try { vit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		final FastIntIterator ukit = (FastIntIterator) unmodifiable.keyIterator();
		ukit.next();
		int rejected = 0;
		try { ukit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		final FastLongIterator uvit = (FastLongIterator) sharedUnmod.valueIterator();
		uvit.next();
		try { uvit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.put(7, 11L); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putIfAbsent(7, 11L); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(new int[] { 7 }, new long[] { 11L }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(source); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Integer.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Integer.MIN_VALUE, 99L); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeKey(Integer.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeEntry(Integer.MIN_VALUE, 11L); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new int[] { Integer.MIN_VALUE }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new FastIntSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.retainAllKeys(new FastIntSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.clear(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.reset(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.trimToSize(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.shared(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		TestContext.assertEquals(18, rejected);
	}
	private void checkIntShortMapPutGetRemove() {
		final int k1 = Integer.MIN_VALUE;
		final int k2 = 0;
		final int k3 = 1;
		final int k4 = Integer.MAX_VALUE;
		final int kAbsent = 424242;
		final short v1 = (short) 11;
		final short v2 = (short) -22;
		final short v3 = (short) 0;
		final short v4 = (short) 333;
		final short fallback = (short) 99;
		final short wrongVal = (short) 555;
		final FastIntShortMap map = new FastIntShortMap();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue((map.get(k1) == (short) 0));
		TestContext.assertTrue((map.get(k1, fallback) == fallback));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((map.put(k1, v1) == (short) 0));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		TestContext.assertTrue(map.containsValue(v1));
		TestContext.assertTrue((map.get(k1) == (short) 11));
		TestContext.assertTrue((map.put(k1, v2) == (short) 11));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue((map.get(k1) == (short) -22));
		TestContext.assertFalse(map.putIfAbsent(k1, v1));
		TestContext.assertTrue((map.get(k1) == (short) -22));
		TestContext.assertTrue(map.putIfAbsent(k3, v3));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue((map.get(k3, fallback) == (short) 0));
		TestContext.assertFalse(map.containsValue((short) 555));
		final int[] bulkKeys = new int[] { k2, k4 };
		final short[] bulkVals = new short[] { v2, v4 };
		TestContext.assertTrue(map.putAll(bulkKeys, bulkVals));
		TestContext.assertEquals(4, map.size());
		TestContext.assertFalse(map.putAll(bulkKeys, bulkVals));
		TestContext.assertFalse(map.putAll((int[]) null, (short[]) null));
		boolean threw = false;
		try {
			map.putAll(new int[] { k1 }, bulkVals);
		}
		catch(final IllegalArgumentException ex) {
			threw = true;
		}
		TestContext.assertTrue(threw);
		final FastIntShortMap copy = new FastIntShortMap(map);
		TestContext.assertTrue(map.equals(copy));
		TestContext.assertTrue(copy.equals(map));
		TestContext.assertEquals(map.hashCode(), copy.hashCode());
		TestContext.assertFalse(map.putAll(copy));
		TestContext.assertFalse(map.putAll(map));
		final FastIntShortMap fromArrays = new FastIntShortMap(bulkKeys, bulkVals);
		TestContext.assertEquals(2, fromArrays.size());
		TestContext.assertTrue(fromArrays.containsKey(k2));
		TestContext.assertTrue(fromArrays.containsKey(k4));
		TestContext.assertEquals(4, map.keys().length);
		TestContext.assertEquals(4, map.values().length);
		final FastIntSet ks = map.keySet();
		TestContext.assertEquals(4, ks.size());
		TestContext.assertTrue(ks.contains(k1));
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(map.toString().indexOf('=') >= 0);
		try {
			final FastIntShortMap cloned = (FastIntShortMap) map.clone();
			TestContext.assertTrue(map.equals(cloned));
			cloned.put(kAbsent, v1);
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException ex) {
			TestContext.assertTrue(false);
		}
		TestContext.assertFalse(map.removeEntry(k1, wrongVal));
		TestContext.assertTrue(map.removeEntry(k1, v2));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((map.remove(kAbsent, fallback) == fallback));
		TestContext.assertTrue((map.remove(k3) == (short) 0));
		TestContext.assertTrue(map.removeKey(k2));
		TestContext.assertFalse(map.removeKey(kAbsent));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k4));
		TestContext.assertTrue((map.put(k1, v1) == (short) 0));
		TestContext.assertTrue(map.removeAllKeys(new int[] { k1 }));
		final FastIntSet remSet = new FastIntSet(new int[] { k4 });
		TestContext.assertTrue(map.putIfAbsent(k2, v2));
		TestContext.assertTrue(map.retainAllKeys(remSet));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeAllKeys(remSet));
		TestContext.assertEquals(0, map.size());
	}
	private void checkIntShortMapChurn() {
		final FastIntShortMap map = new FastIntShortMap(16);
		for(int round = 0; round < 256; ++round) {
			for(int i = 0; i < 8; ++i) {
				final int key = (round * 13 + i);
				final short val = ((short) (round * 7 + i));
				TestContext.assertTrue(map.putIfAbsent(key, val));
			}
			for(int i = 0; i < 8; ++i) {
				final int key = (round * 13 + i);
				TestContext.assertTrue(map.removeKey(key));
			}
			TestContext.assertFalse(map.containsKey((round * 13 + 31)));
		}
		TestContext.assertEquals(0, map.size());
		final int keep = 987654321;
		for(int i = 0; i < 50; ++i) {
			map.put(keep, (short) 11);
		}
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeKey(keep));
		TestContext.assertTrue(map.putIfAbsent(7, (short) 11));
		TestContext.assertTrue(map.putIfAbsent(9, (short) -22));
		final FastIntIterator it = (FastIntIterator) map.keyIterator();
		TestContext.assertTrue(it.hasNext());
		final int returned = it.next();
		map.ensureCapacity(128);
		final int sizeBeforeRemove = map.size();
		it.remove();
		TestContext.assertFalse(map.containsKey(returned));
		TestContext.assertEquals(sizeBeforeRemove - 1, map.size());
		map.trimToSize();
		TestContext.assertEquals(1, map.size());
	}
	private void checkIntShortMapEmptyFastPaths() {
		final short fallback = (short) 99;
		final int[] emptyKeys = new int[0];
		final short[] emptyVals = new short[0];
		final FastIntSet emptySet = new FastIntSet();
		final FastIntShortMap emptySource = new FastIntShortMap();
		final FastIntShortMap map = new FastIntShortMap(16);
		TestContext.assertTrue((map.get(7) == (short) 0));
		TestContext.assertTrue((map.get(7, fallback) == fallback));
		TestContext.assertFalse(map.containsKey(7));
		TestContext.assertFalse(map.containsValue((short) 11));
		TestContext.assertTrue((map.remove(7) == (short) 0));
		TestContext.assertTrue((map.remove(7, fallback) == fallback));
		TestContext.assertFalse(map.removeKey(7));
		TestContext.assertFalse(map.removeEntry(7, (short) 11));
		TestContext.assertFalse(map.removeAllKeys((int[]) null));
		TestContext.assertFalse(map.removeAllKeys(emptyKeys));
		TestContext.assertFalse(map.removeAllKeys((FastIntSet) null));
		TestContext.assertFalse(map.removeAllKeys(emptySet));
		TestContext.assertFalse(map.retainAllKeys((FastIntSet) null));
		TestContext.assertFalse(map.retainAllKeys(emptySet));
		TestContext.assertFalse(map.putAll((FastIntShortMap) null));
		TestContext.assertFalse(map.putAll(emptySource));
		TestContext.assertFalse(map.putAll(emptyKeys, emptyVals));
		map.clear();
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertTrue(map.keySet().isEmpty());
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		TestContext.assertTrue(map.putIfAbsent(1, (short) 11));
		TestContext.assertTrue(map.putIfAbsent(Integer.MAX_VALUE, (short) -22));
		TestContext.assertTrue(map.removeKey(1));
		TestContext.assertTrue(map.removeKey(Integer.MAX_VALUE));
		TestContext.assertEquals(0, map.size());
		TestContext.assertFalse(map.containsKey(1));
		TestContext.assertFalse(map.containsValue((short) 11));
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		final FastIntShortMap shared = (FastIntShortMap) map.shared();
		final FastIntShortMap unmodifiable = (FastIntShortMap) map.unmodifiable();
		TestContext.assertTrue((shared.get(7, fallback) == fallback));
		TestContext.assertTrue((unmodifiable.get(7, fallback) == fallback));
		TestContext.assertFalse(shared.containsKey(7));
		TestContext.assertFalse(unmodifiable.containsKey(7));
		TestContext.assertEquals(0, shared.keys().length);
		TestContext.assertEquals(0, unmodifiable.keys().length);
		TestContext.assertEquals("{}", shared.toString());
		TestContext.assertEquals("{}", unmodifiable.toString());
		TestContext.assertFalse(shared.keyIterator().hasNext());
		TestContext.assertFalse(unmodifiable.valueIterator().hasNext());
		shared.clear();
		TestContext.assertTrue(shared.putIfAbsent(7, (short) 11));
		TestContext.assertTrue(unmodifiable.containsKey(7));
	}
	private void checkIntShortMapViews() {
		final FastIntShortMap source = new FastIntShortMap();
		source.put(Integer.MIN_VALUE, (short) 11);
		source.put(1, (short) -22);
		final FastIntShortMap shared = (FastIntShortMap) source.shared();
		final FastIntShortMap unmodifiable = (FastIntShortMap) source.unmodifiable();
		final FastIntShortMap sharedUnmod = (FastIntShortMap) shared.unmodifiable();
		TestContext.assertTrue(source.equals(shared));
		TestContext.assertTrue(shared.equals(source));
		TestContext.assertTrue(source.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(source));
		TestContext.assertTrue(shared.equals(sharedUnmod));
		TestContext.assertTrue(sharedUnmod.equals(shared));
		TestContext.assertEquals(source.hashCode(), shared.hashCode());
		TestContext.assertEquals(source.hashCode(), unmodifiable.hashCode());
		TestContext.assertEquals(source.hashCode(), sharedUnmod.hashCode());
		final FastIntIterator kit = (FastIntIterator) shared.keyIterator();
		boolean badRemove = false;
		try { kit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		int kCount = 0;
		while(kit.hasNext()) { kit.next(); ++kCount; }
		TestContext.assertEquals(2, kCount);
		boolean noMore = false;
		try { kit.next(); } catch(final NoSuchElementException ex) { noMore = true; }
		TestContext.assertTrue(noMore);
		final FastShortIterator vit = (FastShortIterator) shared.valueIterator();
		TestContext.assertTrue(vit.hasNext());
		vit.next();
		shared.ensureCapacity(64);
		vit.remove();
		TestContext.assertEquals(1, unmodifiable.size());
		TestContext.assertEquals(1, sharedUnmod.size());
		badRemove = false;
		try { vit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		final FastIntIterator ukit = (FastIntIterator) unmodifiable.keyIterator();
		ukit.next();
		int rejected = 0;
		try { ukit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		final FastShortIterator uvit = (FastShortIterator) sharedUnmod.valueIterator();
		uvit.next();
		try { uvit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.put(7, (short) 11); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putIfAbsent(7, (short) 11); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(new int[] { 7 }, new short[] { (short) 11 }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(source); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Integer.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Integer.MIN_VALUE, (short) 99); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeKey(Integer.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeEntry(Integer.MIN_VALUE, (short) 11); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new int[] { Integer.MIN_VALUE }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new FastIntSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.retainAllKeys(new FastIntSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.clear(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.reset(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.trimToSize(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.shared(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		TestContext.assertEquals(18, rejected);
	}
	private void checkLongBooleanMapPutGetRemove() {
		final long k1 = Long.MIN_VALUE;
		final long k2 = 0L;
		final long k3 = 1L;
		final long k4 = 0x100000001L;
		final long kAbsent = 424242424242L;
		final boolean v1 = true;
		final boolean v2 = false;
		final boolean v3 = true;
		final boolean v4 = false;
		final boolean fallback = true;
		final boolean wrongVal = true;
		final FastLongBooleanMap map = new FastLongBooleanMap();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue((map.get(k1) == false));
		TestContext.assertTrue((map.get(k1, fallback) == fallback));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((map.put(k1, v1) == false));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		TestContext.assertTrue(map.containsValue(v1));
		TestContext.assertTrue((map.get(k1) == true));
		TestContext.assertTrue((map.put(k1, v2) == true));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue((map.get(k1) == false));
		TestContext.assertFalse(map.putIfAbsent(k1, v1));
		TestContext.assertTrue((map.get(k1) == false));
		TestContext.assertTrue(map.putIfAbsent(k3, v3));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue((map.get(k3, fallback) == true));
		final long[] bulkKeys = new long[] { k2, k4 };
		final boolean[] bulkVals = new boolean[] { v2, v4 };
		TestContext.assertTrue(map.putAll(bulkKeys, bulkVals));
		TestContext.assertEquals(4, map.size());
		TestContext.assertFalse(map.putAll(bulkKeys, bulkVals));
		TestContext.assertFalse(map.putAll((long[]) null, (boolean[]) null));
		boolean threw = false;
		try {
			map.putAll(new long[] { k1 }, bulkVals);
		}
		catch(final IllegalArgumentException ex) {
			threw = true;
		}
		TestContext.assertTrue(threw);
		final FastLongBooleanMap copy = new FastLongBooleanMap(map);
		TestContext.assertTrue(map.equals(copy));
		TestContext.assertTrue(copy.equals(map));
		TestContext.assertEquals(map.hashCode(), copy.hashCode());
		TestContext.assertFalse(map.putAll(copy));
		TestContext.assertFalse(map.putAll(map));
		final FastLongBooleanMap fromArrays = new FastLongBooleanMap(bulkKeys, bulkVals);
		TestContext.assertEquals(2, fromArrays.size());
		TestContext.assertTrue(fromArrays.containsKey(k2));
		TestContext.assertTrue(fromArrays.containsKey(k4));
		TestContext.assertEquals(4, map.keys().length);
		TestContext.assertEquals(4, map.values().length);
		final FastLongSet ks = map.keySet();
		TestContext.assertEquals(4, ks.size());
		TestContext.assertTrue(ks.contains(k1));
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(map.toString().indexOf('=') >= 0);
		try {
			final FastLongBooleanMap cloned = (FastLongBooleanMap) map.clone();
			TestContext.assertTrue(map.equals(cloned));
			cloned.put(kAbsent, v1);
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException ex) {
			TestContext.assertTrue(false);
		}
		TestContext.assertFalse(map.removeEntry(k1, wrongVal));
		TestContext.assertTrue(map.removeEntry(k1, v2));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((map.remove(kAbsent, fallback) == fallback));
		TestContext.assertTrue((map.remove(k3) == true));
		TestContext.assertTrue(map.removeKey(k2));
		TestContext.assertFalse(map.removeKey(kAbsent));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k4));
		TestContext.assertTrue((map.put(k1, v1) == false));
		TestContext.assertTrue(map.removeAllKeys(new long[] { k1 }));
		final FastLongSet remSet = new FastLongSet(new long[] { k4 });
		TestContext.assertTrue(map.putIfAbsent(k2, v2));
		TestContext.assertTrue(map.retainAllKeys(remSet));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeAllKeys(remSet));
		TestContext.assertEquals(0, map.size());
	}
	private void checkLongBooleanMapChurn() {
		final FastLongBooleanMap map = new FastLongBooleanMap(16);
		for(int round = 0; round < 256; ++round) {
			for(int i = 0; i < 8; ++i) {
				final long key = (round * 13L + i);
				final boolean val = ((i & 1) != 0);
				TestContext.assertTrue(map.putIfAbsent(key, val));
			}
			for(int i = 0; i < 8; ++i) {
				final long key = (round * 13L + i);
				TestContext.assertTrue(map.removeKey(key));
			}
			TestContext.assertFalse(map.containsKey((round * 13L + 31L)));
		}
		TestContext.assertEquals(0, map.size());
		final long keep = 9876543210123L;
		for(int i = 0; i < 50; ++i) {
			map.put(keep, true);
		}
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeKey(keep));
		TestContext.assertTrue(map.putIfAbsent(7L, true));
		TestContext.assertTrue(map.putIfAbsent(9L, false));
		final FastLongIterator it = (FastLongIterator) map.keyIterator();
		TestContext.assertTrue(it.hasNext());
		final long returned = it.next();
		map.ensureCapacity(128);
		final int sizeBeforeRemove = map.size();
		it.remove();
		TestContext.assertFalse(map.containsKey(returned));
		TestContext.assertEquals(sizeBeforeRemove - 1, map.size());
		map.trimToSize();
		TestContext.assertEquals(1, map.size());
	}
	private void checkLongBooleanMapEmptyFastPaths() {
		final boolean fallback = true;
		final long[] emptyKeys = new long[0];
		final boolean[] emptyVals = new boolean[0];
		final FastLongSet emptySet = new FastLongSet();
		final FastLongBooleanMap emptySource = new FastLongBooleanMap();
		final FastLongBooleanMap map = new FastLongBooleanMap(16);
		TestContext.assertTrue((map.get(7L) == false));
		TestContext.assertTrue((map.get(7L, fallback) == fallback));
		TestContext.assertFalse(map.containsKey(7L));
		TestContext.assertFalse(map.containsValue(true));
		TestContext.assertTrue((map.remove(7L) == false));
		TestContext.assertTrue((map.remove(7L, fallback) == fallback));
		TestContext.assertFalse(map.removeKey(7L));
		TestContext.assertFalse(map.removeEntry(7L, true));
		TestContext.assertFalse(map.removeAllKeys((long[]) null));
		TestContext.assertFalse(map.removeAllKeys(emptyKeys));
		TestContext.assertFalse(map.removeAllKeys((FastLongSet) null));
		TestContext.assertFalse(map.removeAllKeys(emptySet));
		TestContext.assertFalse(map.retainAllKeys((FastLongSet) null));
		TestContext.assertFalse(map.retainAllKeys(emptySet));
		TestContext.assertFalse(map.putAll((FastLongBooleanMap) null));
		TestContext.assertFalse(map.putAll(emptySource));
		TestContext.assertFalse(map.putAll(emptyKeys, emptyVals));
		map.clear();
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertTrue(map.keySet().isEmpty());
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		TestContext.assertTrue(map.putIfAbsent(1L, true));
		TestContext.assertTrue(map.putIfAbsent(0x100000001L, false));
		TestContext.assertTrue(map.removeKey(1L));
		TestContext.assertTrue(map.removeKey(0x100000001L));
		TestContext.assertEquals(0, map.size());
		TestContext.assertFalse(map.containsKey(1L));
		TestContext.assertFalse(map.containsValue(true));
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		final FastLongBooleanMap shared = (FastLongBooleanMap) map.shared();
		final FastLongBooleanMap unmodifiable = (FastLongBooleanMap) map.unmodifiable();
		TestContext.assertTrue((shared.get(7L, fallback) == fallback));
		TestContext.assertTrue((unmodifiable.get(7L, fallback) == fallback));
		TestContext.assertFalse(shared.containsKey(7L));
		TestContext.assertFalse(unmodifiable.containsKey(7L));
		TestContext.assertEquals(0, shared.keys().length);
		TestContext.assertEquals(0, unmodifiable.keys().length);
		TestContext.assertEquals("{}", shared.toString());
		TestContext.assertEquals("{}", unmodifiable.toString());
		TestContext.assertFalse(shared.keyIterator().hasNext());
		TestContext.assertFalse(unmodifiable.valueIterator().hasNext());
		shared.clear();
		TestContext.assertTrue(shared.putIfAbsent(7L, true));
		TestContext.assertTrue(unmodifiable.containsKey(7L));
	}
	private void checkLongBooleanMapViews() {
		final FastLongBooleanMap source = new FastLongBooleanMap();
		source.put(Long.MIN_VALUE, true);
		source.put(1L, false);
		final FastLongBooleanMap shared = (FastLongBooleanMap) source.shared();
		final FastLongBooleanMap unmodifiable = (FastLongBooleanMap) source.unmodifiable();
		final FastLongBooleanMap sharedUnmod = (FastLongBooleanMap) shared.unmodifiable();
		TestContext.assertTrue(source.equals(shared));
		TestContext.assertTrue(shared.equals(source));
		TestContext.assertTrue(source.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(source));
		TestContext.assertTrue(shared.equals(sharedUnmod));
		TestContext.assertTrue(sharedUnmod.equals(shared));
		TestContext.assertEquals(source.hashCode(), shared.hashCode());
		TestContext.assertEquals(source.hashCode(), unmodifiable.hashCode());
		TestContext.assertEquals(source.hashCode(), sharedUnmod.hashCode());
		final FastLongIterator kit = (FastLongIterator) shared.keyIterator();
		boolean badRemove = false;
		try { kit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		int kCount = 0;
		while(kit.hasNext()) { kit.next(); ++kCount; }
		TestContext.assertEquals(2, kCount);
		boolean noMore = false;
		try { kit.next(); } catch(final NoSuchElementException ex) { noMore = true; }
		TestContext.assertTrue(noMore);
		final FastBooleanIterator vit = (FastBooleanIterator) shared.valueIterator();
		TestContext.assertTrue(vit.hasNext());
		vit.next();
		shared.ensureCapacity(64);
		vit.remove();
		TestContext.assertEquals(1, unmodifiable.size());
		TestContext.assertEquals(1, sharedUnmod.size());
		badRemove = false;
		try { vit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		final FastLongIterator ukit = (FastLongIterator) unmodifiable.keyIterator();
		ukit.next();
		int rejected = 0;
		try { ukit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		final FastBooleanIterator uvit = (FastBooleanIterator) sharedUnmod.valueIterator();
		uvit.next();
		try { uvit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.put(7L, true); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putIfAbsent(7L, true); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(new long[] { 7L }, new boolean[] { true }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(source); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Long.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Long.MIN_VALUE, true); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeKey(Long.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeEntry(Long.MIN_VALUE, true); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new long[] { Long.MIN_VALUE }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new FastLongSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.retainAllKeys(new FastLongSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.clear(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.reset(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.trimToSize(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.shared(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		TestContext.assertEquals(18, rejected);
	}
	private void checkLongByteMapPutGetRemove() {
		final long k1 = Long.MIN_VALUE;
		final long k2 = 0L;
		final long k3 = 1L;
		final long k4 = 0x100000001L;
		final long kAbsent = 424242424242L;
		final byte v1 = (byte) 11;
		final byte v2 = (byte) -22;
		final byte v3 = (byte) 0;
		final byte v4 = (byte) 127;
		final byte fallback = (byte) 99;
		final byte wrongVal = (byte) 55;
		final FastLongByteMap map = new FastLongByteMap();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue((map.get(k1) == (byte) 0));
		TestContext.assertTrue((map.get(k1, fallback) == fallback));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((map.put(k1, v1) == (byte) 0));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		TestContext.assertTrue(map.containsValue(v1));
		TestContext.assertTrue((map.get(k1) == (byte) 11));
		TestContext.assertTrue((map.put(k1, v2) == (byte) 11));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue((map.get(k1) == (byte) -22));
		TestContext.assertFalse(map.putIfAbsent(k1, v1));
		TestContext.assertTrue((map.get(k1) == (byte) -22));
		TestContext.assertTrue(map.putIfAbsent(k3, v3));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue((map.get(k3, fallback) == (byte) 0));
		TestContext.assertFalse(map.containsValue((byte) 55));
		final long[] bulkKeys = new long[] { k2, k4 };
		final byte[] bulkVals = new byte[] { v2, v4 };
		TestContext.assertTrue(map.putAll(bulkKeys, bulkVals));
		TestContext.assertEquals(4, map.size());
		TestContext.assertFalse(map.putAll(bulkKeys, bulkVals));
		TestContext.assertFalse(map.putAll((long[]) null, (byte[]) null));
		boolean threw = false;
		try {
			map.putAll(new long[] { k1 }, bulkVals);
		}
		catch(final IllegalArgumentException ex) {
			threw = true;
		}
		TestContext.assertTrue(threw);
		final FastLongByteMap copy = new FastLongByteMap(map);
		TestContext.assertTrue(map.equals(copy));
		TestContext.assertTrue(copy.equals(map));
		TestContext.assertEquals(map.hashCode(), copy.hashCode());
		TestContext.assertFalse(map.putAll(copy));
		TestContext.assertFalse(map.putAll(map));
		final FastLongByteMap fromArrays = new FastLongByteMap(bulkKeys, bulkVals);
		TestContext.assertEquals(2, fromArrays.size());
		TestContext.assertTrue(fromArrays.containsKey(k2));
		TestContext.assertTrue(fromArrays.containsKey(k4));
		TestContext.assertEquals(4, map.keys().length);
		TestContext.assertEquals(4, map.values().length);
		final FastLongSet ks = map.keySet();
		TestContext.assertEquals(4, ks.size());
		TestContext.assertTrue(ks.contains(k1));
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(map.toString().indexOf('=') >= 0);
		try {
			final FastLongByteMap cloned = (FastLongByteMap) map.clone();
			TestContext.assertTrue(map.equals(cloned));
			cloned.put(kAbsent, v1);
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException ex) {
			TestContext.assertTrue(false);
		}
		TestContext.assertFalse(map.removeEntry(k1, wrongVal));
		TestContext.assertTrue(map.removeEntry(k1, v2));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((map.remove(kAbsent, fallback) == fallback));
		TestContext.assertTrue((map.remove(k3) == (byte) 0));
		TestContext.assertTrue(map.removeKey(k2));
		TestContext.assertFalse(map.removeKey(kAbsent));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k4));
		TestContext.assertTrue((map.put(k1, v1) == (byte) 0));
		TestContext.assertTrue(map.removeAllKeys(new long[] { k1 }));
		final FastLongSet remSet = new FastLongSet(new long[] { k4 });
		TestContext.assertTrue(map.putIfAbsent(k2, v2));
		TestContext.assertTrue(map.retainAllKeys(remSet));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeAllKeys(remSet));
		TestContext.assertEquals(0, map.size());
	}
	private void checkLongByteMapChurn() {
		final FastLongByteMap map = new FastLongByteMap(16);
		for(int round = 0; round < 256; ++round) {
			for(int i = 0; i < 8; ++i) {
				final long key = (round * 13L + i);
				final byte val = ((byte) (round * 7 + i));
				TestContext.assertTrue(map.putIfAbsent(key, val));
			}
			for(int i = 0; i < 8; ++i) {
				final long key = (round * 13L + i);
				TestContext.assertTrue(map.removeKey(key));
			}
			TestContext.assertFalse(map.containsKey((round * 13L + 31L)));
		}
		TestContext.assertEquals(0, map.size());
		final long keep = 9876543210123L;
		for(int i = 0; i < 50; ++i) {
			map.put(keep, (byte) 11);
		}
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeKey(keep));
		TestContext.assertTrue(map.putIfAbsent(7L, (byte) 11));
		TestContext.assertTrue(map.putIfAbsent(9L, (byte) -22));
		final FastLongIterator it = (FastLongIterator) map.keyIterator();
		TestContext.assertTrue(it.hasNext());
		final long returned = it.next();
		map.ensureCapacity(128);
		final int sizeBeforeRemove = map.size();
		it.remove();
		TestContext.assertFalse(map.containsKey(returned));
		TestContext.assertEquals(sizeBeforeRemove - 1, map.size());
		map.trimToSize();
		TestContext.assertEquals(1, map.size());
	}
	private void checkLongByteMapEmptyFastPaths() {
		final byte fallback = (byte) 99;
		final long[] emptyKeys = new long[0];
		final byte[] emptyVals = new byte[0];
		final FastLongSet emptySet = new FastLongSet();
		final FastLongByteMap emptySource = new FastLongByteMap();
		final FastLongByteMap map = new FastLongByteMap(16);
		TestContext.assertTrue((map.get(7L) == (byte) 0));
		TestContext.assertTrue((map.get(7L, fallback) == fallback));
		TestContext.assertFalse(map.containsKey(7L));
		TestContext.assertFalse(map.containsValue((byte) 11));
		TestContext.assertTrue((map.remove(7L) == (byte) 0));
		TestContext.assertTrue((map.remove(7L, fallback) == fallback));
		TestContext.assertFalse(map.removeKey(7L));
		TestContext.assertFalse(map.removeEntry(7L, (byte) 11));
		TestContext.assertFalse(map.removeAllKeys((long[]) null));
		TestContext.assertFalse(map.removeAllKeys(emptyKeys));
		TestContext.assertFalse(map.removeAllKeys((FastLongSet) null));
		TestContext.assertFalse(map.removeAllKeys(emptySet));
		TestContext.assertFalse(map.retainAllKeys((FastLongSet) null));
		TestContext.assertFalse(map.retainAllKeys(emptySet));
		TestContext.assertFalse(map.putAll((FastLongByteMap) null));
		TestContext.assertFalse(map.putAll(emptySource));
		TestContext.assertFalse(map.putAll(emptyKeys, emptyVals));
		map.clear();
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertTrue(map.keySet().isEmpty());
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		TestContext.assertTrue(map.putIfAbsent(1L, (byte) 11));
		TestContext.assertTrue(map.putIfAbsent(0x100000001L, (byte) -22));
		TestContext.assertTrue(map.removeKey(1L));
		TestContext.assertTrue(map.removeKey(0x100000001L));
		TestContext.assertEquals(0, map.size());
		TestContext.assertFalse(map.containsKey(1L));
		TestContext.assertFalse(map.containsValue((byte) 11));
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		final FastLongByteMap shared = (FastLongByteMap) map.shared();
		final FastLongByteMap unmodifiable = (FastLongByteMap) map.unmodifiable();
		TestContext.assertTrue((shared.get(7L, fallback) == fallback));
		TestContext.assertTrue((unmodifiable.get(7L, fallback) == fallback));
		TestContext.assertFalse(shared.containsKey(7L));
		TestContext.assertFalse(unmodifiable.containsKey(7L));
		TestContext.assertEquals(0, shared.keys().length);
		TestContext.assertEquals(0, unmodifiable.keys().length);
		TestContext.assertEquals("{}", shared.toString());
		TestContext.assertEquals("{}", unmodifiable.toString());
		TestContext.assertFalse(shared.keyIterator().hasNext());
		TestContext.assertFalse(unmodifiable.valueIterator().hasNext());
		shared.clear();
		TestContext.assertTrue(shared.putIfAbsent(7L, (byte) 11));
		TestContext.assertTrue(unmodifiable.containsKey(7L));
	}
	private void checkLongByteMapViews() {
		final FastLongByteMap source = new FastLongByteMap();
		source.put(Long.MIN_VALUE, (byte) 11);
		source.put(1L, (byte) -22);
		final FastLongByteMap shared = (FastLongByteMap) source.shared();
		final FastLongByteMap unmodifiable = (FastLongByteMap) source.unmodifiable();
		final FastLongByteMap sharedUnmod = (FastLongByteMap) shared.unmodifiable();
		TestContext.assertTrue(source.equals(shared));
		TestContext.assertTrue(shared.equals(source));
		TestContext.assertTrue(source.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(source));
		TestContext.assertTrue(shared.equals(sharedUnmod));
		TestContext.assertTrue(sharedUnmod.equals(shared));
		TestContext.assertEquals(source.hashCode(), shared.hashCode());
		TestContext.assertEquals(source.hashCode(), unmodifiable.hashCode());
		TestContext.assertEquals(source.hashCode(), sharedUnmod.hashCode());
		final FastLongIterator kit = (FastLongIterator) shared.keyIterator();
		boolean badRemove = false;
		try { kit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		int kCount = 0;
		while(kit.hasNext()) { kit.next(); ++kCount; }
		TestContext.assertEquals(2, kCount);
		boolean noMore = false;
		try { kit.next(); } catch(final NoSuchElementException ex) { noMore = true; }
		TestContext.assertTrue(noMore);
		final FastByteIterator vit = (FastByteIterator) shared.valueIterator();
		TestContext.assertTrue(vit.hasNext());
		vit.next();
		shared.ensureCapacity(64);
		vit.remove();
		TestContext.assertEquals(1, unmodifiable.size());
		TestContext.assertEquals(1, sharedUnmod.size());
		badRemove = false;
		try { vit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		final FastLongIterator ukit = (FastLongIterator) unmodifiable.keyIterator();
		ukit.next();
		int rejected = 0;
		try { ukit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		final FastByteIterator uvit = (FastByteIterator) sharedUnmod.valueIterator();
		uvit.next();
		try { uvit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.put(7L, (byte) 11); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putIfAbsent(7L, (byte) 11); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(new long[] { 7L }, new byte[] { (byte) 11 }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(source); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Long.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Long.MIN_VALUE, (byte) 99); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeKey(Long.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeEntry(Long.MIN_VALUE, (byte) 11); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new long[] { Long.MIN_VALUE }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new FastLongSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.retainAllKeys(new FastLongSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.clear(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.reset(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.trimToSize(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.shared(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		TestContext.assertEquals(18, rejected);
	}
	private void checkLongCharMapPutGetRemove() {
		final long k1 = Long.MIN_VALUE;
		final long k2 = 0L;
		final long k3 = 1L;
		final long k4 = 0x100000001L;
		final long kAbsent = 424242424242L;
		final char v1 = 'A';
		final char v2 = 'Z';
		final char v3 = '\0';
		final char v4 = 'm';
		final char fallback = '!';
		final char wrongVal = '~';
		final FastLongCharMap map = new FastLongCharMap();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue((map.get(k1) == '\0'));
		TestContext.assertTrue((map.get(k1, fallback) == fallback));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((map.put(k1, v1) == '\0'));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		TestContext.assertTrue(map.containsValue(v1));
		TestContext.assertTrue((map.get(k1) == 'A'));
		TestContext.assertTrue((map.put(k1, v2) == 'A'));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue((map.get(k1) == 'Z'));
		TestContext.assertFalse(map.putIfAbsent(k1, v1));
		TestContext.assertTrue((map.get(k1) == 'Z'));
		TestContext.assertTrue(map.putIfAbsent(k3, v3));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue((map.get(k3, fallback) == '\0'));
		TestContext.assertFalse(map.containsValue('~'));
		final long[] bulkKeys = new long[] { k2, k4 };
		final char[] bulkVals = new char[] { v2, v4 };
		TestContext.assertTrue(map.putAll(bulkKeys, bulkVals));
		TestContext.assertEquals(4, map.size());
		TestContext.assertFalse(map.putAll(bulkKeys, bulkVals));
		TestContext.assertFalse(map.putAll((long[]) null, (char[]) null));
		boolean threw = false;
		try {
			map.putAll(new long[] { k1 }, bulkVals);
		}
		catch(final IllegalArgumentException ex) {
			threw = true;
		}
		TestContext.assertTrue(threw);
		final FastLongCharMap copy = new FastLongCharMap(map);
		TestContext.assertTrue(map.equals(copy));
		TestContext.assertTrue(copy.equals(map));
		TestContext.assertEquals(map.hashCode(), copy.hashCode());
		TestContext.assertFalse(map.putAll(copy));
		TestContext.assertFalse(map.putAll(map));
		final FastLongCharMap fromArrays = new FastLongCharMap(bulkKeys, bulkVals);
		TestContext.assertEquals(2, fromArrays.size());
		TestContext.assertTrue(fromArrays.containsKey(k2));
		TestContext.assertTrue(fromArrays.containsKey(k4));
		TestContext.assertEquals(4, map.keys().length);
		TestContext.assertEquals(4, map.values().length);
		final FastLongSet ks = map.keySet();
		TestContext.assertEquals(4, ks.size());
		TestContext.assertTrue(ks.contains(k1));
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(map.toString().indexOf('=') >= 0);
		try {
			final FastLongCharMap cloned = (FastLongCharMap) map.clone();
			TestContext.assertTrue(map.equals(cloned));
			cloned.put(kAbsent, v1);
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException ex) {
			TestContext.assertTrue(false);
		}
		TestContext.assertFalse(map.removeEntry(k1, wrongVal));
		TestContext.assertTrue(map.removeEntry(k1, v2));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((map.remove(kAbsent, fallback) == fallback));
		TestContext.assertTrue((map.remove(k3) == '\0'));
		TestContext.assertTrue(map.removeKey(k2));
		TestContext.assertFalse(map.removeKey(kAbsent));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k4));
		TestContext.assertTrue((map.put(k1, v1) == '\0'));
		TestContext.assertTrue(map.removeAllKeys(new long[] { k1 }));
		final FastLongSet remSet = new FastLongSet(new long[] { k4 });
		TestContext.assertTrue(map.putIfAbsent(k2, v2));
		TestContext.assertTrue(map.retainAllKeys(remSet));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeAllKeys(remSet));
		TestContext.assertEquals(0, map.size());
	}
	private void checkLongCharMapChurn() {
		final FastLongCharMap map = new FastLongCharMap(16);
		for(int round = 0; round < 256; ++round) {
			for(int i = 0; i < 8; ++i) {
				final long key = (round * 13L + i);
				final char val = ((char) ('a' + ((round + i) % 26)));
				TestContext.assertTrue(map.putIfAbsent(key, val));
			}
			for(int i = 0; i < 8; ++i) {
				final long key = (round * 13L + i);
				TestContext.assertTrue(map.removeKey(key));
			}
			TestContext.assertFalse(map.containsKey((round * 13L + 31L)));
		}
		TestContext.assertEquals(0, map.size());
		final long keep = 9876543210123L;
		for(int i = 0; i < 50; ++i) {
			map.put(keep, 'A');
		}
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeKey(keep));
		TestContext.assertTrue(map.putIfAbsent(7L, 'A'));
		TestContext.assertTrue(map.putIfAbsent(9L, 'Z'));
		final FastLongIterator it = (FastLongIterator) map.keyIterator();
		TestContext.assertTrue(it.hasNext());
		final long returned = it.next();
		map.ensureCapacity(128);
		final int sizeBeforeRemove = map.size();
		it.remove();
		TestContext.assertFalse(map.containsKey(returned));
		TestContext.assertEquals(sizeBeforeRemove - 1, map.size());
		map.trimToSize();
		TestContext.assertEquals(1, map.size());
	}
	private void checkLongCharMapEmptyFastPaths() {
		final char fallback = '!';
		final long[] emptyKeys = new long[0];
		final char[] emptyVals = new char[0];
		final FastLongSet emptySet = new FastLongSet();
		final FastLongCharMap emptySource = new FastLongCharMap();
		final FastLongCharMap map = new FastLongCharMap(16);
		TestContext.assertTrue((map.get(7L) == '\0'));
		TestContext.assertTrue((map.get(7L, fallback) == fallback));
		TestContext.assertFalse(map.containsKey(7L));
		TestContext.assertFalse(map.containsValue('A'));
		TestContext.assertTrue((map.remove(7L) == '\0'));
		TestContext.assertTrue((map.remove(7L, fallback) == fallback));
		TestContext.assertFalse(map.removeKey(7L));
		TestContext.assertFalse(map.removeEntry(7L, 'A'));
		TestContext.assertFalse(map.removeAllKeys((long[]) null));
		TestContext.assertFalse(map.removeAllKeys(emptyKeys));
		TestContext.assertFalse(map.removeAllKeys((FastLongSet) null));
		TestContext.assertFalse(map.removeAllKeys(emptySet));
		TestContext.assertFalse(map.retainAllKeys((FastLongSet) null));
		TestContext.assertFalse(map.retainAllKeys(emptySet));
		TestContext.assertFalse(map.putAll((FastLongCharMap) null));
		TestContext.assertFalse(map.putAll(emptySource));
		TestContext.assertFalse(map.putAll(emptyKeys, emptyVals));
		map.clear();
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertTrue(map.keySet().isEmpty());
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		TestContext.assertTrue(map.putIfAbsent(1L, 'A'));
		TestContext.assertTrue(map.putIfAbsent(0x100000001L, 'Z'));
		TestContext.assertTrue(map.removeKey(1L));
		TestContext.assertTrue(map.removeKey(0x100000001L));
		TestContext.assertEquals(0, map.size());
		TestContext.assertFalse(map.containsKey(1L));
		TestContext.assertFalse(map.containsValue('A'));
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		final FastLongCharMap shared = (FastLongCharMap) map.shared();
		final FastLongCharMap unmodifiable = (FastLongCharMap) map.unmodifiable();
		TestContext.assertTrue((shared.get(7L, fallback) == fallback));
		TestContext.assertTrue((unmodifiable.get(7L, fallback) == fallback));
		TestContext.assertFalse(shared.containsKey(7L));
		TestContext.assertFalse(unmodifiable.containsKey(7L));
		TestContext.assertEquals(0, shared.keys().length);
		TestContext.assertEquals(0, unmodifiable.keys().length);
		TestContext.assertEquals("{}", shared.toString());
		TestContext.assertEquals("{}", unmodifiable.toString());
		TestContext.assertFalse(shared.keyIterator().hasNext());
		TestContext.assertFalse(unmodifiable.valueIterator().hasNext());
		shared.clear();
		TestContext.assertTrue(shared.putIfAbsent(7L, 'A'));
		TestContext.assertTrue(unmodifiable.containsKey(7L));
	}
	private void checkLongCharMapViews() {
		final FastLongCharMap source = new FastLongCharMap();
		source.put(Long.MIN_VALUE, 'A');
		source.put(1L, 'Z');
		final FastLongCharMap shared = (FastLongCharMap) source.shared();
		final FastLongCharMap unmodifiable = (FastLongCharMap) source.unmodifiable();
		final FastLongCharMap sharedUnmod = (FastLongCharMap) shared.unmodifiable();
		TestContext.assertTrue(source.equals(shared));
		TestContext.assertTrue(shared.equals(source));
		TestContext.assertTrue(source.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(source));
		TestContext.assertTrue(shared.equals(sharedUnmod));
		TestContext.assertTrue(sharedUnmod.equals(shared));
		TestContext.assertEquals(source.hashCode(), shared.hashCode());
		TestContext.assertEquals(source.hashCode(), unmodifiable.hashCode());
		TestContext.assertEquals(source.hashCode(), sharedUnmod.hashCode());
		final FastLongIterator kit = (FastLongIterator) shared.keyIterator();
		boolean badRemove = false;
		try { kit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		int kCount = 0;
		while(kit.hasNext()) { kit.next(); ++kCount; }
		TestContext.assertEquals(2, kCount);
		boolean noMore = false;
		try { kit.next(); } catch(final NoSuchElementException ex) { noMore = true; }
		TestContext.assertTrue(noMore);
		final FastCharIterator vit = (FastCharIterator) shared.valueIterator();
		TestContext.assertTrue(vit.hasNext());
		vit.next();
		shared.ensureCapacity(64);
		vit.remove();
		TestContext.assertEquals(1, unmodifiable.size());
		TestContext.assertEquals(1, sharedUnmod.size());
		badRemove = false;
		try { vit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		final FastLongIterator ukit = (FastLongIterator) unmodifiable.keyIterator();
		ukit.next();
		int rejected = 0;
		try { ukit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		final FastCharIterator uvit = (FastCharIterator) sharedUnmod.valueIterator();
		uvit.next();
		try { uvit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.put(7L, 'A'); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putIfAbsent(7L, 'A'); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(new long[] { 7L }, new char[] { 'A' }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(source); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Long.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Long.MIN_VALUE, '!'); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeKey(Long.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeEntry(Long.MIN_VALUE, 'A'); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new long[] { Long.MIN_VALUE }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new FastLongSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.retainAllKeys(new FastLongSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.clear(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.reset(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.trimToSize(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.shared(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		TestContext.assertEquals(18, rejected);
	}
	private void checkLongDoubleMapPutGetRemove() {
		final long k1 = Long.MIN_VALUE;
		final long k2 = 0L;
		final long k3 = 1L;
		final long k4 = 0x100000001L;
		final long kAbsent = 424242424242L;
		final double v1 = 1.25d;
		final double v2 = -2.5d;
		final double v3 = 0.0d;
		final double v4 = 3.75d;
		final double fallback = 9.5d;
		final double wrongVal = 88.5d;
		final FastLongDoubleMap map = new FastLongDoubleMap();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue((Double.doubleToLongBits(map.get(k1)) == Double.doubleToLongBits(0.0d)));
		TestContext.assertTrue((Double.doubleToLongBits(map.get(k1, fallback)) == Double.doubleToLongBits(fallback)));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((Double.doubleToLongBits(map.put(k1, v1)) == Double.doubleToLongBits(0.0d)));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		TestContext.assertTrue(map.containsValue(v1));
		TestContext.assertTrue((Double.doubleToLongBits(map.get(k1)) == Double.doubleToLongBits(1.25d)));
		TestContext.assertTrue((Double.doubleToLongBits(map.put(k1, v2)) == Double.doubleToLongBits(1.25d)));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue((Double.doubleToLongBits(map.get(k1)) == Double.doubleToLongBits(-2.5d)));
		TestContext.assertFalse(map.putIfAbsent(k1, v1));
		TestContext.assertTrue((Double.doubleToLongBits(map.get(k1)) == Double.doubleToLongBits(-2.5d)));
		TestContext.assertTrue(map.putIfAbsent(k3, v3));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue((Double.doubleToLongBits(map.get(k3, fallback)) == Double.doubleToLongBits(0.0d)));
		TestContext.assertFalse(map.containsValue(88.5d));
		final long[] bulkKeys = new long[] { k2, k4 };
		final double[] bulkVals = new double[] { v2, v4 };
		TestContext.assertTrue(map.putAll(bulkKeys, bulkVals));
		TestContext.assertEquals(4, map.size());
		TestContext.assertFalse(map.putAll(bulkKeys, bulkVals));
		TestContext.assertFalse(map.putAll((long[]) null, (double[]) null));
		boolean threw = false;
		try {
			map.putAll(new long[] { k1 }, bulkVals);
		}
		catch(final IllegalArgumentException ex) {
			threw = true;
		}
		TestContext.assertTrue(threw);
		final FastLongDoubleMap copy = new FastLongDoubleMap(map);
		TestContext.assertTrue(map.equals(copy));
		TestContext.assertTrue(copy.equals(map));
		TestContext.assertEquals(map.hashCode(), copy.hashCode());
		TestContext.assertFalse(map.putAll(copy));
		TestContext.assertFalse(map.putAll(map));
		final FastLongDoubleMap fromArrays = new FastLongDoubleMap(bulkKeys, bulkVals);
		TestContext.assertEquals(2, fromArrays.size());
		TestContext.assertTrue(fromArrays.containsKey(k2));
		TestContext.assertTrue(fromArrays.containsKey(k4));
		TestContext.assertEquals(4, map.keys().length);
		TestContext.assertEquals(4, map.values().length);
		final FastLongSet ks = map.keySet();
		TestContext.assertEquals(4, ks.size());
		TestContext.assertTrue(ks.contains(k1));
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(map.toString().indexOf('=') >= 0);
		try {
			final FastLongDoubleMap cloned = (FastLongDoubleMap) map.clone();
			TestContext.assertTrue(map.equals(cloned));
			cloned.put(kAbsent, v1);
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException ex) {
			TestContext.assertTrue(false);
		}
		TestContext.assertFalse(map.removeEntry(k1, wrongVal));
		TestContext.assertTrue(map.removeEntry(k1, v2));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((Double.doubleToLongBits(map.remove(kAbsent, fallback)) == Double.doubleToLongBits(fallback)));
		TestContext.assertTrue((Double.doubleToLongBits(map.remove(k3)) == Double.doubleToLongBits(0.0d)));
		TestContext.assertTrue(map.removeKey(k2));
		TestContext.assertFalse(map.removeKey(kAbsent));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k4));
		TestContext.assertTrue((Double.doubleToLongBits(map.put(k1, v1)) == Double.doubleToLongBits(0.0d)));
		TestContext.assertTrue(map.removeAllKeys(new long[] { k1 }));
		final FastLongSet remSet = new FastLongSet(new long[] { k4 });
		TestContext.assertTrue(map.putIfAbsent(k2, v2));
		TestContext.assertTrue(map.retainAllKeys(remSet));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeAllKeys(remSet));
		TestContext.assertEquals(0, map.size());
	}
	private void checkLongDoubleMapChurn() {
		final FastLongDoubleMap map = new FastLongDoubleMap(16);
		for(int round = 0; round < 256; ++round) {
			for(int i = 0; i < 8; ++i) {
				final long key = (round * 13L + i);
				final double val = (round * 1.5d + i + 0.25d);
				TestContext.assertTrue(map.putIfAbsent(key, val));
			}
			for(int i = 0; i < 8; ++i) {
				final long key = (round * 13L + i);
				TestContext.assertTrue(map.removeKey(key));
			}
			TestContext.assertFalse(map.containsKey((round * 13L + 31L)));
		}
		TestContext.assertEquals(0, map.size());
		final long keep = 9876543210123L;
		for(int i = 0; i < 50; ++i) {
			map.put(keep, 1.25d);
		}
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeKey(keep));
		TestContext.assertTrue(map.putIfAbsent(7L, 1.25d));
		TestContext.assertTrue(map.putIfAbsent(9L, -2.5d));
		final FastLongIterator it = (FastLongIterator) map.keyIterator();
		TestContext.assertTrue(it.hasNext());
		final long returned = it.next();
		map.ensureCapacity(128);
		final int sizeBeforeRemove = map.size();
		it.remove();
		TestContext.assertFalse(map.containsKey(returned));
		TestContext.assertEquals(sizeBeforeRemove - 1, map.size());
		map.trimToSize();
		TestContext.assertEquals(1, map.size());
	}
	private void checkLongDoubleMapEmptyFastPaths() {
		final double fallback = 9.5d;
		final long[] emptyKeys = new long[0];
		final double[] emptyVals = new double[0];
		final FastLongSet emptySet = new FastLongSet();
		final FastLongDoubleMap emptySource = new FastLongDoubleMap();
		final FastLongDoubleMap map = new FastLongDoubleMap(16);
		TestContext.assertTrue((Double.doubleToLongBits(map.get(7L)) == Double.doubleToLongBits(0.0d)));
		TestContext.assertTrue((Double.doubleToLongBits(map.get(7L, fallback)) == Double.doubleToLongBits(fallback)));
		TestContext.assertFalse(map.containsKey(7L));
		TestContext.assertFalse(map.containsValue(1.25d));
		TestContext.assertTrue((Double.doubleToLongBits(map.remove(7L)) == Double.doubleToLongBits(0.0d)));
		TestContext.assertTrue((Double.doubleToLongBits(map.remove(7L, fallback)) == Double.doubleToLongBits(fallback)));
		TestContext.assertFalse(map.removeKey(7L));
		TestContext.assertFalse(map.removeEntry(7L, 1.25d));
		TestContext.assertFalse(map.removeAllKeys((long[]) null));
		TestContext.assertFalse(map.removeAllKeys(emptyKeys));
		TestContext.assertFalse(map.removeAllKeys((FastLongSet) null));
		TestContext.assertFalse(map.removeAllKeys(emptySet));
		TestContext.assertFalse(map.retainAllKeys((FastLongSet) null));
		TestContext.assertFalse(map.retainAllKeys(emptySet));
		TestContext.assertFalse(map.putAll((FastLongDoubleMap) null));
		TestContext.assertFalse(map.putAll(emptySource));
		TestContext.assertFalse(map.putAll(emptyKeys, emptyVals));
		map.clear();
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertTrue(map.keySet().isEmpty());
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		TestContext.assertTrue(map.putIfAbsent(1L, 1.25d));
		TestContext.assertTrue(map.putIfAbsent(0x100000001L, -2.5d));
		TestContext.assertTrue(map.removeKey(1L));
		TestContext.assertTrue(map.removeKey(0x100000001L));
		TestContext.assertEquals(0, map.size());
		TestContext.assertFalse(map.containsKey(1L));
		TestContext.assertFalse(map.containsValue(1.25d));
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		final FastLongDoubleMap shared = (FastLongDoubleMap) map.shared();
		final FastLongDoubleMap unmodifiable = (FastLongDoubleMap) map.unmodifiable();
		TestContext.assertTrue((Double.doubleToLongBits(shared.get(7L, fallback)) == Double.doubleToLongBits(fallback)));
		TestContext.assertTrue((Double.doubleToLongBits(unmodifiable.get(7L, fallback)) == Double.doubleToLongBits(fallback)));
		TestContext.assertFalse(shared.containsKey(7L));
		TestContext.assertFalse(unmodifiable.containsKey(7L));
		TestContext.assertEquals(0, shared.keys().length);
		TestContext.assertEquals(0, unmodifiable.keys().length);
		TestContext.assertEquals("{}", shared.toString());
		TestContext.assertEquals("{}", unmodifiable.toString());
		TestContext.assertFalse(shared.keyIterator().hasNext());
		TestContext.assertFalse(unmodifiable.valueIterator().hasNext());
		shared.clear();
		TestContext.assertTrue(shared.putIfAbsent(7L, 1.25d));
		TestContext.assertTrue(unmodifiable.containsKey(7L));
	}
	private void checkLongDoubleMapViews() {
		final FastLongDoubleMap source = new FastLongDoubleMap();
		source.put(Long.MIN_VALUE, 1.25d);
		source.put(1L, -2.5d);
		final FastLongDoubleMap shared = (FastLongDoubleMap) source.shared();
		final FastLongDoubleMap unmodifiable = (FastLongDoubleMap) source.unmodifiable();
		final FastLongDoubleMap sharedUnmod = (FastLongDoubleMap) shared.unmodifiable();
		TestContext.assertTrue(source.equals(shared));
		TestContext.assertTrue(shared.equals(source));
		TestContext.assertTrue(source.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(source));
		TestContext.assertTrue(shared.equals(sharedUnmod));
		TestContext.assertTrue(sharedUnmod.equals(shared));
		TestContext.assertEquals(source.hashCode(), shared.hashCode());
		TestContext.assertEquals(source.hashCode(), unmodifiable.hashCode());
		TestContext.assertEquals(source.hashCode(), sharedUnmod.hashCode());
		final FastLongIterator kit = (FastLongIterator) shared.keyIterator();
		boolean badRemove = false;
		try { kit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		int kCount = 0;
		while(kit.hasNext()) { kit.next(); ++kCount; }
		TestContext.assertEquals(2, kCount);
		boolean noMore = false;
		try { kit.next(); } catch(final NoSuchElementException ex) { noMore = true; }
		TestContext.assertTrue(noMore);
		final FastDoubleIterator vit = (FastDoubleIterator) shared.valueIterator();
		TestContext.assertTrue(vit.hasNext());
		vit.next();
		shared.ensureCapacity(64);
		vit.remove();
		TestContext.assertEquals(1, unmodifiable.size());
		TestContext.assertEquals(1, sharedUnmod.size());
		badRemove = false;
		try { vit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		final FastLongIterator ukit = (FastLongIterator) unmodifiable.keyIterator();
		ukit.next();
		int rejected = 0;
		try { ukit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		final FastDoubleIterator uvit = (FastDoubleIterator) sharedUnmod.valueIterator();
		uvit.next();
		try { uvit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.put(7L, 1.25d); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putIfAbsent(7L, 1.25d); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(new long[] { 7L }, new double[] { 1.25d }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(source); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Long.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Long.MIN_VALUE, 9.5d); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeKey(Long.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeEntry(Long.MIN_VALUE, 1.25d); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new long[] { Long.MIN_VALUE }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new FastLongSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.retainAllKeys(new FastLongSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.clear(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.reset(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.trimToSize(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.shared(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		TestContext.assertEquals(18, rejected);
	}
	private void checkLongFloatMapPutGetRemove() {
		final long k1 = Long.MIN_VALUE;
		final long k2 = 0L;
		final long k3 = 1L;
		final long k4 = 0x100000001L;
		final long kAbsent = 424242424242L;
		final float v1 = 1.25f;
		final float v2 = -2.5f;
		final float v3 = 0.0f;
		final float v4 = 3.75f;
		final float fallback = 9.5f;
		final float wrongVal = 88.5f;
		final FastLongFloatMap map = new FastLongFloatMap();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue((Float.floatToIntBits(map.get(k1)) == Float.floatToIntBits(0.0f)));
		TestContext.assertTrue((Float.floatToIntBits(map.get(k1, fallback)) == Float.floatToIntBits(fallback)));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((Float.floatToIntBits(map.put(k1, v1)) == Float.floatToIntBits(0.0f)));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		TestContext.assertTrue(map.containsValue(v1));
		TestContext.assertTrue((Float.floatToIntBits(map.get(k1)) == Float.floatToIntBits(1.25f)));
		TestContext.assertTrue((Float.floatToIntBits(map.put(k1, v2)) == Float.floatToIntBits(1.25f)));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue((Float.floatToIntBits(map.get(k1)) == Float.floatToIntBits(-2.5f)));
		TestContext.assertFalse(map.putIfAbsent(k1, v1));
		TestContext.assertTrue((Float.floatToIntBits(map.get(k1)) == Float.floatToIntBits(-2.5f)));
		TestContext.assertTrue(map.putIfAbsent(k3, v3));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue((Float.floatToIntBits(map.get(k3, fallback)) == Float.floatToIntBits(0.0f)));
		TestContext.assertFalse(map.containsValue(88.5f));
		final long[] bulkKeys = new long[] { k2, k4 };
		final float[] bulkVals = new float[] { v2, v4 };
		TestContext.assertTrue(map.putAll(bulkKeys, bulkVals));
		TestContext.assertEquals(4, map.size());
		TestContext.assertFalse(map.putAll(bulkKeys, bulkVals));
		TestContext.assertFalse(map.putAll((long[]) null, (float[]) null));
		boolean threw = false;
		try {
			map.putAll(new long[] { k1 }, bulkVals);
		}
		catch(final IllegalArgumentException ex) {
			threw = true;
		}
		TestContext.assertTrue(threw);
		final FastLongFloatMap copy = new FastLongFloatMap(map);
		TestContext.assertTrue(map.equals(copy));
		TestContext.assertTrue(copy.equals(map));
		TestContext.assertEquals(map.hashCode(), copy.hashCode());
		TestContext.assertFalse(map.putAll(copy));
		TestContext.assertFalse(map.putAll(map));
		final FastLongFloatMap fromArrays = new FastLongFloatMap(bulkKeys, bulkVals);
		TestContext.assertEquals(2, fromArrays.size());
		TestContext.assertTrue(fromArrays.containsKey(k2));
		TestContext.assertTrue(fromArrays.containsKey(k4));
		TestContext.assertEquals(4, map.keys().length);
		TestContext.assertEquals(4, map.values().length);
		final FastLongSet ks = map.keySet();
		TestContext.assertEquals(4, ks.size());
		TestContext.assertTrue(ks.contains(k1));
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(map.toString().indexOf('=') >= 0);
		try {
			final FastLongFloatMap cloned = (FastLongFloatMap) map.clone();
			TestContext.assertTrue(map.equals(cloned));
			cloned.put(kAbsent, v1);
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException ex) {
			TestContext.assertTrue(false);
		}
		TestContext.assertFalse(map.removeEntry(k1, wrongVal));
		TestContext.assertTrue(map.removeEntry(k1, v2));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((Float.floatToIntBits(map.remove(kAbsent, fallback)) == Float.floatToIntBits(fallback)));
		TestContext.assertTrue((Float.floatToIntBits(map.remove(k3)) == Float.floatToIntBits(0.0f)));
		TestContext.assertTrue(map.removeKey(k2));
		TestContext.assertFalse(map.removeKey(kAbsent));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k4));
		TestContext.assertTrue((Float.floatToIntBits(map.put(k1, v1)) == Float.floatToIntBits(0.0f)));
		TestContext.assertTrue(map.removeAllKeys(new long[] { k1 }));
		final FastLongSet remSet = new FastLongSet(new long[] { k4 });
		TestContext.assertTrue(map.putIfAbsent(k2, v2));
		TestContext.assertTrue(map.retainAllKeys(remSet));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeAllKeys(remSet));
		TestContext.assertEquals(0, map.size());
	}
	private void checkLongFloatMapChurn() {
		final FastLongFloatMap map = new FastLongFloatMap(16);
		for(int round = 0; round < 256; ++round) {
			for(int i = 0; i < 8; ++i) {
				final long key = (round * 13L + i);
				final float val = (round * 1.5f + i + 0.25f);
				TestContext.assertTrue(map.putIfAbsent(key, val));
			}
			for(int i = 0; i < 8; ++i) {
				final long key = (round * 13L + i);
				TestContext.assertTrue(map.removeKey(key));
			}
			TestContext.assertFalse(map.containsKey((round * 13L + 31L)));
		}
		TestContext.assertEquals(0, map.size());
		final long keep = 9876543210123L;
		for(int i = 0; i < 50; ++i) {
			map.put(keep, 1.25f);
		}
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeKey(keep));
		TestContext.assertTrue(map.putIfAbsent(7L, 1.25f));
		TestContext.assertTrue(map.putIfAbsent(9L, -2.5f));
		final FastLongIterator it = (FastLongIterator) map.keyIterator();
		TestContext.assertTrue(it.hasNext());
		final long returned = it.next();
		map.ensureCapacity(128);
		final int sizeBeforeRemove = map.size();
		it.remove();
		TestContext.assertFalse(map.containsKey(returned));
		TestContext.assertEquals(sizeBeforeRemove - 1, map.size());
		map.trimToSize();
		TestContext.assertEquals(1, map.size());
	}
	private void checkLongFloatMapEmptyFastPaths() {
		final float fallback = 9.5f;
		final long[] emptyKeys = new long[0];
		final float[] emptyVals = new float[0];
		final FastLongSet emptySet = new FastLongSet();
		final FastLongFloatMap emptySource = new FastLongFloatMap();
		final FastLongFloatMap map = new FastLongFloatMap(16);
		TestContext.assertTrue((Float.floatToIntBits(map.get(7L)) == Float.floatToIntBits(0.0f)));
		TestContext.assertTrue((Float.floatToIntBits(map.get(7L, fallback)) == Float.floatToIntBits(fallback)));
		TestContext.assertFalse(map.containsKey(7L));
		TestContext.assertFalse(map.containsValue(1.25f));
		TestContext.assertTrue((Float.floatToIntBits(map.remove(7L)) == Float.floatToIntBits(0.0f)));
		TestContext.assertTrue((Float.floatToIntBits(map.remove(7L, fallback)) == Float.floatToIntBits(fallback)));
		TestContext.assertFalse(map.removeKey(7L));
		TestContext.assertFalse(map.removeEntry(7L, 1.25f));
		TestContext.assertFalse(map.removeAllKeys((long[]) null));
		TestContext.assertFalse(map.removeAllKeys(emptyKeys));
		TestContext.assertFalse(map.removeAllKeys((FastLongSet) null));
		TestContext.assertFalse(map.removeAllKeys(emptySet));
		TestContext.assertFalse(map.retainAllKeys((FastLongSet) null));
		TestContext.assertFalse(map.retainAllKeys(emptySet));
		TestContext.assertFalse(map.putAll((FastLongFloatMap) null));
		TestContext.assertFalse(map.putAll(emptySource));
		TestContext.assertFalse(map.putAll(emptyKeys, emptyVals));
		map.clear();
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertTrue(map.keySet().isEmpty());
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		TestContext.assertTrue(map.putIfAbsent(1L, 1.25f));
		TestContext.assertTrue(map.putIfAbsent(0x100000001L, -2.5f));
		TestContext.assertTrue(map.removeKey(1L));
		TestContext.assertTrue(map.removeKey(0x100000001L));
		TestContext.assertEquals(0, map.size());
		TestContext.assertFalse(map.containsKey(1L));
		TestContext.assertFalse(map.containsValue(1.25f));
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		final FastLongFloatMap shared = (FastLongFloatMap) map.shared();
		final FastLongFloatMap unmodifiable = (FastLongFloatMap) map.unmodifiable();
		TestContext.assertTrue((Float.floatToIntBits(shared.get(7L, fallback)) == Float.floatToIntBits(fallback)));
		TestContext.assertTrue((Float.floatToIntBits(unmodifiable.get(7L, fallback)) == Float.floatToIntBits(fallback)));
		TestContext.assertFalse(shared.containsKey(7L));
		TestContext.assertFalse(unmodifiable.containsKey(7L));
		TestContext.assertEquals(0, shared.keys().length);
		TestContext.assertEquals(0, unmodifiable.keys().length);
		TestContext.assertEquals("{}", shared.toString());
		TestContext.assertEquals("{}", unmodifiable.toString());
		TestContext.assertFalse(shared.keyIterator().hasNext());
		TestContext.assertFalse(unmodifiable.valueIterator().hasNext());
		shared.clear();
		TestContext.assertTrue(shared.putIfAbsent(7L, 1.25f));
		TestContext.assertTrue(unmodifiable.containsKey(7L));
	}
	private void checkLongFloatMapViews() {
		final FastLongFloatMap source = new FastLongFloatMap();
		source.put(Long.MIN_VALUE, 1.25f);
		source.put(1L, -2.5f);
		final FastLongFloatMap shared = (FastLongFloatMap) source.shared();
		final FastLongFloatMap unmodifiable = (FastLongFloatMap) source.unmodifiable();
		final FastLongFloatMap sharedUnmod = (FastLongFloatMap) shared.unmodifiable();
		TestContext.assertTrue(source.equals(shared));
		TestContext.assertTrue(shared.equals(source));
		TestContext.assertTrue(source.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(source));
		TestContext.assertTrue(shared.equals(sharedUnmod));
		TestContext.assertTrue(sharedUnmod.equals(shared));
		TestContext.assertEquals(source.hashCode(), shared.hashCode());
		TestContext.assertEquals(source.hashCode(), unmodifiable.hashCode());
		TestContext.assertEquals(source.hashCode(), sharedUnmod.hashCode());
		final FastLongIterator kit = (FastLongIterator) shared.keyIterator();
		boolean badRemove = false;
		try { kit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		int kCount = 0;
		while(kit.hasNext()) { kit.next(); ++kCount; }
		TestContext.assertEquals(2, kCount);
		boolean noMore = false;
		try { kit.next(); } catch(final NoSuchElementException ex) { noMore = true; }
		TestContext.assertTrue(noMore);
		final FastFloatIterator vit = (FastFloatIterator) shared.valueIterator();
		TestContext.assertTrue(vit.hasNext());
		vit.next();
		shared.ensureCapacity(64);
		vit.remove();
		TestContext.assertEquals(1, unmodifiable.size());
		TestContext.assertEquals(1, sharedUnmod.size());
		badRemove = false;
		try { vit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		final FastLongIterator ukit = (FastLongIterator) unmodifiable.keyIterator();
		ukit.next();
		int rejected = 0;
		try { ukit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		final FastFloatIterator uvit = (FastFloatIterator) sharedUnmod.valueIterator();
		uvit.next();
		try { uvit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.put(7L, 1.25f); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putIfAbsent(7L, 1.25f); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(new long[] { 7L }, new float[] { 1.25f }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(source); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Long.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Long.MIN_VALUE, 9.5f); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeKey(Long.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeEntry(Long.MIN_VALUE, 1.25f); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new long[] { Long.MIN_VALUE }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new FastLongSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.retainAllKeys(new FastLongSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.clear(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.reset(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.trimToSize(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.shared(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		TestContext.assertEquals(18, rejected);
	}
	private void checkLongIntMapPutGetRemove() {
		final long k1 = Long.MIN_VALUE;
		final long k2 = 0L;
		final long k3 = 1L;
		final long k4 = 0x100000001L;
		final long kAbsent = 424242424242L;
		final int v1 = 11;
		final int v2 = -22;
		final int v3 = 0;
		final int v4 = 333;
		final int fallback = 99;
		final int wrongVal = 555;
		final FastLongIntMap map = new FastLongIntMap();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue((map.get(k1) == 0));
		TestContext.assertTrue((map.get(k1, fallback) == fallback));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((map.put(k1, v1) == 0));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		TestContext.assertTrue(map.containsValue(v1));
		TestContext.assertTrue((map.get(k1) == 11));
		TestContext.assertTrue((map.put(k1, v2) == 11));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue((map.get(k1) == -22));
		TestContext.assertFalse(map.putIfAbsent(k1, v1));
		TestContext.assertTrue((map.get(k1) == -22));
		TestContext.assertTrue(map.putIfAbsent(k3, v3));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue((map.get(k3, fallback) == 0));
		TestContext.assertFalse(map.containsValue(555));
		final long[] bulkKeys = new long[] { k2, k4 };
		final int[] bulkVals = new int[] { v2, v4 };
		TestContext.assertTrue(map.putAll(bulkKeys, bulkVals));
		TestContext.assertEquals(4, map.size());
		TestContext.assertFalse(map.putAll(bulkKeys, bulkVals));
		TestContext.assertFalse(map.putAll((long[]) null, (int[]) null));
		boolean threw = false;
		try {
			map.putAll(new long[] { k1 }, bulkVals);
		}
		catch(final IllegalArgumentException ex) {
			threw = true;
		}
		TestContext.assertTrue(threw);
		final FastLongIntMap copy = new FastLongIntMap(map);
		TestContext.assertTrue(map.equals(copy));
		TestContext.assertTrue(copy.equals(map));
		TestContext.assertEquals(map.hashCode(), copy.hashCode());
		TestContext.assertFalse(map.putAll(copy));
		TestContext.assertFalse(map.putAll(map));
		final FastLongIntMap fromArrays = new FastLongIntMap(bulkKeys, bulkVals);
		TestContext.assertEquals(2, fromArrays.size());
		TestContext.assertTrue(fromArrays.containsKey(k2));
		TestContext.assertTrue(fromArrays.containsKey(k4));
		TestContext.assertEquals(4, map.keys().length);
		TestContext.assertEquals(4, map.values().length);
		final FastLongSet ks = map.keySet();
		TestContext.assertEquals(4, ks.size());
		TestContext.assertTrue(ks.contains(k1));
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(map.toString().indexOf('=') >= 0);
		try {
			final FastLongIntMap cloned = (FastLongIntMap) map.clone();
			TestContext.assertTrue(map.equals(cloned));
			cloned.put(kAbsent, v1);
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException ex) {
			TestContext.assertTrue(false);
		}
		TestContext.assertFalse(map.removeEntry(k1, wrongVal));
		TestContext.assertTrue(map.removeEntry(k1, v2));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((map.remove(kAbsent, fallback) == fallback));
		TestContext.assertTrue((map.remove(k3) == 0));
		TestContext.assertTrue(map.removeKey(k2));
		TestContext.assertFalse(map.removeKey(kAbsent));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k4));
		TestContext.assertTrue((map.put(k1, v1) == 0));
		TestContext.assertTrue(map.removeAllKeys(new long[] { k1 }));
		final FastLongSet remSet = new FastLongSet(new long[] { k4 });
		TestContext.assertTrue(map.putIfAbsent(k2, v2));
		TestContext.assertTrue(map.retainAllKeys(remSet));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeAllKeys(remSet));
		TestContext.assertEquals(0, map.size());
	}
	private void checkLongIntMapChurn() {
		final FastLongIntMap map = new FastLongIntMap(16);
		for(int round = 0; round < 256; ++round) {
			for(int i = 0; i < 8; ++i) {
				final long key = (round * 13L + i);
				final int val = (round * 7 + i);
				TestContext.assertTrue(map.putIfAbsent(key, val));
			}
			for(int i = 0; i < 8; ++i) {
				final long key = (round * 13L + i);
				TestContext.assertTrue(map.removeKey(key));
			}
			TestContext.assertFalse(map.containsKey((round * 13L + 31L)));
		}
		TestContext.assertEquals(0, map.size());
		final long keep = 9876543210123L;
		for(int i = 0; i < 50; ++i) {
			map.put(keep, 11);
		}
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeKey(keep));
		TestContext.assertTrue(map.putIfAbsent(7L, 11));
		TestContext.assertTrue(map.putIfAbsent(9L, -22));
		final FastLongIterator it = (FastLongIterator) map.keyIterator();
		TestContext.assertTrue(it.hasNext());
		final long returned = it.next();
		map.ensureCapacity(128);
		final int sizeBeforeRemove = map.size();
		it.remove();
		TestContext.assertFalse(map.containsKey(returned));
		TestContext.assertEquals(sizeBeforeRemove - 1, map.size());
		map.trimToSize();
		TestContext.assertEquals(1, map.size());
	}
	private void checkLongIntMapEmptyFastPaths() {
		final int fallback = 99;
		final long[] emptyKeys = new long[0];
		final int[] emptyVals = new int[0];
		final FastLongSet emptySet = new FastLongSet();
		final FastLongIntMap emptySource = new FastLongIntMap();
		final FastLongIntMap map = new FastLongIntMap(16);
		TestContext.assertTrue((map.get(7L) == 0));
		TestContext.assertTrue((map.get(7L, fallback) == fallback));
		TestContext.assertFalse(map.containsKey(7L));
		TestContext.assertFalse(map.containsValue(11));
		TestContext.assertTrue((map.remove(7L) == 0));
		TestContext.assertTrue((map.remove(7L, fallback) == fallback));
		TestContext.assertFalse(map.removeKey(7L));
		TestContext.assertFalse(map.removeEntry(7L, 11));
		TestContext.assertFalse(map.removeAllKeys((long[]) null));
		TestContext.assertFalse(map.removeAllKeys(emptyKeys));
		TestContext.assertFalse(map.removeAllKeys((FastLongSet) null));
		TestContext.assertFalse(map.removeAllKeys(emptySet));
		TestContext.assertFalse(map.retainAllKeys((FastLongSet) null));
		TestContext.assertFalse(map.retainAllKeys(emptySet));
		TestContext.assertFalse(map.putAll((FastLongIntMap) null));
		TestContext.assertFalse(map.putAll(emptySource));
		TestContext.assertFalse(map.putAll(emptyKeys, emptyVals));
		map.clear();
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertTrue(map.keySet().isEmpty());
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		TestContext.assertTrue(map.putIfAbsent(1L, 11));
		TestContext.assertTrue(map.putIfAbsent(0x100000001L, -22));
		TestContext.assertTrue(map.removeKey(1L));
		TestContext.assertTrue(map.removeKey(0x100000001L));
		TestContext.assertEquals(0, map.size());
		TestContext.assertFalse(map.containsKey(1L));
		TestContext.assertFalse(map.containsValue(11));
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		final FastLongIntMap shared = (FastLongIntMap) map.shared();
		final FastLongIntMap unmodifiable = (FastLongIntMap) map.unmodifiable();
		TestContext.assertTrue((shared.get(7L, fallback) == fallback));
		TestContext.assertTrue((unmodifiable.get(7L, fallback) == fallback));
		TestContext.assertFalse(shared.containsKey(7L));
		TestContext.assertFalse(unmodifiable.containsKey(7L));
		TestContext.assertEquals(0, shared.keys().length);
		TestContext.assertEquals(0, unmodifiable.keys().length);
		TestContext.assertEquals("{}", shared.toString());
		TestContext.assertEquals("{}", unmodifiable.toString());
		TestContext.assertFalse(shared.keyIterator().hasNext());
		TestContext.assertFalse(unmodifiable.valueIterator().hasNext());
		shared.clear();
		TestContext.assertTrue(shared.putIfAbsent(7L, 11));
		TestContext.assertTrue(unmodifiable.containsKey(7L));
	}
	private void checkLongIntMapViews() {
		final FastLongIntMap source = new FastLongIntMap();
		source.put(Long.MIN_VALUE, 11);
		source.put(1L, -22);
		final FastLongIntMap shared = (FastLongIntMap) source.shared();
		final FastLongIntMap unmodifiable = (FastLongIntMap) source.unmodifiable();
		final FastLongIntMap sharedUnmod = (FastLongIntMap) shared.unmodifiable();
		TestContext.assertTrue(source.equals(shared));
		TestContext.assertTrue(shared.equals(source));
		TestContext.assertTrue(source.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(source));
		TestContext.assertTrue(shared.equals(sharedUnmod));
		TestContext.assertTrue(sharedUnmod.equals(shared));
		TestContext.assertEquals(source.hashCode(), shared.hashCode());
		TestContext.assertEquals(source.hashCode(), unmodifiable.hashCode());
		TestContext.assertEquals(source.hashCode(), sharedUnmod.hashCode());
		final FastLongIterator kit = (FastLongIterator) shared.keyIterator();
		boolean badRemove = false;
		try { kit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		int kCount = 0;
		while(kit.hasNext()) { kit.next(); ++kCount; }
		TestContext.assertEquals(2, kCount);
		boolean noMore = false;
		try { kit.next(); } catch(final NoSuchElementException ex) { noMore = true; }
		TestContext.assertTrue(noMore);
		final FastIntIterator vit = (FastIntIterator) shared.valueIterator();
		TestContext.assertTrue(vit.hasNext());
		vit.next();
		shared.ensureCapacity(64);
		vit.remove();
		TestContext.assertEquals(1, unmodifiable.size());
		TestContext.assertEquals(1, sharedUnmod.size());
		badRemove = false;
		try { vit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		final FastLongIterator ukit = (FastLongIterator) unmodifiable.keyIterator();
		ukit.next();
		int rejected = 0;
		try { ukit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		final FastIntIterator uvit = (FastIntIterator) sharedUnmod.valueIterator();
		uvit.next();
		try { uvit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.put(7L, 11); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putIfAbsent(7L, 11); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(new long[] { 7L }, new int[] { 11 }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(source); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Long.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Long.MIN_VALUE, 99); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeKey(Long.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeEntry(Long.MIN_VALUE, 11); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new long[] { Long.MIN_VALUE }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new FastLongSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.retainAllKeys(new FastLongSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.clear(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.reset(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.trimToSize(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.shared(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		TestContext.assertEquals(18, rejected);
	}
	private void checkLongLongMapPutGetRemove() {
		final long k1 = Long.MIN_VALUE;
		final long k2 = 0L;
		final long k3 = 1L;
		final long k4 = 0x100000001L;
		final long kAbsent = 424242424242L;
		final long v1 = 11L;
		final long v2 = -22L;
		final long v3 = 0L;
		final long v4 = 0x200000001L;
		final long fallback = 99L;
		final long wrongVal = 555L;
		final FastLongLongMap map = new FastLongLongMap();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue((map.get(k1) == 0L));
		TestContext.assertTrue((map.get(k1, fallback) == fallback));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((map.put(k1, v1) == 0L));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		TestContext.assertTrue(map.containsValue(v1));
		TestContext.assertTrue((map.get(k1) == 11L));
		TestContext.assertTrue((map.put(k1, v2) == 11L));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue((map.get(k1) == -22L));
		TestContext.assertFalse(map.putIfAbsent(k1, v1));
		TestContext.assertTrue((map.get(k1) == -22L));
		TestContext.assertTrue(map.putIfAbsent(k3, v3));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue((map.get(k3, fallback) == 0L));
		TestContext.assertFalse(map.containsValue(555L));
		final long[] bulkKeys = new long[] { k2, k4 };
		final long[] bulkVals = new long[] { v2, v4 };
		TestContext.assertTrue(map.putAll(bulkKeys, bulkVals));
		TestContext.assertEquals(4, map.size());
		TestContext.assertFalse(map.putAll(bulkKeys, bulkVals));
		TestContext.assertFalse(map.putAll((long[]) null, (long[]) null));
		boolean threw = false;
		try {
			map.putAll(new long[] { k1 }, bulkVals);
		}
		catch(final IllegalArgumentException ex) {
			threw = true;
		}
		TestContext.assertTrue(threw);
		final FastLongLongMap copy = new FastLongLongMap(map);
		TestContext.assertTrue(map.equals(copy));
		TestContext.assertTrue(copy.equals(map));
		TestContext.assertEquals(map.hashCode(), copy.hashCode());
		TestContext.assertFalse(map.putAll(copy));
		TestContext.assertFalse(map.putAll(map));
		final FastLongLongMap fromArrays = new FastLongLongMap(bulkKeys, bulkVals);
		TestContext.assertEquals(2, fromArrays.size());
		TestContext.assertTrue(fromArrays.containsKey(k2));
		TestContext.assertTrue(fromArrays.containsKey(k4));
		TestContext.assertEquals(4, map.keys().length);
		TestContext.assertEquals(4, map.values().length);
		final FastLongSet ks = map.keySet();
		TestContext.assertEquals(4, ks.size());
		TestContext.assertTrue(ks.contains(k1));
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(map.toString().indexOf('=') >= 0);
		try {
			final FastLongLongMap cloned = (FastLongLongMap) map.clone();
			TestContext.assertTrue(map.equals(cloned));
			cloned.put(kAbsent, v1);
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException ex) {
			TestContext.assertTrue(false);
		}
		TestContext.assertFalse(map.removeEntry(k1, wrongVal));
		TestContext.assertTrue(map.removeEntry(k1, v2));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((map.remove(kAbsent, fallback) == fallback));
		TestContext.assertTrue((map.remove(k3) == 0L));
		TestContext.assertTrue(map.removeKey(k2));
		TestContext.assertFalse(map.removeKey(kAbsent));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k4));
		TestContext.assertTrue((map.put(k1, v1) == 0L));
		TestContext.assertTrue(map.removeAllKeys(new long[] { k1 }));
		final FastLongSet remSet = new FastLongSet(new long[] { k4 });
		TestContext.assertTrue(map.putIfAbsent(k2, v2));
		TestContext.assertTrue(map.retainAllKeys(remSet));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeAllKeys(remSet));
		TestContext.assertEquals(0, map.size());
	}
	private void checkLongLongMapChurn() {
		final FastLongLongMap map = new FastLongLongMap(16);
		for(int round = 0; round < 256; ++round) {
			for(int i = 0; i < 8; ++i) {
				final long key = (round * 13L + i);
				final long val = (round * 7L + i);
				TestContext.assertTrue(map.putIfAbsent(key, val));
			}
			for(int i = 0; i < 8; ++i) {
				final long key = (round * 13L + i);
				TestContext.assertTrue(map.removeKey(key));
			}
			TestContext.assertFalse(map.containsKey((round * 13L + 31L)));
		}
		TestContext.assertEquals(0, map.size());
		final long keep = 9876543210123L;
		for(int i = 0; i < 50; ++i) {
			map.put(keep, 11L);
		}
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeKey(keep));
		TestContext.assertTrue(map.putIfAbsent(7L, 11L));
		TestContext.assertTrue(map.putIfAbsent(9L, -22L));
		final FastLongIterator it = (FastLongIterator) map.keyIterator();
		TestContext.assertTrue(it.hasNext());
		final long returned = it.next();
		map.ensureCapacity(128);
		final int sizeBeforeRemove = map.size();
		it.remove();
		TestContext.assertFalse(map.containsKey(returned));
		TestContext.assertEquals(sizeBeforeRemove - 1, map.size());
		map.trimToSize();
		TestContext.assertEquals(1, map.size());
	}
	private void checkLongLongMapEmptyFastPaths() {
		final long fallback = 99L;
		final long[] emptyKeys = new long[0];
		final long[] emptyVals = new long[0];
		final FastLongSet emptySet = new FastLongSet();
		final FastLongLongMap emptySource = new FastLongLongMap();
		final FastLongLongMap map = new FastLongLongMap(16);
		TestContext.assertTrue((map.get(7L) == 0L));
		TestContext.assertTrue((map.get(7L, fallback) == fallback));
		TestContext.assertFalse(map.containsKey(7L));
		TestContext.assertFalse(map.containsValue(11L));
		TestContext.assertTrue((map.remove(7L) == 0L));
		TestContext.assertTrue((map.remove(7L, fallback) == fallback));
		TestContext.assertFalse(map.removeKey(7L));
		TestContext.assertFalse(map.removeEntry(7L, 11L));
		TestContext.assertFalse(map.removeAllKeys((long[]) null));
		TestContext.assertFalse(map.removeAllKeys(emptyKeys));
		TestContext.assertFalse(map.removeAllKeys((FastLongSet) null));
		TestContext.assertFalse(map.removeAllKeys(emptySet));
		TestContext.assertFalse(map.retainAllKeys((FastLongSet) null));
		TestContext.assertFalse(map.retainAllKeys(emptySet));
		TestContext.assertFalse(map.putAll((FastLongLongMap) null));
		TestContext.assertFalse(map.putAll(emptySource));
		TestContext.assertFalse(map.putAll(emptyKeys, emptyVals));
		map.clear();
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertTrue(map.keySet().isEmpty());
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		TestContext.assertTrue(map.putIfAbsent(1L, 11L));
		TestContext.assertTrue(map.putIfAbsent(0x100000001L, -22L));
		TestContext.assertTrue(map.removeKey(1L));
		TestContext.assertTrue(map.removeKey(0x100000001L));
		TestContext.assertEquals(0, map.size());
		TestContext.assertFalse(map.containsKey(1L));
		TestContext.assertFalse(map.containsValue(11L));
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		final FastLongLongMap shared = (FastLongLongMap) map.shared();
		final FastLongLongMap unmodifiable = (FastLongLongMap) map.unmodifiable();
		TestContext.assertTrue((shared.get(7L, fallback) == fallback));
		TestContext.assertTrue((unmodifiable.get(7L, fallback) == fallback));
		TestContext.assertFalse(shared.containsKey(7L));
		TestContext.assertFalse(unmodifiable.containsKey(7L));
		TestContext.assertEquals(0, shared.keys().length);
		TestContext.assertEquals(0, unmodifiable.keys().length);
		TestContext.assertEquals("{}", shared.toString());
		TestContext.assertEquals("{}", unmodifiable.toString());
		TestContext.assertFalse(shared.keyIterator().hasNext());
		TestContext.assertFalse(unmodifiable.valueIterator().hasNext());
		shared.clear();
		TestContext.assertTrue(shared.putIfAbsent(7L, 11L));
		TestContext.assertTrue(unmodifiable.containsKey(7L));
	}
	private void checkLongLongMapViews() {
		final FastLongLongMap source = new FastLongLongMap();
		source.put(Long.MIN_VALUE, 11L);
		source.put(1L, -22L);
		final FastLongLongMap shared = (FastLongLongMap) source.shared();
		final FastLongLongMap unmodifiable = (FastLongLongMap) source.unmodifiable();
		final FastLongLongMap sharedUnmod = (FastLongLongMap) shared.unmodifiable();
		TestContext.assertTrue(source.equals(shared));
		TestContext.assertTrue(shared.equals(source));
		TestContext.assertTrue(source.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(source));
		TestContext.assertTrue(shared.equals(sharedUnmod));
		TestContext.assertTrue(sharedUnmod.equals(shared));
		TestContext.assertEquals(source.hashCode(), shared.hashCode());
		TestContext.assertEquals(source.hashCode(), unmodifiable.hashCode());
		TestContext.assertEquals(source.hashCode(), sharedUnmod.hashCode());
		final FastLongIterator kit = (FastLongIterator) shared.keyIterator();
		boolean badRemove = false;
		try { kit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		int kCount = 0;
		while(kit.hasNext()) { kit.next(); ++kCount; }
		TestContext.assertEquals(2, kCount);
		boolean noMore = false;
		try { kit.next(); } catch(final NoSuchElementException ex) { noMore = true; }
		TestContext.assertTrue(noMore);
		final FastLongIterator vit = (FastLongIterator) shared.valueIterator();
		TestContext.assertTrue(vit.hasNext());
		vit.next();
		shared.ensureCapacity(64);
		vit.remove();
		TestContext.assertEquals(1, unmodifiable.size());
		TestContext.assertEquals(1, sharedUnmod.size());
		badRemove = false;
		try { vit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		final FastLongIterator ukit = (FastLongIterator) unmodifiable.keyIterator();
		ukit.next();
		int rejected = 0;
		try { ukit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		final FastLongIterator uvit = (FastLongIterator) sharedUnmod.valueIterator();
		uvit.next();
		try { uvit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.put(7L, 11L); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putIfAbsent(7L, 11L); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(new long[] { 7L }, new long[] { 11L }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(source); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Long.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Long.MIN_VALUE, 99L); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeKey(Long.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeEntry(Long.MIN_VALUE, 11L); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new long[] { Long.MIN_VALUE }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new FastLongSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.retainAllKeys(new FastLongSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.clear(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.reset(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.trimToSize(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.shared(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		TestContext.assertEquals(18, rejected);
	}
	private void checkLongShortMapPutGetRemove() {
		final long k1 = Long.MIN_VALUE;
		final long k2 = 0L;
		final long k3 = 1L;
		final long k4 = 0x100000001L;
		final long kAbsent = 424242424242L;
		final short v1 = (short) 11;
		final short v2 = (short) -22;
		final short v3 = (short) 0;
		final short v4 = (short) 333;
		final short fallback = (short) 99;
		final short wrongVal = (short) 555;
		final FastLongShortMap map = new FastLongShortMap();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue((map.get(k1) == (short) 0));
		TestContext.assertTrue((map.get(k1, fallback) == fallback));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((map.put(k1, v1) == (short) 0));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		TestContext.assertTrue(map.containsValue(v1));
		TestContext.assertTrue((map.get(k1) == (short) 11));
		TestContext.assertTrue((map.put(k1, v2) == (short) 11));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue((map.get(k1) == (short) -22));
		TestContext.assertFalse(map.putIfAbsent(k1, v1));
		TestContext.assertTrue((map.get(k1) == (short) -22));
		TestContext.assertTrue(map.putIfAbsent(k3, v3));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue((map.get(k3, fallback) == (short) 0));
		TestContext.assertFalse(map.containsValue((short) 555));
		final long[] bulkKeys = new long[] { k2, k4 };
		final short[] bulkVals = new short[] { v2, v4 };
		TestContext.assertTrue(map.putAll(bulkKeys, bulkVals));
		TestContext.assertEquals(4, map.size());
		TestContext.assertFalse(map.putAll(bulkKeys, bulkVals));
		TestContext.assertFalse(map.putAll((long[]) null, (short[]) null));
		boolean threw = false;
		try {
			map.putAll(new long[] { k1 }, bulkVals);
		}
		catch(final IllegalArgumentException ex) {
			threw = true;
		}
		TestContext.assertTrue(threw);
		final FastLongShortMap copy = new FastLongShortMap(map);
		TestContext.assertTrue(map.equals(copy));
		TestContext.assertTrue(copy.equals(map));
		TestContext.assertEquals(map.hashCode(), copy.hashCode());
		TestContext.assertFalse(map.putAll(copy));
		TestContext.assertFalse(map.putAll(map));
		final FastLongShortMap fromArrays = new FastLongShortMap(bulkKeys, bulkVals);
		TestContext.assertEquals(2, fromArrays.size());
		TestContext.assertTrue(fromArrays.containsKey(k2));
		TestContext.assertTrue(fromArrays.containsKey(k4));
		TestContext.assertEquals(4, map.keys().length);
		TestContext.assertEquals(4, map.values().length);
		final FastLongSet ks = map.keySet();
		TestContext.assertEquals(4, ks.size());
		TestContext.assertTrue(ks.contains(k1));
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(map.toString().indexOf('=') >= 0);
		try {
			final FastLongShortMap cloned = (FastLongShortMap) map.clone();
			TestContext.assertTrue(map.equals(cloned));
			cloned.put(kAbsent, v1);
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException ex) {
			TestContext.assertTrue(false);
		}
		TestContext.assertFalse(map.removeEntry(k1, wrongVal));
		TestContext.assertTrue(map.removeEntry(k1, v2));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertTrue((map.remove(kAbsent, fallback) == fallback));
		TestContext.assertTrue((map.remove(k3) == (short) 0));
		TestContext.assertTrue(map.removeKey(k2));
		TestContext.assertFalse(map.removeKey(kAbsent));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k4));
		TestContext.assertTrue((map.put(k1, v1) == (short) 0));
		TestContext.assertTrue(map.removeAllKeys(new long[] { k1 }));
		final FastLongSet remSet = new FastLongSet(new long[] { k4 });
		TestContext.assertTrue(map.putIfAbsent(k2, v2));
		TestContext.assertTrue(map.retainAllKeys(remSet));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeAllKeys(remSet));
		TestContext.assertEquals(0, map.size());
	}
	private void checkLongShortMapChurn() {
		final FastLongShortMap map = new FastLongShortMap(16);
		for(int round = 0; round < 256; ++round) {
			for(int i = 0; i < 8; ++i) {
				final long key = (round * 13L + i);
				final short val = ((short) (round * 7 + i));
				TestContext.assertTrue(map.putIfAbsent(key, val));
			}
			for(int i = 0; i < 8; ++i) {
				final long key = (round * 13L + i);
				TestContext.assertTrue(map.removeKey(key));
			}
			TestContext.assertFalse(map.containsKey((round * 13L + 31L)));
		}
		TestContext.assertEquals(0, map.size());
		final long keep = 9876543210123L;
		for(int i = 0; i < 50; ++i) {
			map.put(keep, (short) 11);
		}
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeKey(keep));
		TestContext.assertTrue(map.putIfAbsent(7L, (short) 11));
		TestContext.assertTrue(map.putIfAbsent(9L, (short) -22));
		final FastLongIterator it = (FastLongIterator) map.keyIterator();
		TestContext.assertTrue(it.hasNext());
		final long returned = it.next();
		map.ensureCapacity(128);
		final int sizeBeforeRemove = map.size();
		it.remove();
		TestContext.assertFalse(map.containsKey(returned));
		TestContext.assertEquals(sizeBeforeRemove - 1, map.size());
		map.trimToSize();
		TestContext.assertEquals(1, map.size());
	}
	private void checkLongShortMapEmptyFastPaths() {
		final short fallback = (short) 99;
		final long[] emptyKeys = new long[0];
		final short[] emptyVals = new short[0];
		final FastLongSet emptySet = new FastLongSet();
		final FastLongShortMap emptySource = new FastLongShortMap();
		final FastLongShortMap map = new FastLongShortMap(16);
		TestContext.assertTrue((map.get(7L) == (short) 0));
		TestContext.assertTrue((map.get(7L, fallback) == fallback));
		TestContext.assertFalse(map.containsKey(7L));
		TestContext.assertFalse(map.containsValue((short) 11));
		TestContext.assertTrue((map.remove(7L) == (short) 0));
		TestContext.assertTrue((map.remove(7L, fallback) == fallback));
		TestContext.assertFalse(map.removeKey(7L));
		TestContext.assertFalse(map.removeEntry(7L, (short) 11));
		TestContext.assertFalse(map.removeAllKeys((long[]) null));
		TestContext.assertFalse(map.removeAllKeys(emptyKeys));
		TestContext.assertFalse(map.removeAllKeys((FastLongSet) null));
		TestContext.assertFalse(map.removeAllKeys(emptySet));
		TestContext.assertFalse(map.retainAllKeys((FastLongSet) null));
		TestContext.assertFalse(map.retainAllKeys(emptySet));
		TestContext.assertFalse(map.putAll((FastLongShortMap) null));
		TestContext.assertFalse(map.putAll(emptySource));
		TestContext.assertFalse(map.putAll(emptyKeys, emptyVals));
		map.clear();
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertTrue(map.keySet().isEmpty());
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		TestContext.assertTrue(map.putIfAbsent(1L, (short) 11));
		TestContext.assertTrue(map.putIfAbsent(0x100000001L, (short) -22));
		TestContext.assertTrue(map.removeKey(1L));
		TestContext.assertTrue(map.removeKey(0x100000001L));
		TestContext.assertEquals(0, map.size());
		TestContext.assertFalse(map.containsKey(1L));
		TestContext.assertFalse(map.containsValue((short) 11));
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		final FastLongShortMap shared = (FastLongShortMap) map.shared();
		final FastLongShortMap unmodifiable = (FastLongShortMap) map.unmodifiable();
		TestContext.assertTrue((shared.get(7L, fallback) == fallback));
		TestContext.assertTrue((unmodifiable.get(7L, fallback) == fallback));
		TestContext.assertFalse(shared.containsKey(7L));
		TestContext.assertFalse(unmodifiable.containsKey(7L));
		TestContext.assertEquals(0, shared.keys().length);
		TestContext.assertEquals(0, unmodifiable.keys().length);
		TestContext.assertEquals("{}", shared.toString());
		TestContext.assertEquals("{}", unmodifiable.toString());
		TestContext.assertFalse(shared.keyIterator().hasNext());
		TestContext.assertFalse(unmodifiable.valueIterator().hasNext());
		shared.clear();
		TestContext.assertTrue(shared.putIfAbsent(7L, (short) 11));
		TestContext.assertTrue(unmodifiable.containsKey(7L));
	}
	private void checkLongShortMapViews() {
		final FastLongShortMap source = new FastLongShortMap();
		source.put(Long.MIN_VALUE, (short) 11);
		source.put(1L, (short) -22);
		final FastLongShortMap shared = (FastLongShortMap) source.shared();
		final FastLongShortMap unmodifiable = (FastLongShortMap) source.unmodifiable();
		final FastLongShortMap sharedUnmod = (FastLongShortMap) shared.unmodifiable();
		TestContext.assertTrue(source.equals(shared));
		TestContext.assertTrue(shared.equals(source));
		TestContext.assertTrue(source.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(source));
		TestContext.assertTrue(shared.equals(sharedUnmod));
		TestContext.assertTrue(sharedUnmod.equals(shared));
		TestContext.assertEquals(source.hashCode(), shared.hashCode());
		TestContext.assertEquals(source.hashCode(), unmodifiable.hashCode());
		TestContext.assertEquals(source.hashCode(), sharedUnmod.hashCode());
		final FastLongIterator kit = (FastLongIterator) shared.keyIterator();
		boolean badRemove = false;
		try { kit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		int kCount = 0;
		while(kit.hasNext()) { kit.next(); ++kCount; }
		TestContext.assertEquals(2, kCount);
		boolean noMore = false;
		try { kit.next(); } catch(final NoSuchElementException ex) { noMore = true; }
		TestContext.assertTrue(noMore);
		final FastShortIterator vit = (FastShortIterator) shared.valueIterator();
		TestContext.assertTrue(vit.hasNext());
		vit.next();
		shared.ensureCapacity(64);
		vit.remove();
		TestContext.assertEquals(1, unmodifiable.size());
		TestContext.assertEquals(1, sharedUnmod.size());
		badRemove = false;
		try { vit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		final FastLongIterator ukit = (FastLongIterator) unmodifiable.keyIterator();
		ukit.next();
		int rejected = 0;
		try { ukit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		final FastShortIterator uvit = (FastShortIterator) sharedUnmod.valueIterator();
		uvit.next();
		try { uvit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.put(7L, (short) 11); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putIfAbsent(7L, (short) 11); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(new long[] { 7L }, new short[] { (short) 11 }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(source); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Long.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Long.MIN_VALUE, (short) 99); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeKey(Long.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeEntry(Long.MIN_VALUE, (short) 11); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new long[] { Long.MIN_VALUE }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new FastLongSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.retainAllKeys(new FastLongSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.clear(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.reset(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.trimToSize(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.shared(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		TestContext.assertEquals(18, rejected);
	}
	private void checkIntObjectMapPutGetRemove() {
		final int k1 = Integer.MIN_VALUE;
		final int k2 = 0;
		final int k3 = 1;
		final int k4 = Integer.MAX_VALUE;
		final int kAbsent = 424242;
		final FastIntObjectMap map = new FastIntObjectMap();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertNull(map.get(k1));
		TestContext.assertEquals("fb", map.get(k1, "fb"));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertNull(map.put(k1, "v1"));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		TestContext.assertTrue(map.containsValue("v1"));
		TestContext.assertEquals("v1", map.get(k1));
		TestContext.assertEquals("v1", map.put(k1, "v2"));
		TestContext.assertEquals("v2", map.putIfAbsent(k1, "v1"));
		TestContext.assertFalse(map.putKeyIfAbsent(k1, "v1"));
		TestContext.assertEquals("v2", map.get(k1));
		TestContext.assertNull(map.putIfAbsent(k2, null));
		TestContext.assertTrue(map.containsKey(k2));
		TestContext.assertTrue(map.containsValue(null));
		TestContext.assertNull(map.get(k2, "fb"));
		TestContext.assertFalse(map.putKeyIfAbsent(k2, "x"));
		TestContext.assertTrue(map.putKeyIfAbsent(k3, "v3"));
		TestContext.assertTrue(map.removeEntry(k2, null));
		TestContext.assertFalse(map.containsKey(k2));
		final int[] bulkKeys = new int[] { k2, k4 };
		final Object[] bulkVals = new Object[] { null, "v4" };
		TestContext.assertTrue(map.putAll(bulkKeys, bulkVals));
		TestContext.assertEquals(4, map.size());
		TestContext.assertFalse(map.putAll(bulkKeys, bulkVals));
		TestContext.assertFalse(map.putAll((int[]) null, (Object[]) null));
		boolean threw = false;
		try { map.putAll(new int[] { k1 }, bulkVals); } catch(final IllegalArgumentException ex) { threw = true; }
		TestContext.assertTrue(threw);
		final FastIntObjectMap copy = new FastIntObjectMap(map);
		TestContext.assertTrue(map.equals(copy));
		TestContext.assertTrue(copy.equals(map));
		TestContext.assertEquals(map.hashCode(), copy.hashCode());
		TestContext.assertFalse(map.putAll(copy));
		TestContext.assertFalse(map.putAll(map));
		final FastIntObjectMap fromArrays = new FastIntObjectMap(bulkKeys, bulkVals);
		TestContext.assertEquals(2, fromArrays.size());
		TestContext.assertEquals(4, map.keys().length);
		TestContext.assertEquals(4, map.values().length);
		TestContext.assertEquals(4, map.keySet().size());
		try {
			final FastIntObjectMap cloned = (FastIntObjectMap) map.clone();
			TestContext.assertTrue(map.equals(cloned));
			cloned.put(kAbsent, "extra");
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException ex) { TestContext.assertTrue(false); }
		TestContext.assertFalse(map.removeEntry(k1, "wrong"));
		TestContext.assertTrue(map.removeEntry(k1, "v2"));
		TestContext.assertEquals("fb", map.remove(kAbsent, "fb"));
		TestContext.assertEquals("v3", map.remove(k3));
		TestContext.assertTrue(map.removeKey(k2));
		TestContext.assertFalse(map.removeKey(kAbsent));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.putKeyIfAbsent(k2, "v2"));
		final FastIntSet remSet = new FastIntSet(new int[] { k4 });
		TestContext.assertTrue(map.retainAllKeys(remSet));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeAllKeys(remSet));
		TestContext.assertEquals(0, map.size());
	}
	private void checkIntObjectMapChurn() {
		final FastIntObjectMap map = new FastIntObjectMap(16);
		for(int round = 0; round < 256; ++round) {
			for(int i = 0; i < 8; ++i) {
				final int key = (round * 13 + i);
				TestContext.assertTrue(map.putKeyIfAbsent(key, "v" + i));
			}
			for(int i = 0; i < 8; ++i) {
				final int key = (round * 13 + i);
				TestContext.assertTrue(map.removeKey(key));
			}
			TestContext.assertFalse(map.containsKey((round * 13 + 31)));
		}
		TestContext.assertEquals(0, map.size());
		final int keep = 987654321;
		for(int i = 0; i < 50; ++i) { map.put(keep, "x"); }
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeKey(keep));
		TestContext.assertTrue(map.putKeyIfAbsent(7, "a"));
		TestContext.assertTrue(map.putKeyIfAbsent(9, "b"));
		final FastIntIterator it = (FastIntIterator) map.keyIterator();
		TestContext.assertTrue(it.hasNext());
		final int returned = it.next();
		map.ensureCapacity(128);
		final int sizeBeforeRemove = map.size();
		it.remove();
		TestContext.assertFalse(map.containsKey(returned));
		TestContext.assertEquals(sizeBeforeRemove - 1, map.size());
		map.trimToSize();
		TestContext.assertEquals(1, map.size());
	}
	private void checkIntObjectMapEmptyFastPaths() {
		final int[] emptyKeys = new int[0];
		final Object[] emptyVals = new Object[0];
		final FastIntSet emptySet = new FastIntSet();
		final FastIntObjectMap emptySource = new FastIntObjectMap();
		final FastIntObjectMap map = new FastIntObjectMap(16);
		TestContext.assertNull(map.get(7));
		TestContext.assertEquals("fb", map.get(7, "fb"));
		TestContext.assertFalse(map.containsKey(7));
		TestContext.assertFalse(map.containsValue("v"));
		TestContext.assertFalse(map.containsValue(null));
		TestContext.assertNull(map.remove(7));
		TestContext.assertEquals("fb", map.remove(7, "fb"));
		TestContext.assertFalse(map.removeKey(7));
		TestContext.assertFalse(map.removeEntry(7, null));
		TestContext.assertFalse(map.removeAllKeys((int[]) null));
		TestContext.assertFalse(map.removeAllKeys(emptyKeys));
		TestContext.assertFalse(map.removeAllKeys((FastIntSet) null));
		TestContext.assertFalse(map.removeAllKeys(emptySet));
		TestContext.assertFalse(map.retainAllKeys((FastIntSet) null));
		TestContext.assertFalse(map.retainAllKeys(emptySet));
		TestContext.assertFalse(map.putAll((FastIntObjectMap) null));
		TestContext.assertFalse(map.putAll(emptySource));
		TestContext.assertFalse(map.putAll(emptyKeys, emptyVals));
		map.clear();
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertTrue(map.keySet().isEmpty());
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		TestContext.assertTrue(map.putKeyIfAbsent(1, "a"));
		TestContext.assertTrue(map.putKeyIfAbsent(Integer.MAX_VALUE, null));
		TestContext.assertTrue(map.removeKey(1));
		TestContext.assertTrue(map.removeKey(Integer.MAX_VALUE));
		TestContext.assertEquals(0, map.size());
		TestContext.assertFalse(map.containsValue(null));
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		final FastIntObjectMap shared = (FastIntObjectMap) map.shared();
		final FastIntObjectMap unmodifiable = (FastIntObjectMap) map.unmodifiable();
		TestContext.assertEquals("fb", shared.get(7, "fb"));
		TestContext.assertEquals("fb", unmodifiable.get(7, "fb"));
		TestContext.assertFalse(shared.valueIterator().hasNext());
		TestContext.assertFalse(unmodifiable.keyIterator().hasNext());
		shared.clear();
		TestContext.assertTrue(shared.putKeyIfAbsent(7, "ok"));
		TestContext.assertEquals("ok", unmodifiable.get(7));
	}
	private void checkIntObjectMapViews() {
		final FastIntObjectMap source = new FastIntObjectMap();
		source.put(Integer.MIN_VALUE, "v1");
		source.put(1, "v2");
		final FastIntObjectMap shared = (FastIntObjectMap) source.shared();
		final FastIntObjectMap unmodifiable = (FastIntObjectMap) source.unmodifiable();
		final FastIntObjectMap sharedUnmod = (FastIntObjectMap) shared.unmodifiable();
		TestContext.assertTrue(source.equals(shared));
		TestContext.assertTrue(shared.equals(source));
		TestContext.assertTrue(source.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(source));
		TestContext.assertTrue(shared.equals(sharedUnmod));
		TestContext.assertTrue(sharedUnmod.equals(shared));
		TestContext.assertEquals(source.hashCode(), shared.hashCode());
		TestContext.assertEquals(source.hashCode(), unmodifiable.hashCode());
		TestContext.assertEquals(source.hashCode(), sharedUnmod.hashCode());
		final FastIntIterator kit = (FastIntIterator) shared.keyIterator();
		boolean badRemove = false;
		try { kit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		int kCount = 0;
		while(kit.hasNext()) { kit.next(); ++kCount; }
		TestContext.assertEquals(2, kCount);
		boolean noMore = false;
		try { kit.next(); } catch(final NoSuchElementException ex) { noMore = true; }
		TestContext.assertTrue(noMore);
		final Iterator vit = shared.valueIterator();
		TestContext.assertTrue(vit.hasNext());
		TestContext.assertNotNull((String) vit.next());
		shared.ensureCapacity(64);
		vit.remove();
		TestContext.assertEquals(1, unmodifiable.size());
		TestContext.assertEquals(1, sharedUnmod.size());
		badRemove = false;
		try { vit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		final FastIntIterator ukit = (FastIntIterator) unmodifiable.keyIterator();
		ukit.next();
		int rejected = 0;
		try { ukit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		final Iterator uvit = sharedUnmod.valueIterator();
		uvit.next();
		try { uvit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.put(7, "x"); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putIfAbsent(7, "x"); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putKeyIfAbsent(7, "x"); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(new int[] { 7 }, new Object[] { "x" }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(source); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Integer.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Integer.MIN_VALUE, "fb"); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeKey(Integer.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeEntry(Integer.MIN_VALUE, "v1"); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new int[] { Integer.MIN_VALUE }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new FastIntSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.retainAllKeys(new FastIntSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.clear(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.reset(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.trimToSize(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.shared(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		TestContext.assertEquals(19, rejected);
	}
	private void checkLongObjectMapPutGetRemove() {
		final long k1 = Long.MIN_VALUE;
		final long k2 = 0L;
		final long k3 = 1L;
		final long k4 = 0x100000001L;
		final long kAbsent = 424242424242L;
		final FastLongObjectMap map = new FastLongObjectMap();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertNull(map.get(k1));
		TestContext.assertEquals("fb", map.get(k1, "fb"));
		TestContext.assertFalse(map.containsKey(k1));
		TestContext.assertNull(map.put(k1, "v1"));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		TestContext.assertTrue(map.containsValue("v1"));
		TestContext.assertEquals("v1", map.get(k1));
		TestContext.assertEquals("v1", map.put(k1, "v2"));
		TestContext.assertEquals("v2", map.putIfAbsent(k1, "v1"));
		TestContext.assertFalse(map.putKeyIfAbsent(k1, "v1"));
		TestContext.assertEquals("v2", map.get(k1));
		TestContext.assertNull(map.putIfAbsent(k2, null));
		TestContext.assertTrue(map.containsKey(k2));
		TestContext.assertTrue(map.containsValue(null));
		TestContext.assertNull(map.get(k2, "fb"));
		TestContext.assertFalse(map.putKeyIfAbsent(k2, "x"));
		TestContext.assertTrue(map.putKeyIfAbsent(k3, "v3"));
		TestContext.assertTrue(map.removeEntry(k2, null));
		TestContext.assertFalse(map.containsKey(k2));
		final long[] bulkKeys = new long[] { k2, k4 };
		final Object[] bulkVals = new Object[] { null, "v4" };
		TestContext.assertTrue(map.putAll(bulkKeys, bulkVals));
		TestContext.assertEquals(4, map.size());
		TestContext.assertFalse(map.putAll(bulkKeys, bulkVals));
		TestContext.assertFalse(map.putAll((long[]) null, (Object[]) null));
		boolean threw = false;
		try { map.putAll(new long[] { k1 }, bulkVals); } catch(final IllegalArgumentException ex) { threw = true; }
		TestContext.assertTrue(threw);
		final FastLongObjectMap copy = new FastLongObjectMap(map);
		TestContext.assertTrue(map.equals(copy));
		TestContext.assertTrue(copy.equals(map));
		TestContext.assertEquals(map.hashCode(), copy.hashCode());
		TestContext.assertFalse(map.putAll(copy));
		TestContext.assertFalse(map.putAll(map));
		final FastLongObjectMap fromArrays = new FastLongObjectMap(bulkKeys, bulkVals);
		TestContext.assertEquals(2, fromArrays.size());
		TestContext.assertEquals(4, map.keys().length);
		TestContext.assertEquals(4, map.values().length);
		TestContext.assertEquals(4, map.keySet().size());
		try {
			final FastLongObjectMap cloned = (FastLongObjectMap) map.clone();
			TestContext.assertTrue(map.equals(cloned));
			cloned.put(kAbsent, "extra");
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException ex) { TestContext.assertTrue(false); }
		TestContext.assertFalse(map.removeEntry(k1, "wrong"));
		TestContext.assertTrue(map.removeEntry(k1, "v2"));
		TestContext.assertEquals("fb", map.remove(kAbsent, "fb"));
		TestContext.assertEquals("v3", map.remove(k3));
		TestContext.assertTrue(map.removeKey(k2));
		TestContext.assertFalse(map.removeKey(kAbsent));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.putKeyIfAbsent(k2, "v2"));
		final FastLongSet remSet = new FastLongSet(new long[] { k4 });
		TestContext.assertTrue(map.retainAllKeys(remSet));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeAllKeys(remSet));
		TestContext.assertEquals(0, map.size());
	}
	private void checkLongObjectMapChurn() {
		final FastLongObjectMap map = new FastLongObjectMap(16);
		for(int round = 0; round < 256; ++round) {
			for(int i = 0; i < 8; ++i) {
				final long key = (round * 13L + i);
				TestContext.assertTrue(map.putKeyIfAbsent(key, "v" + i));
			}
			for(int i = 0; i < 8; ++i) {
				final long key = (round * 13L + i);
				TestContext.assertTrue(map.removeKey(key));
			}
			TestContext.assertFalse(map.containsKey((round * 13L + 31L)));
		}
		TestContext.assertEquals(0, map.size());
		final long keep = 9876543210123L;
		for(int i = 0; i < 50; ++i) { map.put(keep, "x"); }
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.removeKey(keep));
		TestContext.assertTrue(map.putKeyIfAbsent(7L, "a"));
		TestContext.assertTrue(map.putKeyIfAbsent(9L, "b"));
		final FastLongIterator it = (FastLongIterator) map.keyIterator();
		TestContext.assertTrue(it.hasNext());
		final long returned = it.next();
		map.ensureCapacity(128);
		final int sizeBeforeRemove = map.size();
		it.remove();
		TestContext.assertFalse(map.containsKey(returned));
		TestContext.assertEquals(sizeBeforeRemove - 1, map.size());
		map.trimToSize();
		TestContext.assertEquals(1, map.size());
	}
	private void checkLongObjectMapEmptyFastPaths() {
		final long[] emptyKeys = new long[0];
		final Object[] emptyVals = new Object[0];
		final FastLongSet emptySet = new FastLongSet();
		final FastLongObjectMap emptySource = new FastLongObjectMap();
		final FastLongObjectMap map = new FastLongObjectMap(16);
		TestContext.assertNull(map.get(7L));
		TestContext.assertEquals("fb", map.get(7L, "fb"));
		TestContext.assertFalse(map.containsKey(7L));
		TestContext.assertFalse(map.containsValue("v"));
		TestContext.assertFalse(map.containsValue(null));
		TestContext.assertNull(map.remove(7L));
		TestContext.assertEquals("fb", map.remove(7L, "fb"));
		TestContext.assertFalse(map.removeKey(7L));
		TestContext.assertFalse(map.removeEntry(7L, null));
		TestContext.assertFalse(map.removeAllKeys((long[]) null));
		TestContext.assertFalse(map.removeAllKeys(emptyKeys));
		TestContext.assertFalse(map.removeAllKeys((FastLongSet) null));
		TestContext.assertFalse(map.removeAllKeys(emptySet));
		TestContext.assertFalse(map.retainAllKeys((FastLongSet) null));
		TestContext.assertFalse(map.retainAllKeys(emptySet));
		TestContext.assertFalse(map.putAll((FastLongObjectMap) null));
		TestContext.assertFalse(map.putAll(emptySource));
		TestContext.assertFalse(map.putAll(emptyKeys, emptyVals));
		map.clear();
		TestContext.assertEquals(0, map.keys().length);
		TestContext.assertEquals(0, map.values().length);
		TestContext.assertTrue(map.keySet().isEmpty());
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		TestContext.assertFalse(map.keyIterator().hasNext());
		TestContext.assertFalse(map.valueIterator().hasNext());
		TestContext.assertTrue(map.putKeyIfAbsent(1L, "a"));
		TestContext.assertTrue(map.putKeyIfAbsent(0x100000001L, null));
		TestContext.assertTrue(map.removeKey(1L));
		TestContext.assertTrue(map.removeKey(0x100000001L));
		TestContext.assertEquals(0, map.size());
		TestContext.assertFalse(map.containsValue(null));
		TestContext.assertEquals(0, map.hashCode());
		TestContext.assertEquals("{}", map.toString());
		final FastLongObjectMap shared = (FastLongObjectMap) map.shared();
		final FastLongObjectMap unmodifiable = (FastLongObjectMap) map.unmodifiable();
		TestContext.assertEquals("fb", shared.get(7L, "fb"));
		TestContext.assertEquals("fb", unmodifiable.get(7L, "fb"));
		TestContext.assertFalse(shared.valueIterator().hasNext());
		TestContext.assertFalse(unmodifiable.keyIterator().hasNext());
		shared.clear();
		TestContext.assertTrue(shared.putKeyIfAbsent(7L, "ok"));
		TestContext.assertEquals("ok", unmodifiable.get(7L));
	}
	private void checkLongObjectMapViews() {
		final FastLongObjectMap source = new FastLongObjectMap();
		source.put(Long.MIN_VALUE, "v1");
		source.put(1L, "v2");
		final FastLongObjectMap shared = (FastLongObjectMap) source.shared();
		final FastLongObjectMap unmodifiable = (FastLongObjectMap) source.unmodifiable();
		final FastLongObjectMap sharedUnmod = (FastLongObjectMap) shared.unmodifiable();
		TestContext.assertTrue(source.equals(shared));
		TestContext.assertTrue(shared.equals(source));
		TestContext.assertTrue(source.equals(unmodifiable));
		TestContext.assertTrue(unmodifiable.equals(source));
		TestContext.assertTrue(shared.equals(sharedUnmod));
		TestContext.assertTrue(sharedUnmod.equals(shared));
		TestContext.assertEquals(source.hashCode(), shared.hashCode());
		TestContext.assertEquals(source.hashCode(), unmodifiable.hashCode());
		TestContext.assertEquals(source.hashCode(), sharedUnmod.hashCode());
		final FastLongIterator kit = (FastLongIterator) shared.keyIterator();
		boolean badRemove = false;
		try { kit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		int kCount = 0;
		while(kit.hasNext()) { kit.next(); ++kCount; }
		TestContext.assertEquals(2, kCount);
		boolean noMore = false;
		try { kit.next(); } catch(final NoSuchElementException ex) { noMore = true; }
		TestContext.assertTrue(noMore);
		final Iterator vit = shared.valueIterator();
		TestContext.assertTrue(vit.hasNext());
		TestContext.assertNotNull((String) vit.next());
		shared.ensureCapacity(64);
		vit.remove();
		TestContext.assertEquals(1, unmodifiable.size());
		TestContext.assertEquals(1, sharedUnmod.size());
		badRemove = false;
		try { vit.remove(); } catch(final IllegalStateException ex) { badRemove = true; }
		TestContext.assertTrue(badRemove);
		final FastLongIterator ukit = (FastLongIterator) unmodifiable.keyIterator();
		ukit.next();
		int rejected = 0;
		try { ukit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		final Iterator uvit = sharedUnmod.valueIterator();
		uvit.next();
		try { uvit.remove(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.put(7L, "x"); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putIfAbsent(7L, "x"); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putKeyIfAbsent(7L, "x"); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(new long[] { 7L }, new Object[] { "x" }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.putAll(source); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Long.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.remove(Long.MIN_VALUE, "fb"); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeKey(Long.MIN_VALUE); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeEntry(Long.MIN_VALUE, "v1"); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new long[] { Long.MIN_VALUE }); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.removeAllKeys(new FastLongSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.retainAllKeys(new FastLongSet()); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.clear(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.reset(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.trimToSize(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++rejected; }
		try { unmodifiable.shared(); } catch(final UnsupportedOperationException ex) { ++rejected; }
		TestContext.assertEquals(19, rejected);
	}
	private void checkMapEdgeSemantics() {
		final FastIntFloatMap intFloats = new FastIntFloatMap();
		intFloats.put(1, Float.NaN);
		intFloats.put(2, 0.0f);
		intFloats.put(3, -0.0f);
		TestContext.assertTrue(intFloats.containsValue(Float.intBitsToFloat(0x7f800001)));
		TestContext.assertTrue(intFloats.removeEntry(1, Float.intBitsToFloat(0x7f800001)));
		TestContext.assertFalse(intFloats.removeEntry(2, -0.0f));
		TestContext.assertTrue(intFloats.removeEntry(2, 0.0f));
		TestContext.assertEquals(1, intFloats.size());

		final FastLongDoubleMap longDoubles = new FastLongDoubleMap();
		longDoubles.put(0x100000001L, Double.NaN);
		longDoubles.put(0x200000001L, 0.0);
		longDoubles.put(1L, -0.0);
		TestContext.assertEquals(3, longDoubles.size());
		TestContext.assertTrue(longDoubles.containsValue(Double.longBitsToDouble(0x7ff0000000000001L)));
		TestContext.assertTrue(longDoubles.removeEntry(0x100000001L, Double.longBitsToDouble(0x7ff0000000000001L)));
		TestContext.assertFalse(longDoubles.removeEntry(0x200000001L, -0.0));
		TestContext.assertTrue(longDoubles.removeEntry(1L, -0.0));
		TestContext.assertEquals(1, longDoubles.size());

		final FastIntObjectMap selfIntMap = new FastIntObjectMap();
		selfIntMap.put(1, selfIntMap);
		TestContext.assertTrue(selfIntMap.toString().indexOf("(this Map)") >= 0);
		TestContext.assertEquals(1, selfIntMap.hashCode());
		selfIntMap.clear();
		TestContext.assertEquals(0, selfIntMap.size());

		final FastLongObjectMap selfLongMap = new FastLongObjectMap();
		selfLongMap.put(0x100000000L, selfLongMap);
		selfLongMap.put(0L, "zero");
		TestContext.assertEquals(2, selfLongMap.size());
		TestContext.assertTrue(selfLongMap.toString().indexOf("(this Map)") >= 0);
		TestContext.assertEquals(1 + "zero".hashCode(), selfLongMap.hashCode());
		selfLongMap.clear();
		TestContext.assertEquals(0, selfLongMap.size());
	}
	private void checkIntBooleanMapEntrySet() {
		final int k1 = Integer.MIN_VALUE;
		final int k2 = 1;
		final int k3 = 42;
		final int kAbsent = 9999;
		final boolean v1 = true;
		final boolean v2 = false;
		final boolean v3 = true;
		final boolean vUpd1 = false;
		final boolean vUpd2 = true;
		final boolean wrongVal = false;
		final FastIntBooleanMap empty = new FastIntBooleanMap();
		final FastIntBooleanMap.EntrySet emptyEs = empty.entrySet();
		TestContext.assertTrue(emptyEs == empty.entrySet());
		TestContext.assertTrue(emptyEs.isEmpty());
		TestContext.assertEquals(0, emptyEs.size());
		TestContext.assertFalse(emptyEs.contains(k1, v1));
		final FastIntBooleanMap.EntryIterator emptyIt = emptyEs.iterator();
		TestContext.assertFalse(emptyIt.hasNext());
		TestContext.assertFalse(empty.entryIterator().hasNext());
		boolean noMoreEmpty = false;
		try { emptyIt.next(); } catch(final NoSuchElementException ex) { noMoreEmpty = true; }
		TestContext.assertTrue(noMoreEmpty);
		final FastIntBooleanMap.Entry uninitEntry = (FastIntBooleanMap.Entry) emptyIt;
		TestContext.assertTrue(uninitEntry.equals(uninitEntry));
		TestContext.assertFalse(uninitEntry.equals(null));
		uninitEntry.hashCode();
		TestContext.assertNotNull(uninitEntry.toString());
		int badBeforeNext = 0;
		try { uninitEntry.getKey(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.getValue(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.setValue(v1); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { emptyIt.remove(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		TestContext.assertEquals(4, badBeforeNext);
		empty.put(k1, v1);
		TestContext.assertTrue(empty.removeKey(k1));
		final FastIntBooleanMap.EntryIterator tombIt = empty.entryIterator();
		TestContext.assertFalse(tombIt.hasNext());
		boolean noMoreTomb = false;
		try { tombIt.next(); } catch(final NoSuchElementException ex) { noMoreTomb = true; }
		TestContext.assertTrue(noMoreTomb);
		final FastIntBooleanMap sharedEmpty = (FastIntBooleanMap) empty.shared();
		TestContext.assertTrue(sharedEmpty.entrySet() == sharedEmpty.entrySet());
		TestContext.assertFalse(sharedEmpty.entrySet().iterator().hasNext());
		TestContext.assertFalse(sharedEmpty.entryIterator().hasNext());
		final FastIntBooleanMap map = new FastIntBooleanMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastIntBooleanMap.EntrySet es = map.entrySet();
		TestContext.assertTrue(es == map.entrySet());
		TestContext.assertEquals(3, es.size());
		TestContext.assertFalse(es.isEmpty());
		TestContext.assertTrue(map.containsEntry(k1, v1));
		TestContext.assertTrue(map.containsEntry(k2, v2));
		TestContext.assertTrue(map.containsEntry(k3, v3));
		TestContext.assertFalse(map.containsEntry(k1, wrongVal));
		TestContext.assertFalse(map.containsEntry(kAbsent, v1));
		TestContext.assertFalse(map.containsEntry(kAbsent, v2));
		TestContext.assertTrue(es.contains(k1, v1));
		TestContext.assertTrue(es.contains(k2, v2));
		TestContext.assertFalse(es.contains(k1, wrongVal));
		TestContext.assertFalse(es.contains(kAbsent, v1));
		final FastIntBooleanMap unmod = (FastIntBooleanMap) map.unmodifiable();
		final FastIntBooleanMap shared = (FastIntBooleanMap) map.shared();
		final FastIntBooleanMap sharedUnmod = (FastIntBooleanMap) shared.unmodifiable();
		TestContext.assertTrue(unmod == map.unmodifiable());
		TestContext.assertTrue(sharedUnmod == shared.unmodifiable());
		TestContext.assertTrue(unmod.entrySet() == unmod.entrySet());
		TestContext.assertTrue(shared.entrySet() == shared.entrySet());
		TestContext.assertTrue(sharedUnmod.entrySet() == sharedUnmod.entrySet());
		TestContext.assertTrue(es.equals(es));
		TestContext.assertFalse(es.equals(null));
		TestContext.assertTrue(es.equals(unmod.entrySet()));
		TestContext.assertTrue(unmod.entrySet().equals(es));
		TestContext.assertTrue(es.equals(shared.entrySet()));
		TestContext.assertTrue(shared.entrySet().equals(es));
		TestContext.assertTrue(sharedUnmod.entrySet().equals(es));
		TestContext.assertEquals(map.hashCode(), es.hashCode());
		TestContext.assertEquals(map.hashCode(), unmod.entrySet().hashCode());
		TestContext.assertEquals(map.hashCode(), shared.entrySet().hashCode());
		TestContext.assertEquals(map.toString(), es.toString());
		TestContext.assertEquals(map.toString(), unmod.entrySet().toString());
		TestContext.assertTrue(unmod.containsEntry(k1, v1));
		TestContext.assertFalse(unmod.containsEntry(k1, wrongVal));
		TestContext.assertTrue(shared.containsEntry(k2, v2));
		TestContext.assertFalse(shared.containsEntry(kAbsent, v2));
		TestContext.assertTrue(sharedUnmod.containsEntry(k3, v3));
		final FastIntBooleanMap.EntryIterator scan = es.iterator();
		FastIntBooleanMap.Entry firstFlyweight = null;
		int count = 0;
		while(scan.hasNext()) {
			final FastIntBooleanMap.Entry entry = scan.next();
			if(firstFlyweight == null) {
				firstFlyweight = entry;
			}
			else {
				TestContext.assertTrue(firstFlyweight == entry);
			}
			TestContext.assertTrue(entry.equals(entry));
			entry.hashCode();
			TestContext.assertEquals(entry.getKey() + "=" + entry.getValue(), entry.toString());
			TestContext.assertTrue(map.containsEntry(entry.getKey(), entry.getValue()));
			++count;
		}
		TestContext.assertEquals(3, count);
		final FastIntBooleanMap.EntryIterator it = map.entryIterator();
		TestContext.assertTrue(it.hasNext());
		final FastIntBooleanMap.Entry pair = it.next();
		final int curKey = pair.getKey();
		map.put(curKey, vUpd1);
		TestContext.assertTrue((pair.getValue()) == (vUpd1));
		map.ensureCapacity(128);
		final boolean prevVal = pair.setValue(vUpd2);
		TestContext.assertTrue((prevVal) == (vUpd1));
		TestContext.assertTrue((pair.getValue()) == (vUpd2));
		TestContext.assertTrue(map.containsEntry(curKey, vUpd2));
		it.next();
		final int remKey = pair.getKey();
		map.ensureCapacity(256);
		it.remove();
		TestContext.assertFalse(map.containsKey(remKey));
		TestContext.assertEquals(2, map.size());
		boolean doubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { doubleRem = true; }
		TestContext.assertTrue(doubleRem);
		TestContext.assertEquals(remKey, pair.getKey());
		final boolean detachedPrev = pair.setValue(v1);
		TestContext.assertFalse(map.containsKey(remKey));
		it.next();
		final int extKey = pair.getKey();
		final boolean extOrig = pair.getValue();
		TestContext.assertTrue(map.removeKey(extKey));
		TestContext.assertEquals(1, map.size());
		final boolean extCur = pair.getValue();
		TestContext.assertTrue((extCur) == (extOrig));
		final boolean extDetPrev = pair.setValue(vUpd1);
		TestContext.assertTrue((extDetPrev) == (extOrig));
		TestContext.assertFalse(map.containsKey(extKey));
		it.remove();
		TestContext.assertEquals(1, map.size());
		boolean extDoubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { extDoubleRem = true; }
		TestContext.assertTrue(extDoubleRem);
		TestContext.assertFalse(es.remove(curKey, wrongVal));
		TestContext.assertEquals(1, es.size());
		TestContext.assertTrue(es.remove(curKey, vUpd2));
		TestContext.assertTrue(es.isEmpty());
		TestContext.assertEquals(0, map.size());
		map.put(k1, v1);
		TestContext.assertEquals(1, map.size());
		es.clear();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(es.isEmpty());
		final FastIntBooleanMap backing = new FastIntBooleanMap();
		backing.put(k1, v1);
		backing.put(k2, v2);
		backing.put(k3, v3);
		final FastIntBooleanMap bUnmod = (FastIntBooleanMap) backing.unmodifiable();
		final FastIntBooleanMap bShared = (FastIntBooleanMap) backing.shared();
		final FastIntBooleanMap bSharedUnmod = (FastIntBooleanMap) bShared.unmodifiable();
		final FastIntBooleanMap.EntrySet uEs = bUnmod.entrySet();
		final FastIntBooleanMap.EntrySet sEs = bShared.entrySet();
		final FastIntBooleanMap.EntrySet suEs = bSharedUnmod.entrySet();
		TestContext.assertTrue(uEs == bUnmod.entrySet());
		TestContext.assertTrue(sEs == bShared.entrySet());
		TestContext.assertTrue(suEs == bSharedUnmod.entrySet());
		for(int pass = 0; pass < 2; ++pass) {
			StackContext.enter();
			try {
				int scCount = 0;
				final FastIntBooleanMap.EntryIterator pIt = backing.entrySet().iterator();
				while(pIt.hasNext()) { final FastIntBooleanMap.Entry pE = pIt.next(); TestContext.assertTrue(backing.containsEntry(pE.getKey(), pE.getValue())); ++scCount; }
				TestContext.assertEquals(3, scCount);
				int scShort = 0;
				final FastIntBooleanMap.EntryIterator pShort = backing.entryIterator();
				while(pShort.hasNext()) { pShort.next(); ++scShort; }
				TestContext.assertEquals(3, scShort);
				int uCount = 0;
				final FastIntBooleanMap.EntryIterator puIt = uEs.iterator();
				while(puIt.hasNext()) { puIt.next(); ++uCount; }
				TestContext.assertEquals(3, uCount);
				int sCount = 0;
				final FastIntBooleanMap.EntryIterator psIt = sEs.iterator();
				while(psIt.hasNext()) { psIt.next(); ++sCount; }
				TestContext.assertEquals(3, sCount);
				int suCount = 0;
				final FastIntBooleanMap.EntryIterator psuIt = bSharedUnmod.entryIterator();
				while(psuIt.hasNext()) { psuIt.next(); ++suCount; }
				TestContext.assertEquals(3, suCount);
			}
			finally {
				StackContext.exit();
			}
		}
		final FastIntBooleanMap.EntryIterator sit = sEs.iterator();
		final FastIntBooleanMap.Entry sPair = sit.next();
		final int sk1 = sPair.getKey();
		bShared.put(sk1, vUpd1);
		bShared.ensureCapacity(128);
		sPair.setValue(vUpd2);
		TestContext.assertTrue((sPair.getValue()) == (vUpd2));
		TestContext.assertTrue(bShared.containsEntry(sk1, vUpd2));
		sit.remove();
		TestContext.assertFalse(bShared.containsKey(sk1));
		bShared.put(sk1, v1);
		final FastIntBooleanMap.EntryIterator uit = uEs.iterator();
		int unmodReject = 0;
		try { uEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uEs.clear(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { ((FastIntBooleanMap.Entry) uit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		final FastIntBooleanMap.Entry uPair = uit.next();
		TestContext.assertTrue((uPair.getValue()) == (backing.get(uPair.getKey())));
		try { uPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		TestContext.assertEquals(6, unmodReject);
		final FastIntBooleanMap.EntryIterator suit = suEs.iterator();
		int sUnmodReject = 0;
		try { suEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suEs.clear(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { ((FastIntBooleanMap.Entry) suit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		final FastIntBooleanMap.Entry suPair = suit.next();
		TestContext.assertTrue((suPair.getValue()) == (bShared.get(suPair.getKey())));
		try { suPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		TestContext.assertEquals(6, sUnmodReject);
		final FastIntBooleanMap copiedFromUnmod = new FastIntBooleanMap();
		TestContext.assertTrue(copiedFromUnmod.putAll(bUnmod));
		TestContext.assertTrue(copiedFromUnmod.equals(backing));
		final FastIntBooleanMap copiedFromShared = new FastIntBooleanMap();
		TestContext.assertTrue(copiedFromShared.putAll(bShared));
		TestContext.assertTrue(copiedFromShared.equals(backing));
		TestContext.assertFalse(backing.putAll(bUnmod));
		TestContext.assertFalse(backing.putAll(bShared));
		TestContext.assertFalse(bShared.putAll(bSharedUnmod));
		try {
			final FastIntBooleanMap clonedMap = (FastIntBooleanMap) backing.clone();
			TestContext.assertTrue(clonedMap.unmodifiable() != bUnmod);
			TestContext.assertTrue(clonedMap.entrySet() != backing.entrySet());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkIntByteMapEntrySet() {
		final int k1 = Integer.MIN_VALUE;
		final int k2 = 1;
		final int k3 = 42;
		final int kAbsent = 9999;
		final byte v1 = (byte) -128;
		final byte v2 = (byte) 0;
		final byte v3 = (byte) 127;
		final byte vUpd1 = (byte) 42;
		final byte vUpd2 = (byte) -7;
		final byte wrongVal = (byte) 11;
		final FastIntByteMap empty = new FastIntByteMap();
		final FastIntByteMap.EntrySet emptyEs = empty.entrySet();
		TestContext.assertTrue(emptyEs == empty.entrySet());
		TestContext.assertTrue(emptyEs.isEmpty());
		TestContext.assertEquals(0, emptyEs.size());
		TestContext.assertFalse(emptyEs.contains(k1, v1));
		final FastIntByteMap.EntryIterator emptyIt = emptyEs.iterator();
		TestContext.assertFalse(emptyIt.hasNext());
		TestContext.assertFalse(empty.entryIterator().hasNext());
		boolean noMoreEmpty = false;
		try { emptyIt.next(); } catch(final NoSuchElementException ex) { noMoreEmpty = true; }
		TestContext.assertTrue(noMoreEmpty);
		final FastIntByteMap.Entry uninitEntry = (FastIntByteMap.Entry) emptyIt;
		TestContext.assertTrue(uninitEntry.equals(uninitEntry));
		TestContext.assertFalse(uninitEntry.equals(null));
		uninitEntry.hashCode();
		TestContext.assertNotNull(uninitEntry.toString());
		int badBeforeNext = 0;
		try { uninitEntry.getKey(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.getValue(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.setValue(v1); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { emptyIt.remove(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		TestContext.assertEquals(4, badBeforeNext);
		empty.put(k1, v1);
		TestContext.assertTrue(empty.removeKey(k1));
		final FastIntByteMap.EntryIterator tombIt = empty.entryIterator();
		TestContext.assertFalse(tombIt.hasNext());
		boolean noMoreTomb = false;
		try { tombIt.next(); } catch(final NoSuchElementException ex) { noMoreTomb = true; }
		TestContext.assertTrue(noMoreTomb);
		final FastIntByteMap sharedEmpty = (FastIntByteMap) empty.shared();
		TestContext.assertTrue(sharedEmpty.entrySet() == sharedEmpty.entrySet());
		TestContext.assertFalse(sharedEmpty.entrySet().iterator().hasNext());
		TestContext.assertFalse(sharedEmpty.entryIterator().hasNext());
		final FastIntByteMap map = new FastIntByteMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastIntByteMap.EntrySet es = map.entrySet();
		TestContext.assertTrue(es == map.entrySet());
		TestContext.assertEquals(3, es.size());
		TestContext.assertFalse(es.isEmpty());
		TestContext.assertTrue(map.containsEntry(k1, v1));
		TestContext.assertTrue(map.containsEntry(k2, v2));
		TestContext.assertTrue(map.containsEntry(k3, v3));
		TestContext.assertFalse(map.containsEntry(k1, wrongVal));
		TestContext.assertFalse(map.containsEntry(kAbsent, v1));
		TestContext.assertFalse(map.containsEntry(kAbsent, v2));
		TestContext.assertTrue(es.contains(k1, v1));
		TestContext.assertTrue(es.contains(k2, v2));
		TestContext.assertFalse(es.contains(k1, wrongVal));
		TestContext.assertFalse(es.contains(kAbsent, v1));
		final FastIntByteMap unmod = (FastIntByteMap) map.unmodifiable();
		final FastIntByteMap shared = (FastIntByteMap) map.shared();
		final FastIntByteMap sharedUnmod = (FastIntByteMap) shared.unmodifiable();
		TestContext.assertTrue(unmod == map.unmodifiable());
		TestContext.assertTrue(sharedUnmod == shared.unmodifiable());
		TestContext.assertTrue(unmod.entrySet() == unmod.entrySet());
		TestContext.assertTrue(shared.entrySet() == shared.entrySet());
		TestContext.assertTrue(sharedUnmod.entrySet() == sharedUnmod.entrySet());
		TestContext.assertTrue(es.equals(es));
		TestContext.assertFalse(es.equals(null));
		TestContext.assertTrue(es.equals(unmod.entrySet()));
		TestContext.assertTrue(unmod.entrySet().equals(es));
		TestContext.assertTrue(es.equals(shared.entrySet()));
		TestContext.assertTrue(shared.entrySet().equals(es));
		TestContext.assertTrue(sharedUnmod.entrySet().equals(es));
		TestContext.assertEquals(map.hashCode(), es.hashCode());
		TestContext.assertEquals(map.hashCode(), unmod.entrySet().hashCode());
		TestContext.assertEquals(map.hashCode(), shared.entrySet().hashCode());
		TestContext.assertEquals(map.toString(), es.toString());
		TestContext.assertEquals(map.toString(), unmod.entrySet().toString());
		TestContext.assertTrue(unmod.containsEntry(k1, v1));
		TestContext.assertFalse(unmod.containsEntry(k1, wrongVal));
		TestContext.assertTrue(shared.containsEntry(k2, v2));
		TestContext.assertFalse(shared.containsEntry(kAbsent, v2));
		TestContext.assertTrue(sharedUnmod.containsEntry(k3, v3));
		final FastIntByteMap.EntryIterator scan = es.iterator();
		FastIntByteMap.Entry firstFlyweight = null;
		int count = 0;
		while(scan.hasNext()) {
			final FastIntByteMap.Entry entry = scan.next();
			if(firstFlyweight == null) {
				firstFlyweight = entry;
			}
			else {
				TestContext.assertTrue(firstFlyweight == entry);
			}
			TestContext.assertTrue(entry.equals(entry));
			entry.hashCode();
			TestContext.assertEquals(entry.getKey() + "=" + entry.getValue(), entry.toString());
			TestContext.assertTrue(map.containsEntry(entry.getKey(), entry.getValue()));
			++count;
		}
		TestContext.assertEquals(3, count);
		final FastIntByteMap.EntryIterator it = map.entryIterator();
		TestContext.assertTrue(it.hasNext());
		final FastIntByteMap.Entry pair = it.next();
		final int curKey = pair.getKey();
		map.put(curKey, vUpd1);
		TestContext.assertTrue((pair.getValue()) == (vUpd1));
		map.ensureCapacity(128);
		final byte prevVal = pair.setValue(vUpd2);
		TestContext.assertTrue((prevVal) == (vUpd1));
		TestContext.assertTrue((pair.getValue()) == (vUpd2));
		TestContext.assertTrue(map.containsEntry(curKey, vUpd2));
		it.next();
		final int remKey = pair.getKey();
		map.ensureCapacity(256);
		it.remove();
		TestContext.assertFalse(map.containsKey(remKey));
		TestContext.assertEquals(2, map.size());
		boolean doubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { doubleRem = true; }
		TestContext.assertTrue(doubleRem);
		TestContext.assertEquals(remKey, pair.getKey());
		final byte detachedPrev = pair.setValue(v1);
		TestContext.assertFalse(map.containsKey(remKey));
		it.next();
		final int extKey = pair.getKey();
		final byte extOrig = pair.getValue();
		TestContext.assertTrue(map.removeKey(extKey));
		TestContext.assertEquals(1, map.size());
		final byte extCur = pair.getValue();
		TestContext.assertTrue((extCur) == (extOrig));
		final byte extDetPrev = pair.setValue(vUpd1);
		TestContext.assertTrue((extDetPrev) == (extOrig));
		TestContext.assertFalse(map.containsKey(extKey));
		it.remove();
		TestContext.assertEquals(1, map.size());
		boolean extDoubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { extDoubleRem = true; }
		TestContext.assertTrue(extDoubleRem);
		TestContext.assertFalse(es.remove(curKey, wrongVal));
		TestContext.assertEquals(1, es.size());
		TestContext.assertTrue(es.remove(curKey, vUpd2));
		TestContext.assertTrue(es.isEmpty());
		TestContext.assertEquals(0, map.size());
		map.put(k1, v1);
		TestContext.assertEquals(1, map.size());
		es.clear();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(es.isEmpty());
		final FastIntByteMap backing = new FastIntByteMap();
		backing.put(k1, v1);
		backing.put(k2, v2);
		backing.put(k3, v3);
		final FastIntByteMap bUnmod = (FastIntByteMap) backing.unmodifiable();
		final FastIntByteMap bShared = (FastIntByteMap) backing.shared();
		final FastIntByteMap bSharedUnmod = (FastIntByteMap) bShared.unmodifiable();
		final FastIntByteMap.EntrySet uEs = bUnmod.entrySet();
		final FastIntByteMap.EntrySet sEs = bShared.entrySet();
		final FastIntByteMap.EntrySet suEs = bSharedUnmod.entrySet();
		TestContext.assertTrue(uEs == bUnmod.entrySet());
		TestContext.assertTrue(sEs == bShared.entrySet());
		TestContext.assertTrue(suEs == bSharedUnmod.entrySet());
		for(int pass = 0; pass < 2; ++pass) {
			StackContext.enter();
			try {
				int scCount = 0;
				final FastIntByteMap.EntryIterator pIt = backing.entrySet().iterator();
				while(pIt.hasNext()) { final FastIntByteMap.Entry pE = pIt.next(); TestContext.assertTrue(backing.containsEntry(pE.getKey(), pE.getValue())); ++scCount; }
				TestContext.assertEquals(3, scCount);
				int scShort = 0;
				final FastIntByteMap.EntryIterator pShort = backing.entryIterator();
				while(pShort.hasNext()) { pShort.next(); ++scShort; }
				TestContext.assertEquals(3, scShort);
				int uCount = 0;
				final FastIntByteMap.EntryIterator puIt = uEs.iterator();
				while(puIt.hasNext()) { puIt.next(); ++uCount; }
				TestContext.assertEquals(3, uCount);
				int sCount = 0;
				final FastIntByteMap.EntryIterator psIt = sEs.iterator();
				while(psIt.hasNext()) { psIt.next(); ++sCount; }
				TestContext.assertEquals(3, sCount);
				int suCount = 0;
				final FastIntByteMap.EntryIterator psuIt = bSharedUnmod.entryIterator();
				while(psuIt.hasNext()) { psuIt.next(); ++suCount; }
				TestContext.assertEquals(3, suCount);
			}
			finally {
				StackContext.exit();
			}
		}
		final FastIntByteMap.EntryIterator sit = sEs.iterator();
		final FastIntByteMap.Entry sPair = sit.next();
		final int sk1 = sPair.getKey();
		bShared.put(sk1, vUpd1);
		bShared.ensureCapacity(128);
		sPair.setValue(vUpd2);
		TestContext.assertTrue((sPair.getValue()) == (vUpd2));
		TestContext.assertTrue(bShared.containsEntry(sk1, vUpd2));
		sit.remove();
		TestContext.assertFalse(bShared.containsKey(sk1));
		bShared.put(sk1, v1);
		final FastIntByteMap.EntryIterator uit = uEs.iterator();
		int unmodReject = 0;
		try { uEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uEs.clear(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { ((FastIntByteMap.Entry) uit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		final FastIntByteMap.Entry uPair = uit.next();
		TestContext.assertTrue((uPair.getValue()) == (backing.get(uPair.getKey())));
		try { uPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		TestContext.assertEquals(6, unmodReject);
		final FastIntByteMap.EntryIterator suit = suEs.iterator();
		int sUnmodReject = 0;
		try { suEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suEs.clear(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { ((FastIntByteMap.Entry) suit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		final FastIntByteMap.Entry suPair = suit.next();
		TestContext.assertTrue((suPair.getValue()) == (bShared.get(suPair.getKey())));
		try { suPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		TestContext.assertEquals(6, sUnmodReject);
		final FastIntByteMap copiedFromUnmod = new FastIntByteMap();
		TestContext.assertTrue(copiedFromUnmod.putAll(bUnmod));
		TestContext.assertTrue(copiedFromUnmod.equals(backing));
		final FastIntByteMap copiedFromShared = new FastIntByteMap();
		TestContext.assertTrue(copiedFromShared.putAll(bShared));
		TestContext.assertTrue(copiedFromShared.equals(backing));
		TestContext.assertFalse(backing.putAll(bUnmod));
		TestContext.assertFalse(backing.putAll(bShared));
		TestContext.assertFalse(bShared.putAll(bSharedUnmod));
		try {
			final FastIntByteMap clonedMap = (FastIntByteMap) backing.clone();
			TestContext.assertTrue(clonedMap.unmodifiable() != bUnmod);
			TestContext.assertTrue(clonedMap.entrySet() != backing.entrySet());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkIntCharMapEntrySet() {
		final int k1 = Integer.MIN_VALUE;
		final int k2 = 1;
		final int k3 = 42;
		final int kAbsent = 9999;
		final char v1 = '\u0000';
		final char v2 = 'A';
		final char v3 = '\uffff';
		final char vUpd1 = 'Z';
		final char vUpd2 = 'q';
		final char wrongVal = '?';
		final FastIntCharMap empty = new FastIntCharMap();
		final FastIntCharMap.EntrySet emptyEs = empty.entrySet();
		TestContext.assertTrue(emptyEs == empty.entrySet());
		TestContext.assertTrue(emptyEs.isEmpty());
		TestContext.assertEquals(0, emptyEs.size());
		TestContext.assertFalse(emptyEs.contains(k1, v1));
		final FastIntCharMap.EntryIterator emptyIt = emptyEs.iterator();
		TestContext.assertFalse(emptyIt.hasNext());
		TestContext.assertFalse(empty.entryIterator().hasNext());
		boolean noMoreEmpty = false;
		try { emptyIt.next(); } catch(final NoSuchElementException ex) { noMoreEmpty = true; }
		TestContext.assertTrue(noMoreEmpty);
		final FastIntCharMap.Entry uninitEntry = (FastIntCharMap.Entry) emptyIt;
		TestContext.assertTrue(uninitEntry.equals(uninitEntry));
		TestContext.assertFalse(uninitEntry.equals(null));
		uninitEntry.hashCode();
		TestContext.assertNotNull(uninitEntry.toString());
		int badBeforeNext = 0;
		try { uninitEntry.getKey(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.getValue(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.setValue(v1); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { emptyIt.remove(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		TestContext.assertEquals(4, badBeforeNext);
		empty.put(k1, v1);
		TestContext.assertTrue(empty.removeKey(k1));
		final FastIntCharMap.EntryIterator tombIt = empty.entryIterator();
		TestContext.assertFalse(tombIt.hasNext());
		boolean noMoreTomb = false;
		try { tombIt.next(); } catch(final NoSuchElementException ex) { noMoreTomb = true; }
		TestContext.assertTrue(noMoreTomb);
		final FastIntCharMap sharedEmpty = (FastIntCharMap) empty.shared();
		TestContext.assertTrue(sharedEmpty.entrySet() == sharedEmpty.entrySet());
		TestContext.assertFalse(sharedEmpty.entrySet().iterator().hasNext());
		TestContext.assertFalse(sharedEmpty.entryIterator().hasNext());
		final FastIntCharMap map = new FastIntCharMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastIntCharMap.EntrySet es = map.entrySet();
		TestContext.assertTrue(es == map.entrySet());
		TestContext.assertEquals(3, es.size());
		TestContext.assertFalse(es.isEmpty());
		TestContext.assertTrue(map.containsEntry(k1, v1));
		TestContext.assertTrue(map.containsEntry(k2, v2));
		TestContext.assertTrue(map.containsEntry(k3, v3));
		TestContext.assertFalse(map.containsEntry(k1, wrongVal));
		TestContext.assertFalse(map.containsEntry(kAbsent, v1));
		TestContext.assertFalse(map.containsEntry(kAbsent, v2));
		TestContext.assertTrue(es.contains(k1, v1));
		TestContext.assertTrue(es.contains(k2, v2));
		TestContext.assertFalse(es.contains(k1, wrongVal));
		TestContext.assertFalse(es.contains(kAbsent, v1));
		final FastIntCharMap unmod = (FastIntCharMap) map.unmodifiable();
		final FastIntCharMap shared = (FastIntCharMap) map.shared();
		final FastIntCharMap sharedUnmod = (FastIntCharMap) shared.unmodifiable();
		TestContext.assertTrue(unmod == map.unmodifiable());
		TestContext.assertTrue(sharedUnmod == shared.unmodifiable());
		TestContext.assertTrue(unmod.entrySet() == unmod.entrySet());
		TestContext.assertTrue(shared.entrySet() == shared.entrySet());
		TestContext.assertTrue(sharedUnmod.entrySet() == sharedUnmod.entrySet());
		TestContext.assertTrue(es.equals(es));
		TestContext.assertFalse(es.equals(null));
		TestContext.assertTrue(es.equals(unmod.entrySet()));
		TestContext.assertTrue(unmod.entrySet().equals(es));
		TestContext.assertTrue(es.equals(shared.entrySet()));
		TestContext.assertTrue(shared.entrySet().equals(es));
		TestContext.assertTrue(sharedUnmod.entrySet().equals(es));
		TestContext.assertEquals(map.hashCode(), es.hashCode());
		TestContext.assertEquals(map.hashCode(), unmod.entrySet().hashCode());
		TestContext.assertEquals(map.hashCode(), shared.entrySet().hashCode());
		TestContext.assertEquals(map.toString(), es.toString());
		TestContext.assertEquals(map.toString(), unmod.entrySet().toString());
		TestContext.assertTrue(unmod.containsEntry(k1, v1));
		TestContext.assertFalse(unmod.containsEntry(k1, wrongVal));
		TestContext.assertTrue(shared.containsEntry(k2, v2));
		TestContext.assertFalse(shared.containsEntry(kAbsent, v2));
		TestContext.assertTrue(sharedUnmod.containsEntry(k3, v3));
		final FastIntCharMap.EntryIterator scan = es.iterator();
		FastIntCharMap.Entry firstFlyweight = null;
		int count = 0;
		while(scan.hasNext()) {
			final FastIntCharMap.Entry entry = scan.next();
			if(firstFlyweight == null) {
				firstFlyweight = entry;
			}
			else {
				TestContext.assertTrue(firstFlyweight == entry);
			}
			TestContext.assertTrue(entry.equals(entry));
			entry.hashCode();
			TestContext.assertEquals(entry.getKey() + "=" + entry.getValue(), entry.toString());
			TestContext.assertTrue(map.containsEntry(entry.getKey(), entry.getValue()));
			++count;
		}
		TestContext.assertEquals(3, count);
		final FastIntCharMap.EntryIterator it = map.entryIterator();
		TestContext.assertTrue(it.hasNext());
		final FastIntCharMap.Entry pair = it.next();
		final int curKey = pair.getKey();
		map.put(curKey, vUpd1);
		TestContext.assertTrue((pair.getValue()) == (vUpd1));
		map.ensureCapacity(128);
		final char prevVal = pair.setValue(vUpd2);
		TestContext.assertTrue((prevVal) == (vUpd1));
		TestContext.assertTrue((pair.getValue()) == (vUpd2));
		TestContext.assertTrue(map.containsEntry(curKey, vUpd2));
		it.next();
		final int remKey = pair.getKey();
		map.ensureCapacity(256);
		it.remove();
		TestContext.assertFalse(map.containsKey(remKey));
		TestContext.assertEquals(2, map.size());
		boolean doubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { doubleRem = true; }
		TestContext.assertTrue(doubleRem);
		TestContext.assertEquals(remKey, pair.getKey());
		final char detachedPrev = pair.setValue(v1);
		TestContext.assertFalse(map.containsKey(remKey));
		it.next();
		final int extKey = pair.getKey();
		final char extOrig = pair.getValue();
		TestContext.assertTrue(map.removeKey(extKey));
		TestContext.assertEquals(1, map.size());
		final char extCur = pair.getValue();
		TestContext.assertTrue((extCur) == (extOrig));
		final char extDetPrev = pair.setValue(vUpd1);
		TestContext.assertTrue((extDetPrev) == (extOrig));
		TestContext.assertFalse(map.containsKey(extKey));
		it.remove();
		TestContext.assertEquals(1, map.size());
		boolean extDoubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { extDoubleRem = true; }
		TestContext.assertTrue(extDoubleRem);
		TestContext.assertFalse(es.remove(curKey, wrongVal));
		TestContext.assertEquals(1, es.size());
		TestContext.assertTrue(es.remove(curKey, vUpd2));
		TestContext.assertTrue(es.isEmpty());
		TestContext.assertEquals(0, map.size());
		map.put(k1, v1);
		TestContext.assertEquals(1, map.size());
		es.clear();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(es.isEmpty());
		final FastIntCharMap backing = new FastIntCharMap();
		backing.put(k1, v1);
		backing.put(k2, v2);
		backing.put(k3, v3);
		final FastIntCharMap bUnmod = (FastIntCharMap) backing.unmodifiable();
		final FastIntCharMap bShared = (FastIntCharMap) backing.shared();
		final FastIntCharMap bSharedUnmod = (FastIntCharMap) bShared.unmodifiable();
		final FastIntCharMap.EntrySet uEs = bUnmod.entrySet();
		final FastIntCharMap.EntrySet sEs = bShared.entrySet();
		final FastIntCharMap.EntrySet suEs = bSharedUnmod.entrySet();
		TestContext.assertTrue(uEs == bUnmod.entrySet());
		TestContext.assertTrue(sEs == bShared.entrySet());
		TestContext.assertTrue(suEs == bSharedUnmod.entrySet());
		for(int pass = 0; pass < 2; ++pass) {
			StackContext.enter();
			try {
				int scCount = 0;
				final FastIntCharMap.EntryIterator pIt = backing.entrySet().iterator();
				while(pIt.hasNext()) { final FastIntCharMap.Entry pE = pIt.next(); TestContext.assertTrue(backing.containsEntry(pE.getKey(), pE.getValue())); ++scCount; }
				TestContext.assertEquals(3, scCount);
				int scShort = 0;
				final FastIntCharMap.EntryIterator pShort = backing.entryIterator();
				while(pShort.hasNext()) { pShort.next(); ++scShort; }
				TestContext.assertEquals(3, scShort);
				int uCount = 0;
				final FastIntCharMap.EntryIterator puIt = uEs.iterator();
				while(puIt.hasNext()) { puIt.next(); ++uCount; }
				TestContext.assertEquals(3, uCount);
				int sCount = 0;
				final FastIntCharMap.EntryIterator psIt = sEs.iterator();
				while(psIt.hasNext()) { psIt.next(); ++sCount; }
				TestContext.assertEquals(3, sCount);
				int suCount = 0;
				final FastIntCharMap.EntryIterator psuIt = bSharedUnmod.entryIterator();
				while(psuIt.hasNext()) { psuIt.next(); ++suCount; }
				TestContext.assertEquals(3, suCount);
			}
			finally {
				StackContext.exit();
			}
		}
		final FastIntCharMap.EntryIterator sit = sEs.iterator();
		final FastIntCharMap.Entry sPair = sit.next();
		final int sk1 = sPair.getKey();
		bShared.put(sk1, vUpd1);
		bShared.ensureCapacity(128);
		sPair.setValue(vUpd2);
		TestContext.assertTrue((sPair.getValue()) == (vUpd2));
		TestContext.assertTrue(bShared.containsEntry(sk1, vUpd2));
		sit.remove();
		TestContext.assertFalse(bShared.containsKey(sk1));
		bShared.put(sk1, v1);
		final FastIntCharMap.EntryIterator uit = uEs.iterator();
		int unmodReject = 0;
		try { uEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uEs.clear(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { ((FastIntCharMap.Entry) uit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		final FastIntCharMap.Entry uPair = uit.next();
		TestContext.assertTrue((uPair.getValue()) == (backing.get(uPair.getKey())));
		try { uPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		TestContext.assertEquals(6, unmodReject);
		final FastIntCharMap.EntryIterator suit = suEs.iterator();
		int sUnmodReject = 0;
		try { suEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suEs.clear(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { ((FastIntCharMap.Entry) suit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		final FastIntCharMap.Entry suPair = suit.next();
		TestContext.assertTrue((suPair.getValue()) == (bShared.get(suPair.getKey())));
		try { suPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		TestContext.assertEquals(6, sUnmodReject);
		final FastIntCharMap copiedFromUnmod = new FastIntCharMap();
		TestContext.assertTrue(copiedFromUnmod.putAll(bUnmod));
		TestContext.assertTrue(copiedFromUnmod.equals(backing));
		final FastIntCharMap copiedFromShared = new FastIntCharMap();
		TestContext.assertTrue(copiedFromShared.putAll(bShared));
		TestContext.assertTrue(copiedFromShared.equals(backing));
		TestContext.assertFalse(backing.putAll(bUnmod));
		TestContext.assertFalse(backing.putAll(bShared));
		TestContext.assertFalse(bShared.putAll(bSharedUnmod));
		try {
			final FastIntCharMap clonedMap = (FastIntCharMap) backing.clone();
			TestContext.assertTrue(clonedMap.unmodifiable() != bUnmod);
			TestContext.assertTrue(clonedMap.entrySet() != backing.entrySet());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkIntDoubleMapEntrySet() {
		final int k1 = Integer.MIN_VALUE;
		final int k2 = 1;
		final int k3 = 42;
		final int kAbsent = 9999;
		final double v1 = -0.0;
		final double v2 = Double.NaN;
		final double v3 = Double.MAX_VALUE;
		final double vUpd1 = 1.5;
		final double vUpd2 = 2.5;
		final double wrongVal = 0.0;
		final FastIntDoubleMap empty = new FastIntDoubleMap();
		final FastIntDoubleMap.EntrySet emptyEs = empty.entrySet();
		TestContext.assertTrue(emptyEs == empty.entrySet());
		TestContext.assertTrue(emptyEs.isEmpty());
		TestContext.assertEquals(0, emptyEs.size());
		TestContext.assertFalse(emptyEs.contains(k1, v1));
		final FastIntDoubleMap.EntryIterator emptyIt = emptyEs.iterator();
		TestContext.assertFalse(emptyIt.hasNext());
		TestContext.assertFalse(empty.entryIterator().hasNext());
		boolean noMoreEmpty = false;
		try { emptyIt.next(); } catch(final NoSuchElementException ex) { noMoreEmpty = true; }
		TestContext.assertTrue(noMoreEmpty);
		final FastIntDoubleMap.Entry uninitEntry = (FastIntDoubleMap.Entry) emptyIt;
		TestContext.assertTrue(uninitEntry.equals(uninitEntry));
		TestContext.assertFalse(uninitEntry.equals(null));
		uninitEntry.hashCode();
		TestContext.assertNotNull(uninitEntry.toString());
		int badBeforeNext = 0;
		try { uninitEntry.getKey(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.getValue(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.setValue(v1); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { emptyIt.remove(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		TestContext.assertEquals(4, badBeforeNext);
		empty.put(k1, v1);
		TestContext.assertTrue(empty.removeKey(k1));
		final FastIntDoubleMap.EntryIterator tombIt = empty.entryIterator();
		TestContext.assertFalse(tombIt.hasNext());
		boolean noMoreTomb = false;
		try { tombIt.next(); } catch(final NoSuchElementException ex) { noMoreTomb = true; }
		TestContext.assertTrue(noMoreTomb);
		final FastIntDoubleMap sharedEmpty = (FastIntDoubleMap) empty.shared();
		TestContext.assertTrue(sharedEmpty.entrySet() == sharedEmpty.entrySet());
		TestContext.assertFalse(sharedEmpty.entrySet().iterator().hasNext());
		TestContext.assertFalse(sharedEmpty.entryIterator().hasNext());
		final FastIntDoubleMap map = new FastIntDoubleMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastIntDoubleMap.EntrySet es = map.entrySet();
		TestContext.assertTrue(es == map.entrySet());
		TestContext.assertEquals(3, es.size());
		TestContext.assertFalse(es.isEmpty());
		TestContext.assertTrue(map.containsEntry(k1, v1));
		TestContext.assertTrue(map.containsEntry(k2, v2));
		TestContext.assertTrue(map.containsEntry(k3, v3));
		TestContext.assertFalse(map.containsEntry(k1, wrongVal));
		TestContext.assertFalse(map.containsEntry(kAbsent, v1));
		TestContext.assertFalse(map.containsEntry(kAbsent, v2));
		TestContext.assertTrue(es.contains(k1, v1));
		TestContext.assertTrue(es.contains(k2, v2));
		TestContext.assertFalse(es.contains(k1, wrongVal));
		TestContext.assertFalse(es.contains(kAbsent, v1));
		final FastIntDoubleMap unmod = (FastIntDoubleMap) map.unmodifiable();
		final FastIntDoubleMap shared = (FastIntDoubleMap) map.shared();
		final FastIntDoubleMap sharedUnmod = (FastIntDoubleMap) shared.unmodifiable();
		TestContext.assertTrue(unmod == map.unmodifiable());
		TestContext.assertTrue(sharedUnmod == shared.unmodifiable());
		TestContext.assertTrue(unmod.entrySet() == unmod.entrySet());
		TestContext.assertTrue(shared.entrySet() == shared.entrySet());
		TestContext.assertTrue(sharedUnmod.entrySet() == sharedUnmod.entrySet());
		TestContext.assertTrue(es.equals(es));
		TestContext.assertFalse(es.equals(null));
		TestContext.assertTrue(es.equals(unmod.entrySet()));
		TestContext.assertTrue(unmod.entrySet().equals(es));
		TestContext.assertTrue(es.equals(shared.entrySet()));
		TestContext.assertTrue(shared.entrySet().equals(es));
		TestContext.assertTrue(sharedUnmod.entrySet().equals(es));
		TestContext.assertEquals(map.hashCode(), es.hashCode());
		TestContext.assertEquals(map.hashCode(), unmod.entrySet().hashCode());
		TestContext.assertEquals(map.hashCode(), shared.entrySet().hashCode());
		TestContext.assertEquals(map.toString(), es.toString());
		TestContext.assertEquals(map.toString(), unmod.entrySet().toString());
		TestContext.assertTrue(unmod.containsEntry(k1, v1));
		TestContext.assertFalse(unmod.containsEntry(k1, wrongVal));
		TestContext.assertTrue(shared.containsEntry(k2, v2));
		TestContext.assertFalse(shared.containsEntry(kAbsent, v2));
		TestContext.assertTrue(sharedUnmod.containsEntry(k3, v3));
		final FastIntDoubleMap.EntryIterator scan = es.iterator();
		FastIntDoubleMap.Entry firstFlyweight = null;
		int count = 0;
		while(scan.hasNext()) {
			final FastIntDoubleMap.Entry entry = scan.next();
			if(firstFlyweight == null) {
				firstFlyweight = entry;
			}
			else {
				TestContext.assertTrue(firstFlyweight == entry);
			}
			TestContext.assertTrue(entry.equals(entry));
			entry.hashCode();
			TestContext.assertEquals(entry.getKey() + "=" + entry.getValue(), entry.toString());
			TestContext.assertTrue(map.containsEntry(entry.getKey(), entry.getValue()));
			++count;
		}
		TestContext.assertEquals(3, count);
		final FastIntDoubleMap.EntryIterator it = map.entryIterator();
		TestContext.assertTrue(it.hasNext());
		final FastIntDoubleMap.Entry pair = it.next();
		final int curKey = pair.getKey();
		map.put(curKey, vUpd1);
		TestContext.assertTrue(Double.doubleToLongBits(pair.getValue()) == Double.doubleToLongBits(vUpd1));
		map.ensureCapacity(128);
		final double prevVal = pair.setValue(vUpd2);
		TestContext.assertTrue(Double.doubleToLongBits(prevVal) == Double.doubleToLongBits(vUpd1));
		TestContext.assertTrue(Double.doubleToLongBits(pair.getValue()) == Double.doubleToLongBits(vUpd2));
		TestContext.assertTrue(map.containsEntry(curKey, vUpd2));
		it.next();
		final int remKey = pair.getKey();
		map.ensureCapacity(256);
		it.remove();
		TestContext.assertFalse(map.containsKey(remKey));
		TestContext.assertEquals(2, map.size());
		boolean doubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { doubleRem = true; }
		TestContext.assertTrue(doubleRem);
		TestContext.assertEquals(remKey, pair.getKey());
		final double detachedPrev = pair.setValue(v1);
		TestContext.assertFalse(map.containsKey(remKey));
		it.next();
		final int extKey = pair.getKey();
		final double extOrig = pair.getValue();
		TestContext.assertTrue(map.removeKey(extKey));
		TestContext.assertEquals(1, map.size());
		final double extCur = pair.getValue();
		TestContext.assertTrue(Double.doubleToLongBits(extCur) == Double.doubleToLongBits(extOrig));
		final double extDetPrev = pair.setValue(vUpd1);
		TestContext.assertTrue(Double.doubleToLongBits(extDetPrev) == Double.doubleToLongBits(extOrig));
		TestContext.assertFalse(map.containsKey(extKey));
		it.remove();
		TestContext.assertEquals(1, map.size());
		boolean extDoubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { extDoubleRem = true; }
		TestContext.assertTrue(extDoubleRem);
		TestContext.assertFalse(es.remove(curKey, wrongVal));
		TestContext.assertEquals(1, es.size());
		TestContext.assertTrue(es.remove(curKey, vUpd2));
		TestContext.assertTrue(es.isEmpty());
		TestContext.assertEquals(0, map.size());
		map.put(k1, v1);
		TestContext.assertEquals(1, map.size());
		es.clear();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(es.isEmpty());
		final FastIntDoubleMap backing = new FastIntDoubleMap();
		backing.put(k1, v1);
		backing.put(k2, v2);
		backing.put(k3, v3);
		final FastIntDoubleMap bUnmod = (FastIntDoubleMap) backing.unmodifiable();
		final FastIntDoubleMap bShared = (FastIntDoubleMap) backing.shared();
		final FastIntDoubleMap bSharedUnmod = (FastIntDoubleMap) bShared.unmodifiable();
		final FastIntDoubleMap.EntrySet uEs = bUnmod.entrySet();
		final FastIntDoubleMap.EntrySet sEs = bShared.entrySet();
		final FastIntDoubleMap.EntrySet suEs = bSharedUnmod.entrySet();
		TestContext.assertTrue(uEs == bUnmod.entrySet());
		TestContext.assertTrue(sEs == bShared.entrySet());
		TestContext.assertTrue(suEs == bSharedUnmod.entrySet());
		for(int pass = 0; pass < 2; ++pass) {
			StackContext.enter();
			try {
				int scCount = 0;
				final FastIntDoubleMap.EntryIterator pIt = backing.entrySet().iterator();
				while(pIt.hasNext()) { final FastIntDoubleMap.Entry pE = pIt.next(); TestContext.assertTrue(backing.containsEntry(pE.getKey(), pE.getValue())); ++scCount; }
				TestContext.assertEquals(3, scCount);
				int scShort = 0;
				final FastIntDoubleMap.EntryIterator pShort = backing.entryIterator();
				while(pShort.hasNext()) { pShort.next(); ++scShort; }
				TestContext.assertEquals(3, scShort);
				int uCount = 0;
				final FastIntDoubleMap.EntryIterator puIt = uEs.iterator();
				while(puIt.hasNext()) { puIt.next(); ++uCount; }
				TestContext.assertEquals(3, uCount);
				int sCount = 0;
				final FastIntDoubleMap.EntryIterator psIt = sEs.iterator();
				while(psIt.hasNext()) { psIt.next(); ++sCount; }
				TestContext.assertEquals(3, sCount);
				int suCount = 0;
				final FastIntDoubleMap.EntryIterator psuIt = bSharedUnmod.entryIterator();
				while(psuIt.hasNext()) { psuIt.next(); ++suCount; }
				TestContext.assertEquals(3, suCount);
			}
			finally {
				StackContext.exit();
			}
		}
		final FastIntDoubleMap.EntryIterator sit = sEs.iterator();
		final FastIntDoubleMap.Entry sPair = sit.next();
		final int sk1 = sPair.getKey();
		bShared.put(sk1, vUpd1);
		bShared.ensureCapacity(128);
		sPair.setValue(vUpd2);
		TestContext.assertTrue(Double.doubleToLongBits(sPair.getValue()) == Double.doubleToLongBits(vUpd2));
		TestContext.assertTrue(bShared.containsEntry(sk1, vUpd2));
		sit.remove();
		TestContext.assertFalse(bShared.containsKey(sk1));
		bShared.put(sk1, v1);
		final FastIntDoubleMap.EntryIterator uit = uEs.iterator();
		int unmodReject = 0;
		try { uEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uEs.clear(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { ((FastIntDoubleMap.Entry) uit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		final FastIntDoubleMap.Entry uPair = uit.next();
		TestContext.assertTrue(Double.doubleToLongBits(uPair.getValue()) == Double.doubleToLongBits(backing.get(uPair.getKey())));
		try { uPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		TestContext.assertEquals(6, unmodReject);
		final FastIntDoubleMap.EntryIterator suit = suEs.iterator();
		int sUnmodReject = 0;
		try { suEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suEs.clear(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { ((FastIntDoubleMap.Entry) suit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		final FastIntDoubleMap.Entry suPair = suit.next();
		TestContext.assertTrue(Double.doubleToLongBits(suPair.getValue()) == Double.doubleToLongBits(bShared.get(suPair.getKey())));
		try { suPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		TestContext.assertEquals(6, sUnmodReject);
		final FastIntDoubleMap copiedFromUnmod = new FastIntDoubleMap();
		TestContext.assertTrue(copiedFromUnmod.putAll(bUnmod));
		TestContext.assertTrue(copiedFromUnmod.equals(backing));
		final FastIntDoubleMap copiedFromShared = new FastIntDoubleMap();
		TestContext.assertTrue(copiedFromShared.putAll(bShared));
		TestContext.assertTrue(copiedFromShared.equals(backing));
		TestContext.assertFalse(backing.putAll(bUnmod));
		TestContext.assertFalse(backing.putAll(bShared));
		TestContext.assertFalse(bShared.putAll(bSharedUnmod));
		try {
			final FastIntDoubleMap clonedMap = (FastIntDoubleMap) backing.clone();
			TestContext.assertTrue(clonedMap.unmodifiable() != bUnmod);
			TestContext.assertTrue(clonedMap.entrySet() != backing.entrySet());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkIntFloatMapEntrySet() {
		final int k1 = Integer.MIN_VALUE;
		final int k2 = 1;
		final int k3 = 42;
		final int kAbsent = 9999;
		final float v1 = -0.0f;
		final float v2 = Float.NaN;
		final float v3 = Float.MAX_VALUE;
		final float vUpd1 = 1.5f;
		final float vUpd2 = 2.5f;
		final float wrongVal = 0.0f;
		final FastIntFloatMap empty = new FastIntFloatMap();
		final FastIntFloatMap.EntrySet emptyEs = empty.entrySet();
		TestContext.assertTrue(emptyEs == empty.entrySet());
		TestContext.assertTrue(emptyEs.isEmpty());
		TestContext.assertEquals(0, emptyEs.size());
		TestContext.assertFalse(emptyEs.contains(k1, v1));
		final FastIntFloatMap.EntryIterator emptyIt = emptyEs.iterator();
		TestContext.assertFalse(emptyIt.hasNext());
		TestContext.assertFalse(empty.entryIterator().hasNext());
		boolean noMoreEmpty = false;
		try { emptyIt.next(); } catch(final NoSuchElementException ex) { noMoreEmpty = true; }
		TestContext.assertTrue(noMoreEmpty);
		final FastIntFloatMap.Entry uninitEntry = (FastIntFloatMap.Entry) emptyIt;
		TestContext.assertTrue(uninitEntry.equals(uninitEntry));
		TestContext.assertFalse(uninitEntry.equals(null));
		uninitEntry.hashCode();
		TestContext.assertNotNull(uninitEntry.toString());
		int badBeforeNext = 0;
		try { uninitEntry.getKey(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.getValue(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.setValue(v1); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { emptyIt.remove(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		TestContext.assertEquals(4, badBeforeNext);
		empty.put(k1, v1);
		TestContext.assertTrue(empty.removeKey(k1));
		final FastIntFloatMap.EntryIterator tombIt = empty.entryIterator();
		TestContext.assertFalse(tombIt.hasNext());
		boolean noMoreTomb = false;
		try { tombIt.next(); } catch(final NoSuchElementException ex) { noMoreTomb = true; }
		TestContext.assertTrue(noMoreTomb);
		final FastIntFloatMap sharedEmpty = (FastIntFloatMap) empty.shared();
		TestContext.assertTrue(sharedEmpty.entrySet() == sharedEmpty.entrySet());
		TestContext.assertFalse(sharedEmpty.entrySet().iterator().hasNext());
		TestContext.assertFalse(sharedEmpty.entryIterator().hasNext());
		final FastIntFloatMap map = new FastIntFloatMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastIntFloatMap.EntrySet es = map.entrySet();
		TestContext.assertTrue(es == map.entrySet());
		TestContext.assertEquals(3, es.size());
		TestContext.assertFalse(es.isEmpty());
		TestContext.assertTrue(map.containsEntry(k1, v1));
		TestContext.assertTrue(map.containsEntry(k2, v2));
		TestContext.assertTrue(map.containsEntry(k3, v3));
		TestContext.assertFalse(map.containsEntry(k1, wrongVal));
		TestContext.assertFalse(map.containsEntry(kAbsent, v1));
		TestContext.assertFalse(map.containsEntry(kAbsent, v2));
		TestContext.assertTrue(es.contains(k1, v1));
		TestContext.assertTrue(es.contains(k2, v2));
		TestContext.assertFalse(es.contains(k1, wrongVal));
		TestContext.assertFalse(es.contains(kAbsent, v1));
		final FastIntFloatMap unmod = (FastIntFloatMap) map.unmodifiable();
		final FastIntFloatMap shared = (FastIntFloatMap) map.shared();
		final FastIntFloatMap sharedUnmod = (FastIntFloatMap) shared.unmodifiable();
		TestContext.assertTrue(unmod == map.unmodifiable());
		TestContext.assertTrue(sharedUnmod == shared.unmodifiable());
		TestContext.assertTrue(unmod.entrySet() == unmod.entrySet());
		TestContext.assertTrue(shared.entrySet() == shared.entrySet());
		TestContext.assertTrue(sharedUnmod.entrySet() == sharedUnmod.entrySet());
		TestContext.assertTrue(es.equals(es));
		TestContext.assertFalse(es.equals(null));
		TestContext.assertTrue(es.equals(unmod.entrySet()));
		TestContext.assertTrue(unmod.entrySet().equals(es));
		TestContext.assertTrue(es.equals(shared.entrySet()));
		TestContext.assertTrue(shared.entrySet().equals(es));
		TestContext.assertTrue(sharedUnmod.entrySet().equals(es));
		TestContext.assertEquals(map.hashCode(), es.hashCode());
		TestContext.assertEquals(map.hashCode(), unmod.entrySet().hashCode());
		TestContext.assertEquals(map.hashCode(), shared.entrySet().hashCode());
		TestContext.assertEquals(map.toString(), es.toString());
		TestContext.assertEquals(map.toString(), unmod.entrySet().toString());
		TestContext.assertTrue(unmod.containsEntry(k1, v1));
		TestContext.assertFalse(unmod.containsEntry(k1, wrongVal));
		TestContext.assertTrue(shared.containsEntry(k2, v2));
		TestContext.assertFalse(shared.containsEntry(kAbsent, v2));
		TestContext.assertTrue(sharedUnmod.containsEntry(k3, v3));
		final FastIntFloatMap.EntryIterator scan = es.iterator();
		FastIntFloatMap.Entry firstFlyweight = null;
		int count = 0;
		while(scan.hasNext()) {
			final FastIntFloatMap.Entry entry = scan.next();
			if(firstFlyweight == null) {
				firstFlyweight = entry;
			}
			else {
				TestContext.assertTrue(firstFlyweight == entry);
			}
			TestContext.assertTrue(entry.equals(entry));
			entry.hashCode();
			TestContext.assertEquals(entry.getKey() + "=" + entry.getValue(), entry.toString());
			TestContext.assertTrue(map.containsEntry(entry.getKey(), entry.getValue()));
			++count;
		}
		TestContext.assertEquals(3, count);
		final FastIntFloatMap.EntryIterator it = map.entryIterator();
		TestContext.assertTrue(it.hasNext());
		final FastIntFloatMap.Entry pair = it.next();
		final int curKey = pair.getKey();
		map.put(curKey, vUpd1);
		TestContext.assertTrue(Float.floatToIntBits(pair.getValue()) == Float.floatToIntBits(vUpd1));
		map.ensureCapacity(128);
		final float prevVal = pair.setValue(vUpd2);
		TestContext.assertTrue(Float.floatToIntBits(prevVal) == Float.floatToIntBits(vUpd1));
		TestContext.assertTrue(Float.floatToIntBits(pair.getValue()) == Float.floatToIntBits(vUpd2));
		TestContext.assertTrue(map.containsEntry(curKey, vUpd2));
		it.next();
		final int remKey = pair.getKey();
		map.ensureCapacity(256);
		it.remove();
		TestContext.assertFalse(map.containsKey(remKey));
		TestContext.assertEquals(2, map.size());
		boolean doubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { doubleRem = true; }
		TestContext.assertTrue(doubleRem);
		TestContext.assertEquals(remKey, pair.getKey());
		final float detachedPrev = pair.setValue(v1);
		TestContext.assertFalse(map.containsKey(remKey));
		it.next();
		final int extKey = pair.getKey();
		final float extOrig = pair.getValue();
		TestContext.assertTrue(map.removeKey(extKey));
		TestContext.assertEquals(1, map.size());
		final float extCur = pair.getValue();
		TestContext.assertTrue(Float.floatToIntBits(extCur) == Float.floatToIntBits(extOrig));
		final float extDetPrev = pair.setValue(vUpd1);
		TestContext.assertTrue(Float.floatToIntBits(extDetPrev) == Float.floatToIntBits(extOrig));
		TestContext.assertFalse(map.containsKey(extKey));
		it.remove();
		TestContext.assertEquals(1, map.size());
		boolean extDoubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { extDoubleRem = true; }
		TestContext.assertTrue(extDoubleRem);
		TestContext.assertFalse(es.remove(curKey, wrongVal));
		TestContext.assertEquals(1, es.size());
		TestContext.assertTrue(es.remove(curKey, vUpd2));
		TestContext.assertTrue(es.isEmpty());
		TestContext.assertEquals(0, map.size());
		map.put(k1, v1);
		TestContext.assertEquals(1, map.size());
		es.clear();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(es.isEmpty());
		final FastIntFloatMap backing = new FastIntFloatMap();
		backing.put(k1, v1);
		backing.put(k2, v2);
		backing.put(k3, v3);
		final FastIntFloatMap bUnmod = (FastIntFloatMap) backing.unmodifiable();
		final FastIntFloatMap bShared = (FastIntFloatMap) backing.shared();
		final FastIntFloatMap bSharedUnmod = (FastIntFloatMap) bShared.unmodifiable();
		final FastIntFloatMap.EntrySet uEs = bUnmod.entrySet();
		final FastIntFloatMap.EntrySet sEs = bShared.entrySet();
		final FastIntFloatMap.EntrySet suEs = bSharedUnmod.entrySet();
		TestContext.assertTrue(uEs == bUnmod.entrySet());
		TestContext.assertTrue(sEs == bShared.entrySet());
		TestContext.assertTrue(suEs == bSharedUnmod.entrySet());
		for(int pass = 0; pass < 2; ++pass) {
			StackContext.enter();
			try {
				int scCount = 0;
				final FastIntFloatMap.EntryIterator pIt = backing.entrySet().iterator();
				while(pIt.hasNext()) { final FastIntFloatMap.Entry pE = pIt.next(); TestContext.assertTrue(backing.containsEntry(pE.getKey(), pE.getValue())); ++scCount; }
				TestContext.assertEquals(3, scCount);
				int scShort = 0;
				final FastIntFloatMap.EntryIterator pShort = backing.entryIterator();
				while(pShort.hasNext()) { pShort.next(); ++scShort; }
				TestContext.assertEquals(3, scShort);
				int uCount = 0;
				final FastIntFloatMap.EntryIterator puIt = uEs.iterator();
				while(puIt.hasNext()) { puIt.next(); ++uCount; }
				TestContext.assertEquals(3, uCount);
				int sCount = 0;
				final FastIntFloatMap.EntryIterator psIt = sEs.iterator();
				while(psIt.hasNext()) { psIt.next(); ++sCount; }
				TestContext.assertEquals(3, sCount);
				int suCount = 0;
				final FastIntFloatMap.EntryIterator psuIt = bSharedUnmod.entryIterator();
				while(psuIt.hasNext()) { psuIt.next(); ++suCount; }
				TestContext.assertEquals(3, suCount);
			}
			finally {
				StackContext.exit();
			}
		}
		final FastIntFloatMap.EntryIterator sit = sEs.iterator();
		final FastIntFloatMap.Entry sPair = sit.next();
		final int sk1 = sPair.getKey();
		bShared.put(sk1, vUpd1);
		bShared.ensureCapacity(128);
		sPair.setValue(vUpd2);
		TestContext.assertTrue(Float.floatToIntBits(sPair.getValue()) == Float.floatToIntBits(vUpd2));
		TestContext.assertTrue(bShared.containsEntry(sk1, vUpd2));
		sit.remove();
		TestContext.assertFalse(bShared.containsKey(sk1));
		bShared.put(sk1, v1);
		final FastIntFloatMap.EntryIterator uit = uEs.iterator();
		int unmodReject = 0;
		try { uEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uEs.clear(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { ((FastIntFloatMap.Entry) uit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		final FastIntFloatMap.Entry uPair = uit.next();
		TestContext.assertTrue(Float.floatToIntBits(uPair.getValue()) == Float.floatToIntBits(backing.get(uPair.getKey())));
		try { uPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		TestContext.assertEquals(6, unmodReject);
		final FastIntFloatMap.EntryIterator suit = suEs.iterator();
		int sUnmodReject = 0;
		try { suEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suEs.clear(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { ((FastIntFloatMap.Entry) suit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		final FastIntFloatMap.Entry suPair = suit.next();
		TestContext.assertTrue(Float.floatToIntBits(suPair.getValue()) == Float.floatToIntBits(bShared.get(suPair.getKey())));
		try { suPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		TestContext.assertEquals(6, sUnmodReject);
		final FastIntFloatMap copiedFromUnmod = new FastIntFloatMap();
		TestContext.assertTrue(copiedFromUnmod.putAll(bUnmod));
		TestContext.assertTrue(copiedFromUnmod.equals(backing));
		final FastIntFloatMap copiedFromShared = new FastIntFloatMap();
		TestContext.assertTrue(copiedFromShared.putAll(bShared));
		TestContext.assertTrue(copiedFromShared.equals(backing));
		TestContext.assertFalse(backing.putAll(bUnmod));
		TestContext.assertFalse(backing.putAll(bShared));
		TestContext.assertFalse(bShared.putAll(bSharedUnmod));
		try {
			final FastIntFloatMap clonedMap = (FastIntFloatMap) backing.clone();
			TestContext.assertTrue(clonedMap.unmodifiable() != bUnmod);
			TestContext.assertTrue(clonedMap.entrySet() != backing.entrySet());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkIntIntMapEntrySet() {
		final int k1 = Integer.MIN_VALUE;
		final int k2 = 1;
		final int k3 = 42;
		final int kAbsent = 9999;
		final int v1 = Integer.MIN_VALUE;
		final int v2 = 0;
		final int v3 = Integer.MAX_VALUE;
		final int vUpd1 = 123;
		final int vUpd2 = 456;
		final int wrongVal = 777;
		final FastIntIntMap empty = new FastIntIntMap();
		final FastIntIntMap.EntrySet emptyEs = empty.entrySet();
		TestContext.assertTrue(emptyEs == empty.entrySet());
		TestContext.assertTrue(emptyEs.isEmpty());
		TestContext.assertEquals(0, emptyEs.size());
		TestContext.assertFalse(emptyEs.contains(k1, v1));
		final FastIntIntMap.EntryIterator emptyIt = emptyEs.iterator();
		TestContext.assertFalse(emptyIt.hasNext());
		TestContext.assertFalse(empty.entryIterator().hasNext());
		boolean noMoreEmpty = false;
		try { emptyIt.next(); } catch(final NoSuchElementException ex) { noMoreEmpty = true; }
		TestContext.assertTrue(noMoreEmpty);
		final FastIntIntMap.Entry uninitEntry = (FastIntIntMap.Entry) emptyIt;
		TestContext.assertTrue(uninitEntry.equals(uninitEntry));
		TestContext.assertFalse(uninitEntry.equals(null));
		uninitEntry.hashCode();
		TestContext.assertNotNull(uninitEntry.toString());
		int badBeforeNext = 0;
		try { uninitEntry.getKey(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.getValue(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.setValue(v1); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { emptyIt.remove(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		TestContext.assertEquals(4, badBeforeNext);
		empty.put(k1, v1);
		TestContext.assertTrue(empty.removeKey(k1));
		final FastIntIntMap.EntryIterator tombIt = empty.entryIterator();
		TestContext.assertFalse(tombIt.hasNext());
		boolean noMoreTomb = false;
		try { tombIt.next(); } catch(final NoSuchElementException ex) { noMoreTomb = true; }
		TestContext.assertTrue(noMoreTomb);
		final FastIntIntMap sharedEmpty = (FastIntIntMap) empty.shared();
		TestContext.assertTrue(sharedEmpty.entrySet() == sharedEmpty.entrySet());
		TestContext.assertFalse(sharedEmpty.entrySet().iterator().hasNext());
		TestContext.assertFalse(sharedEmpty.entryIterator().hasNext());
		final FastIntIntMap map = new FastIntIntMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastIntIntMap.EntrySet es = map.entrySet();
		TestContext.assertTrue(es == map.entrySet());
		TestContext.assertEquals(3, es.size());
		TestContext.assertFalse(es.isEmpty());
		TestContext.assertTrue(map.containsEntry(k1, v1));
		TestContext.assertTrue(map.containsEntry(k2, v2));
		TestContext.assertTrue(map.containsEntry(k3, v3));
		TestContext.assertFalse(map.containsEntry(k1, wrongVal));
		TestContext.assertFalse(map.containsEntry(kAbsent, v1));
		TestContext.assertFalse(map.containsEntry(kAbsent, v2));
		TestContext.assertTrue(es.contains(k1, v1));
		TestContext.assertTrue(es.contains(k2, v2));
		TestContext.assertFalse(es.contains(k1, wrongVal));
		TestContext.assertFalse(es.contains(kAbsent, v1));
		final FastIntIntMap unmod = (FastIntIntMap) map.unmodifiable();
		final FastIntIntMap shared = (FastIntIntMap) map.shared();
		final FastIntIntMap sharedUnmod = (FastIntIntMap) shared.unmodifiable();
		TestContext.assertTrue(unmod == map.unmodifiable());
		TestContext.assertTrue(sharedUnmod == shared.unmodifiable());
		TestContext.assertTrue(unmod.entrySet() == unmod.entrySet());
		TestContext.assertTrue(shared.entrySet() == shared.entrySet());
		TestContext.assertTrue(sharedUnmod.entrySet() == sharedUnmod.entrySet());
		TestContext.assertTrue(es.equals(es));
		TestContext.assertFalse(es.equals(null));
		TestContext.assertTrue(es.equals(unmod.entrySet()));
		TestContext.assertTrue(unmod.entrySet().equals(es));
		TestContext.assertTrue(es.equals(shared.entrySet()));
		TestContext.assertTrue(shared.entrySet().equals(es));
		TestContext.assertTrue(sharedUnmod.entrySet().equals(es));
		TestContext.assertEquals(map.hashCode(), es.hashCode());
		TestContext.assertEquals(map.hashCode(), unmod.entrySet().hashCode());
		TestContext.assertEquals(map.hashCode(), shared.entrySet().hashCode());
		TestContext.assertEquals(map.toString(), es.toString());
		TestContext.assertEquals(map.toString(), unmod.entrySet().toString());
		TestContext.assertTrue(unmod.containsEntry(k1, v1));
		TestContext.assertFalse(unmod.containsEntry(k1, wrongVal));
		TestContext.assertTrue(shared.containsEntry(k2, v2));
		TestContext.assertFalse(shared.containsEntry(kAbsent, v2));
		TestContext.assertTrue(sharedUnmod.containsEntry(k3, v3));
		final FastIntIntMap.EntryIterator scan = es.iterator();
		FastIntIntMap.Entry firstFlyweight = null;
		int count = 0;
		while(scan.hasNext()) {
			final FastIntIntMap.Entry entry = scan.next();
			if(firstFlyweight == null) {
				firstFlyweight = entry;
			}
			else {
				TestContext.assertTrue(firstFlyweight == entry);
			}
			TestContext.assertTrue(entry.equals(entry));
			entry.hashCode();
			TestContext.assertEquals(entry.getKey() + "=" + entry.getValue(), entry.toString());
			TestContext.assertTrue(map.containsEntry(entry.getKey(), entry.getValue()));
			++count;
		}
		TestContext.assertEquals(3, count);
		final FastIntIntMap.EntryIterator it = map.entryIterator();
		TestContext.assertTrue(it.hasNext());
		final FastIntIntMap.Entry pair = it.next();
		final int curKey = pair.getKey();
		map.put(curKey, vUpd1);
		TestContext.assertTrue((pair.getValue()) == (vUpd1));
		map.ensureCapacity(128);
		final int prevVal = pair.setValue(vUpd2);
		TestContext.assertTrue((prevVal) == (vUpd1));
		TestContext.assertTrue((pair.getValue()) == (vUpd2));
		TestContext.assertTrue(map.containsEntry(curKey, vUpd2));
		it.next();
		final int remKey = pair.getKey();
		map.ensureCapacity(256);
		it.remove();
		TestContext.assertFalse(map.containsKey(remKey));
		TestContext.assertEquals(2, map.size());
		boolean doubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { doubleRem = true; }
		TestContext.assertTrue(doubleRem);
		TestContext.assertEquals(remKey, pair.getKey());
		final int detachedPrev = pair.setValue(v1);
		TestContext.assertFalse(map.containsKey(remKey));
		it.next();
		final int extKey = pair.getKey();
		final int extOrig = pair.getValue();
		TestContext.assertTrue(map.removeKey(extKey));
		TestContext.assertEquals(1, map.size());
		final int extCur = pair.getValue();
		TestContext.assertTrue((extCur) == (extOrig));
		final int extDetPrev = pair.setValue(vUpd1);
		TestContext.assertTrue((extDetPrev) == (extOrig));
		TestContext.assertFalse(map.containsKey(extKey));
		it.remove();
		TestContext.assertEquals(1, map.size());
		boolean extDoubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { extDoubleRem = true; }
		TestContext.assertTrue(extDoubleRem);
		TestContext.assertFalse(es.remove(curKey, wrongVal));
		TestContext.assertEquals(1, es.size());
		TestContext.assertTrue(es.remove(curKey, vUpd2));
		TestContext.assertTrue(es.isEmpty());
		TestContext.assertEquals(0, map.size());
		map.put(k1, v1);
		TestContext.assertEquals(1, map.size());
		es.clear();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(es.isEmpty());
		final FastIntIntMap backing = new FastIntIntMap();
		backing.put(k1, v1);
		backing.put(k2, v2);
		backing.put(k3, v3);
		final FastIntIntMap bUnmod = (FastIntIntMap) backing.unmodifiable();
		final FastIntIntMap bShared = (FastIntIntMap) backing.shared();
		final FastIntIntMap bSharedUnmod = (FastIntIntMap) bShared.unmodifiable();
		final FastIntIntMap.EntrySet uEs = bUnmod.entrySet();
		final FastIntIntMap.EntrySet sEs = bShared.entrySet();
		final FastIntIntMap.EntrySet suEs = bSharedUnmod.entrySet();
		TestContext.assertTrue(uEs == bUnmod.entrySet());
		TestContext.assertTrue(sEs == bShared.entrySet());
		TestContext.assertTrue(suEs == bSharedUnmod.entrySet());
		for(int pass = 0; pass < 2; ++pass) {
			StackContext.enter();
			try {
				int scCount = 0;
				final FastIntIntMap.EntryIterator pIt = backing.entrySet().iterator();
				while(pIt.hasNext()) { final FastIntIntMap.Entry pE = pIt.next(); TestContext.assertTrue(backing.containsEntry(pE.getKey(), pE.getValue())); ++scCount; }
				TestContext.assertEquals(3, scCount);
				int scShort = 0;
				final FastIntIntMap.EntryIterator pShort = backing.entryIterator();
				while(pShort.hasNext()) { pShort.next(); ++scShort; }
				TestContext.assertEquals(3, scShort);
				int uCount = 0;
				final FastIntIntMap.EntryIterator puIt = uEs.iterator();
				while(puIt.hasNext()) { puIt.next(); ++uCount; }
				TestContext.assertEquals(3, uCount);
				int sCount = 0;
				final FastIntIntMap.EntryIterator psIt = sEs.iterator();
				while(psIt.hasNext()) { psIt.next(); ++sCount; }
				TestContext.assertEquals(3, sCount);
				int suCount = 0;
				final FastIntIntMap.EntryIterator psuIt = bSharedUnmod.entryIterator();
				while(psuIt.hasNext()) { psuIt.next(); ++suCount; }
				TestContext.assertEquals(3, suCount);
			}
			finally {
				StackContext.exit();
			}
		}
		final FastIntIntMap.EntryIterator sit = sEs.iterator();
		final FastIntIntMap.Entry sPair = sit.next();
		final int sk1 = sPair.getKey();
		bShared.put(sk1, vUpd1);
		bShared.ensureCapacity(128);
		sPair.setValue(vUpd2);
		TestContext.assertTrue((sPair.getValue()) == (vUpd2));
		TestContext.assertTrue(bShared.containsEntry(sk1, vUpd2));
		sit.remove();
		TestContext.assertFalse(bShared.containsKey(sk1));
		bShared.put(sk1, v1);
		final FastIntIntMap.EntryIterator uit = uEs.iterator();
		int unmodReject = 0;
		try { uEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uEs.clear(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { ((FastIntIntMap.Entry) uit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		final FastIntIntMap.Entry uPair = uit.next();
		TestContext.assertTrue((uPair.getValue()) == (backing.get(uPair.getKey())));
		try { uPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		TestContext.assertEquals(6, unmodReject);
		final FastIntIntMap.EntryIterator suit = suEs.iterator();
		int sUnmodReject = 0;
		try { suEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suEs.clear(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { ((FastIntIntMap.Entry) suit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		final FastIntIntMap.Entry suPair = suit.next();
		TestContext.assertTrue((suPair.getValue()) == (bShared.get(suPair.getKey())));
		try { suPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		TestContext.assertEquals(6, sUnmodReject);
		final FastIntIntMap copiedFromUnmod = new FastIntIntMap();
		TestContext.assertTrue(copiedFromUnmod.putAll(bUnmod));
		TestContext.assertTrue(copiedFromUnmod.equals(backing));
		final FastIntIntMap copiedFromShared = new FastIntIntMap();
		TestContext.assertTrue(copiedFromShared.putAll(bShared));
		TestContext.assertTrue(copiedFromShared.equals(backing));
		TestContext.assertFalse(backing.putAll(bUnmod));
		TestContext.assertFalse(backing.putAll(bShared));
		TestContext.assertFalse(bShared.putAll(bSharedUnmod));
		try {
			final FastIntIntMap clonedMap = (FastIntIntMap) backing.clone();
			TestContext.assertTrue(clonedMap.unmodifiable() != bUnmod);
			TestContext.assertTrue(clonedMap.entrySet() != backing.entrySet());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkIntLongMapEntrySet() {
		final int k1 = Integer.MIN_VALUE;
		final int k2 = 1;
		final int k3 = 42;
		final int kAbsent = 9999;
		final long v1 = Long.MIN_VALUE;
		final long v2 = 0L;
		final long v3 = Long.MAX_VALUE;
		final long vUpd1 = 0x100000001L;
		final long vUpd2 = 99L;
		final long wrongVal = 888L;
		final FastIntLongMap empty = new FastIntLongMap();
		final FastIntLongMap.EntrySet emptyEs = empty.entrySet();
		TestContext.assertTrue(emptyEs == empty.entrySet());
		TestContext.assertTrue(emptyEs.isEmpty());
		TestContext.assertEquals(0, emptyEs.size());
		TestContext.assertFalse(emptyEs.contains(k1, v1));
		final FastIntLongMap.EntryIterator emptyIt = emptyEs.iterator();
		TestContext.assertFalse(emptyIt.hasNext());
		TestContext.assertFalse(empty.entryIterator().hasNext());
		boolean noMoreEmpty = false;
		try { emptyIt.next(); } catch(final NoSuchElementException ex) { noMoreEmpty = true; }
		TestContext.assertTrue(noMoreEmpty);
		final FastIntLongMap.Entry uninitEntry = (FastIntLongMap.Entry) emptyIt;
		TestContext.assertTrue(uninitEntry.equals(uninitEntry));
		TestContext.assertFalse(uninitEntry.equals(null));
		uninitEntry.hashCode();
		TestContext.assertNotNull(uninitEntry.toString());
		int badBeforeNext = 0;
		try { uninitEntry.getKey(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.getValue(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.setValue(v1); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { emptyIt.remove(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		TestContext.assertEquals(4, badBeforeNext);
		empty.put(k1, v1);
		TestContext.assertTrue(empty.removeKey(k1));
		final FastIntLongMap.EntryIterator tombIt = empty.entryIterator();
		TestContext.assertFalse(tombIt.hasNext());
		boolean noMoreTomb = false;
		try { tombIt.next(); } catch(final NoSuchElementException ex) { noMoreTomb = true; }
		TestContext.assertTrue(noMoreTomb);
		final FastIntLongMap sharedEmpty = (FastIntLongMap) empty.shared();
		TestContext.assertTrue(sharedEmpty.entrySet() == sharedEmpty.entrySet());
		TestContext.assertFalse(sharedEmpty.entrySet().iterator().hasNext());
		TestContext.assertFalse(sharedEmpty.entryIterator().hasNext());
		final FastIntLongMap map = new FastIntLongMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastIntLongMap.EntrySet es = map.entrySet();
		TestContext.assertTrue(es == map.entrySet());
		TestContext.assertEquals(3, es.size());
		TestContext.assertFalse(es.isEmpty());
		TestContext.assertTrue(map.containsEntry(k1, v1));
		TestContext.assertTrue(map.containsEntry(k2, v2));
		TestContext.assertTrue(map.containsEntry(k3, v3));
		TestContext.assertFalse(map.containsEntry(k1, wrongVal));
		TestContext.assertFalse(map.containsEntry(kAbsent, v1));
		TestContext.assertFalse(map.containsEntry(kAbsent, v2));
		TestContext.assertTrue(es.contains(k1, v1));
		TestContext.assertTrue(es.contains(k2, v2));
		TestContext.assertFalse(es.contains(k1, wrongVal));
		TestContext.assertFalse(es.contains(kAbsent, v1));
		final FastIntLongMap unmod = (FastIntLongMap) map.unmodifiable();
		final FastIntLongMap shared = (FastIntLongMap) map.shared();
		final FastIntLongMap sharedUnmod = (FastIntLongMap) shared.unmodifiable();
		TestContext.assertTrue(unmod == map.unmodifiable());
		TestContext.assertTrue(sharedUnmod == shared.unmodifiable());
		TestContext.assertTrue(unmod.entrySet() == unmod.entrySet());
		TestContext.assertTrue(shared.entrySet() == shared.entrySet());
		TestContext.assertTrue(sharedUnmod.entrySet() == sharedUnmod.entrySet());
		TestContext.assertTrue(es.equals(es));
		TestContext.assertFalse(es.equals(null));
		TestContext.assertTrue(es.equals(unmod.entrySet()));
		TestContext.assertTrue(unmod.entrySet().equals(es));
		TestContext.assertTrue(es.equals(shared.entrySet()));
		TestContext.assertTrue(shared.entrySet().equals(es));
		TestContext.assertTrue(sharedUnmod.entrySet().equals(es));
		TestContext.assertEquals(map.hashCode(), es.hashCode());
		TestContext.assertEquals(map.hashCode(), unmod.entrySet().hashCode());
		TestContext.assertEquals(map.hashCode(), shared.entrySet().hashCode());
		TestContext.assertEquals(map.toString(), es.toString());
		TestContext.assertEquals(map.toString(), unmod.entrySet().toString());
		TestContext.assertTrue(unmod.containsEntry(k1, v1));
		TestContext.assertFalse(unmod.containsEntry(k1, wrongVal));
		TestContext.assertTrue(shared.containsEntry(k2, v2));
		TestContext.assertFalse(shared.containsEntry(kAbsent, v2));
		TestContext.assertTrue(sharedUnmod.containsEntry(k3, v3));
		final FastIntLongMap.EntryIterator scan = es.iterator();
		FastIntLongMap.Entry firstFlyweight = null;
		int count = 0;
		while(scan.hasNext()) {
			final FastIntLongMap.Entry entry = scan.next();
			if(firstFlyweight == null) {
				firstFlyweight = entry;
			}
			else {
				TestContext.assertTrue(firstFlyweight == entry);
			}
			TestContext.assertTrue(entry.equals(entry));
			entry.hashCode();
			TestContext.assertEquals(entry.getKey() + "=" + entry.getValue(), entry.toString());
			TestContext.assertTrue(map.containsEntry(entry.getKey(), entry.getValue()));
			++count;
		}
		TestContext.assertEquals(3, count);
		final FastIntLongMap.EntryIterator it = map.entryIterator();
		TestContext.assertTrue(it.hasNext());
		final FastIntLongMap.Entry pair = it.next();
		final int curKey = pair.getKey();
		map.put(curKey, vUpd1);
		TestContext.assertTrue((pair.getValue()) == (vUpd1));
		map.ensureCapacity(128);
		final long prevVal = pair.setValue(vUpd2);
		TestContext.assertTrue((prevVal) == (vUpd1));
		TestContext.assertTrue((pair.getValue()) == (vUpd2));
		TestContext.assertTrue(map.containsEntry(curKey, vUpd2));
		it.next();
		final int remKey = pair.getKey();
		map.ensureCapacity(256);
		it.remove();
		TestContext.assertFalse(map.containsKey(remKey));
		TestContext.assertEquals(2, map.size());
		boolean doubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { doubleRem = true; }
		TestContext.assertTrue(doubleRem);
		TestContext.assertEquals(remKey, pair.getKey());
		final long detachedPrev = pair.setValue(v1);
		TestContext.assertFalse(map.containsKey(remKey));
		it.next();
		final int extKey = pair.getKey();
		final long extOrig = pair.getValue();
		TestContext.assertTrue(map.removeKey(extKey));
		TestContext.assertEquals(1, map.size());
		final long extCur = pair.getValue();
		TestContext.assertTrue((extCur) == (extOrig));
		final long extDetPrev = pair.setValue(vUpd1);
		TestContext.assertTrue((extDetPrev) == (extOrig));
		TestContext.assertFalse(map.containsKey(extKey));
		it.remove();
		TestContext.assertEquals(1, map.size());
		boolean extDoubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { extDoubleRem = true; }
		TestContext.assertTrue(extDoubleRem);
		TestContext.assertFalse(es.remove(curKey, wrongVal));
		TestContext.assertEquals(1, es.size());
		TestContext.assertTrue(es.remove(curKey, vUpd2));
		TestContext.assertTrue(es.isEmpty());
		TestContext.assertEquals(0, map.size());
		map.put(k1, v1);
		TestContext.assertEquals(1, map.size());
		es.clear();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(es.isEmpty());
		final FastIntLongMap backing = new FastIntLongMap();
		backing.put(k1, v1);
		backing.put(k2, v2);
		backing.put(k3, v3);
		final FastIntLongMap bUnmod = (FastIntLongMap) backing.unmodifiable();
		final FastIntLongMap bShared = (FastIntLongMap) backing.shared();
		final FastIntLongMap bSharedUnmod = (FastIntLongMap) bShared.unmodifiable();
		final FastIntLongMap.EntrySet uEs = bUnmod.entrySet();
		final FastIntLongMap.EntrySet sEs = bShared.entrySet();
		final FastIntLongMap.EntrySet suEs = bSharedUnmod.entrySet();
		TestContext.assertTrue(uEs == bUnmod.entrySet());
		TestContext.assertTrue(sEs == bShared.entrySet());
		TestContext.assertTrue(suEs == bSharedUnmod.entrySet());
		for(int pass = 0; pass < 2; ++pass) {
			StackContext.enter();
			try {
				int scCount = 0;
				final FastIntLongMap.EntryIterator pIt = backing.entrySet().iterator();
				while(pIt.hasNext()) { final FastIntLongMap.Entry pE = pIt.next(); TestContext.assertTrue(backing.containsEntry(pE.getKey(), pE.getValue())); ++scCount; }
				TestContext.assertEquals(3, scCount);
				int scShort = 0;
				final FastIntLongMap.EntryIterator pShort = backing.entryIterator();
				while(pShort.hasNext()) { pShort.next(); ++scShort; }
				TestContext.assertEquals(3, scShort);
				int uCount = 0;
				final FastIntLongMap.EntryIterator puIt = uEs.iterator();
				while(puIt.hasNext()) { puIt.next(); ++uCount; }
				TestContext.assertEquals(3, uCount);
				int sCount = 0;
				final FastIntLongMap.EntryIterator psIt = sEs.iterator();
				while(psIt.hasNext()) { psIt.next(); ++sCount; }
				TestContext.assertEquals(3, sCount);
				int suCount = 0;
				final FastIntLongMap.EntryIterator psuIt = bSharedUnmod.entryIterator();
				while(psuIt.hasNext()) { psuIt.next(); ++suCount; }
				TestContext.assertEquals(3, suCount);
			}
			finally {
				StackContext.exit();
			}
		}
		final FastIntLongMap.EntryIterator sit = sEs.iterator();
		final FastIntLongMap.Entry sPair = sit.next();
		final int sk1 = sPair.getKey();
		bShared.put(sk1, vUpd1);
		bShared.ensureCapacity(128);
		sPair.setValue(vUpd2);
		TestContext.assertTrue((sPair.getValue()) == (vUpd2));
		TestContext.assertTrue(bShared.containsEntry(sk1, vUpd2));
		sit.remove();
		TestContext.assertFalse(bShared.containsKey(sk1));
		bShared.put(sk1, v1);
		final FastIntLongMap.EntryIterator uit = uEs.iterator();
		int unmodReject = 0;
		try { uEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uEs.clear(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { ((FastIntLongMap.Entry) uit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		final FastIntLongMap.Entry uPair = uit.next();
		TestContext.assertTrue((uPair.getValue()) == (backing.get(uPair.getKey())));
		try { uPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		TestContext.assertEquals(6, unmodReject);
		final FastIntLongMap.EntryIterator suit = suEs.iterator();
		int sUnmodReject = 0;
		try { suEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suEs.clear(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { ((FastIntLongMap.Entry) suit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		final FastIntLongMap.Entry suPair = suit.next();
		TestContext.assertTrue((suPair.getValue()) == (bShared.get(suPair.getKey())));
		try { suPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		TestContext.assertEquals(6, sUnmodReject);
		final FastIntLongMap copiedFromUnmod = new FastIntLongMap();
		TestContext.assertTrue(copiedFromUnmod.putAll(bUnmod));
		TestContext.assertTrue(copiedFromUnmod.equals(backing));
		final FastIntLongMap copiedFromShared = new FastIntLongMap();
		TestContext.assertTrue(copiedFromShared.putAll(bShared));
		TestContext.assertTrue(copiedFromShared.equals(backing));
		TestContext.assertFalse(backing.putAll(bUnmod));
		TestContext.assertFalse(backing.putAll(bShared));
		TestContext.assertFalse(bShared.putAll(bSharedUnmod));
		try {
			final FastIntLongMap clonedMap = (FastIntLongMap) backing.clone();
			TestContext.assertTrue(clonedMap.unmodifiable() != bUnmod);
			TestContext.assertTrue(clonedMap.entrySet() != backing.entrySet());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkIntObjectMapEntrySet() {
		final int k1 = Integer.MIN_VALUE;
		final int k2 = 1;
		final int k3 = 42;
		final int kAbsent = 9999;
		final Object v1 = "v1";
		final Object v2 = null;
		final Object v3 = "v3";
		final Object vUpd1 = "upd1";
		final Object vUpd2 = "upd2";
		final Object wrongVal = "wrong";
		final FastIntObjectMap empty = new FastIntObjectMap();
		final FastIntObjectMap.EntrySet emptyEs = empty.entrySet();
		TestContext.assertTrue(emptyEs == empty.entrySet());
		TestContext.assertTrue(emptyEs.isEmpty());
		TestContext.assertEquals(0, emptyEs.size());
		TestContext.assertFalse(emptyEs.contains(k1, v1));
		final FastIntObjectMap.EntryIterator emptyIt = emptyEs.iterator();
		TestContext.assertFalse(emptyIt.hasNext());
		TestContext.assertFalse(empty.entryIterator().hasNext());
		boolean noMoreEmpty = false;
		try { emptyIt.next(); } catch(final NoSuchElementException ex) { noMoreEmpty = true; }
		TestContext.assertTrue(noMoreEmpty);
		final FastIntObjectMap.Entry uninitEntry = (FastIntObjectMap.Entry) emptyIt;
		TestContext.assertTrue(uninitEntry.equals(uninitEntry));
		TestContext.assertFalse(uninitEntry.equals(null));
		uninitEntry.hashCode();
		TestContext.assertNotNull(uninitEntry.toString());
		int badBeforeNext = 0;
		try { uninitEntry.getKey(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.getValue(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.setValue(v1); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { emptyIt.remove(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		TestContext.assertEquals(4, badBeforeNext);
		empty.put(k1, v1);
		TestContext.assertTrue(empty.removeKey(k1));
		final FastIntObjectMap.EntryIterator tombIt = empty.entryIterator();
		TestContext.assertFalse(tombIt.hasNext());
		boolean noMoreTomb = false;
		try { tombIt.next(); } catch(final NoSuchElementException ex) { noMoreTomb = true; }
		TestContext.assertTrue(noMoreTomb);
		final FastIntObjectMap sharedEmpty = (FastIntObjectMap) empty.shared();
		TestContext.assertTrue(sharedEmpty.entrySet() == sharedEmpty.entrySet());
		TestContext.assertFalse(sharedEmpty.entrySet().iterator().hasNext());
		TestContext.assertFalse(sharedEmpty.entryIterator().hasNext());
		final FastIntObjectMap map = new FastIntObjectMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastIntObjectMap.EntrySet es = map.entrySet();
		TestContext.assertTrue(es == map.entrySet());
		TestContext.assertEquals(3, es.size());
		TestContext.assertFalse(es.isEmpty());
		TestContext.assertTrue(map.containsEntry(k1, v1));
		TestContext.assertTrue(map.containsEntry(k2, v2));
		TestContext.assertTrue(map.containsEntry(k3, v3));
		TestContext.assertFalse(map.containsEntry(k1, wrongVal));
		TestContext.assertFalse(map.containsEntry(kAbsent, v1));
		TestContext.assertFalse(map.containsEntry(kAbsent, v2));
		TestContext.assertTrue(es.contains(k1, v1));
		TestContext.assertTrue(es.contains(k2, v2));
		TestContext.assertFalse(es.contains(k1, wrongVal));
		TestContext.assertFalse(es.contains(kAbsent, v1));
		TestContext.assertTrue(map.containsEntry(k1, new String("v1")));
		TestContext.assertTrue(es.contains(k1, new String("v1")));
		TestContext.assertFalse(map.containsEntry(k2, "null"));
		final FastIntObjectMap unmod = (FastIntObjectMap) map.unmodifiable();
		final FastIntObjectMap shared = (FastIntObjectMap) map.shared();
		final FastIntObjectMap sharedUnmod = (FastIntObjectMap) shared.unmodifiable();
		TestContext.assertTrue(unmod == map.unmodifiable());
		TestContext.assertTrue(sharedUnmod == shared.unmodifiable());
		TestContext.assertTrue(unmod.entrySet() == unmod.entrySet());
		TestContext.assertTrue(shared.entrySet() == shared.entrySet());
		TestContext.assertTrue(sharedUnmod.entrySet() == sharedUnmod.entrySet());
		TestContext.assertTrue(es.equals(es));
		TestContext.assertFalse(es.equals(null));
		TestContext.assertTrue(es.equals(unmod.entrySet()));
		TestContext.assertTrue(unmod.entrySet().equals(es));
		TestContext.assertTrue(es.equals(shared.entrySet()));
		TestContext.assertTrue(shared.entrySet().equals(es));
		TestContext.assertTrue(sharedUnmod.entrySet().equals(es));
		TestContext.assertEquals(map.hashCode(), es.hashCode());
		TestContext.assertEquals(map.hashCode(), unmod.entrySet().hashCode());
		TestContext.assertEquals(map.hashCode(), shared.entrySet().hashCode());
		TestContext.assertEquals(map.toString(), es.toString());
		TestContext.assertEquals(map.toString(), unmod.entrySet().toString());
		TestContext.assertTrue(unmod.containsEntry(k1, v1));
		TestContext.assertFalse(unmod.containsEntry(k1, wrongVal));
		TestContext.assertTrue(shared.containsEntry(k2, v2));
		TestContext.assertFalse(shared.containsEntry(kAbsent, v2));
		TestContext.assertTrue(sharedUnmod.containsEntry(k3, v3));
		final FastIntObjectMap.EntryIterator scan = es.iterator();
		FastIntObjectMap.Entry firstFlyweight = null;
		int count = 0;
		while(scan.hasNext()) {
			final FastIntObjectMap.Entry entry = scan.next();
			if(firstFlyweight == null) {
				firstFlyweight = entry;
			}
			else {
				TestContext.assertTrue(firstFlyweight == entry);
			}
			TestContext.assertTrue(entry.equals(entry));
			entry.hashCode();
			TestContext.assertEquals(entry.getKey() + "=" + entry.getValue(), entry.toString());
			TestContext.assertTrue(map.containsEntry(entry.getKey(), entry.getValue()));
			++count;
		}
		TestContext.assertEquals(3, count);
		final FastIntObjectMap.EntryIterator it = map.entryIterator();
		TestContext.assertTrue(it.hasNext());
		final FastIntObjectMap.Entry pair = it.next();
		final int curKey = pair.getKey();
		map.put(curKey, vUpd1);
		TestContext.assertTrue(((vUpd1) == null ? (pair.getValue()) == null : (vUpd1).equals(pair.getValue())));
		map.ensureCapacity(128);
		final Object prevVal = pair.setValue(vUpd2);
		TestContext.assertTrue(((vUpd1) == null ? (prevVal) == null : (vUpd1).equals(prevVal)));
		TestContext.assertTrue(((vUpd2) == null ? (pair.getValue()) == null : (vUpd2).equals(pair.getValue())));
		TestContext.assertTrue(map.containsEntry(curKey, vUpd2));
		it.next();
		final int remKey = pair.getKey();
		map.ensureCapacity(256);
		it.remove();
		TestContext.assertFalse(map.containsKey(remKey));
		TestContext.assertEquals(2, map.size());
		boolean doubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { doubleRem = true; }
		TestContext.assertTrue(doubleRem);
		TestContext.assertEquals(remKey, pair.getKey());
		final Object detachedPrev = pair.setValue(v1);
		TestContext.assertFalse(map.containsKey(remKey));
		it.next();
		final int extKey = pair.getKey();
		final Object extOrig = pair.getValue();
		TestContext.assertTrue(map.removeKey(extKey));
		TestContext.assertEquals(1, map.size());
		final Object extCur = pair.getValue();
		TestContext.assertTrue(((extOrig) == null ? (extCur) == null : (extOrig).equals(extCur)));
		final Object extDetPrev = pair.setValue(vUpd1);
		TestContext.assertTrue(((extOrig) == null ? (extDetPrev) == null : (extOrig).equals(extDetPrev)));
		TestContext.assertFalse(map.containsKey(extKey));
		it.remove();
		TestContext.assertEquals(1, map.size());
		boolean extDoubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { extDoubleRem = true; }
		TestContext.assertTrue(extDoubleRem);
		TestContext.assertFalse(es.remove(curKey, wrongVal));
		TestContext.assertEquals(1, es.size());
		TestContext.assertTrue(es.remove(curKey, vUpd2));
		TestContext.assertTrue(es.isEmpty());
		TestContext.assertEquals(0, map.size());
		map.put(k1, v1);
		TestContext.assertEquals(1, map.size());
		es.clear();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(es.isEmpty());
		final FastIntObjectMap backing = new FastIntObjectMap();
		backing.put(k1, v1);
		backing.put(k2, v2);
		backing.put(k3, v3);
		final FastIntObjectMap bUnmod = (FastIntObjectMap) backing.unmodifiable();
		final FastIntObjectMap bShared = (FastIntObjectMap) backing.shared();
		final FastIntObjectMap bSharedUnmod = (FastIntObjectMap) bShared.unmodifiable();
		final FastIntObjectMap.EntrySet uEs = bUnmod.entrySet();
		final FastIntObjectMap.EntrySet sEs = bShared.entrySet();
		final FastIntObjectMap.EntrySet suEs = bSharedUnmod.entrySet();
		TestContext.assertTrue(uEs == bUnmod.entrySet());
		TestContext.assertTrue(sEs == bShared.entrySet());
		TestContext.assertTrue(suEs == bSharedUnmod.entrySet());
		for(int pass = 0; pass < 2; ++pass) {
			StackContext.enter();
			try {
				int scCount = 0;
				final FastIntObjectMap.EntryIterator pIt = backing.entrySet().iterator();
				while(pIt.hasNext()) { final FastIntObjectMap.Entry pE = pIt.next(); TestContext.assertTrue(backing.containsEntry(pE.getKey(), pE.getValue())); ++scCount; }
				TestContext.assertEquals(3, scCount);
				int scShort = 0;
				final FastIntObjectMap.EntryIterator pShort = backing.entryIterator();
				while(pShort.hasNext()) { pShort.next(); ++scShort; }
				TestContext.assertEquals(3, scShort);
				int uCount = 0;
				final FastIntObjectMap.EntryIterator puIt = uEs.iterator();
				while(puIt.hasNext()) { puIt.next(); ++uCount; }
				TestContext.assertEquals(3, uCount);
				int sCount = 0;
				final FastIntObjectMap.EntryIterator psIt = sEs.iterator();
				while(psIt.hasNext()) { psIt.next(); ++sCount; }
				TestContext.assertEquals(3, sCount);
				int suCount = 0;
				final FastIntObjectMap.EntryIterator psuIt = bSharedUnmod.entryIterator();
				while(psuIt.hasNext()) { psuIt.next(); ++suCount; }
				TestContext.assertEquals(3, suCount);
			}
			finally {
				StackContext.exit();
			}
		}
		final FastIntObjectMap.EntryIterator sit = sEs.iterator();
		final FastIntObjectMap.Entry sPair = sit.next();
		final int sk1 = sPair.getKey();
		bShared.put(sk1, vUpd1);
		bShared.ensureCapacity(128);
		sPair.setValue(vUpd2);
		TestContext.assertTrue(((vUpd2) == null ? (sPair.getValue()) == null : (vUpd2).equals(sPair.getValue())));
		TestContext.assertTrue(bShared.containsEntry(sk1, vUpd2));
		sit.remove();
		TestContext.assertFalse(bShared.containsKey(sk1));
		bShared.put(sk1, v1);
		final FastIntObjectMap.EntryIterator uit = uEs.iterator();
		int unmodReject = 0;
		try { uEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uEs.clear(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { ((FastIntObjectMap.Entry) uit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		final FastIntObjectMap.Entry uPair = uit.next();
		TestContext.assertTrue(((backing.get(uPair.getKey())) == null ? (uPair.getValue()) == null : (backing.get(uPair.getKey())).equals(uPair.getValue())));
		try { uPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		TestContext.assertEquals(6, unmodReject);
		final FastIntObjectMap.EntryIterator suit = suEs.iterator();
		int sUnmodReject = 0;
		try { suEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suEs.clear(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { ((FastIntObjectMap.Entry) suit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		final FastIntObjectMap.Entry suPair = suit.next();
		TestContext.assertTrue(((bShared.get(suPair.getKey())) == null ? (suPair.getValue()) == null : (bShared.get(suPair.getKey())).equals(suPair.getValue())));
		try { suPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		TestContext.assertEquals(6, sUnmodReject);
		final FastIntObjectMap copiedFromUnmod = new FastIntObjectMap();
		TestContext.assertTrue(copiedFromUnmod.putAll(bUnmod));
		TestContext.assertTrue(copiedFromUnmod.equals(backing));
		final FastIntObjectMap copiedFromShared = new FastIntObjectMap();
		TestContext.assertTrue(copiedFromShared.putAll(bShared));
		TestContext.assertTrue(copiedFromShared.equals(backing));
		TestContext.assertFalse(backing.putAll(bUnmod));
		TestContext.assertFalse(backing.putAll(bShared));
		TestContext.assertFalse(bShared.putAll(bSharedUnmod));
		try {
			final FastIntObjectMap clonedMap = (FastIntObjectMap) backing.clone();
			TestContext.assertTrue(clonedMap.unmodifiable() != bUnmod);
			TestContext.assertTrue(clonedMap.entrySet() != backing.entrySet());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkIntShortMapEntrySet() {
		final int k1 = Integer.MIN_VALUE;
		final int k2 = 1;
		final int k3 = 42;
		final int kAbsent = 9999;
		final short v1 = Short.MIN_VALUE;
		final short v2 = (short) 0;
		final short v3 = Short.MAX_VALUE;
		final short vUpd1 = (short) 123;
		final short vUpd2 = (short) 456;
		final short wrongVal = (short) 777;
		final FastIntShortMap empty = new FastIntShortMap();
		final FastIntShortMap.EntrySet emptyEs = empty.entrySet();
		TestContext.assertTrue(emptyEs == empty.entrySet());
		TestContext.assertTrue(emptyEs.isEmpty());
		TestContext.assertEquals(0, emptyEs.size());
		TestContext.assertFalse(emptyEs.contains(k1, v1));
		final FastIntShortMap.EntryIterator emptyIt = emptyEs.iterator();
		TestContext.assertFalse(emptyIt.hasNext());
		TestContext.assertFalse(empty.entryIterator().hasNext());
		boolean noMoreEmpty = false;
		try { emptyIt.next(); } catch(final NoSuchElementException ex) { noMoreEmpty = true; }
		TestContext.assertTrue(noMoreEmpty);
		final FastIntShortMap.Entry uninitEntry = (FastIntShortMap.Entry) emptyIt;
		TestContext.assertTrue(uninitEntry.equals(uninitEntry));
		TestContext.assertFalse(uninitEntry.equals(null));
		uninitEntry.hashCode();
		TestContext.assertNotNull(uninitEntry.toString());
		int badBeforeNext = 0;
		try { uninitEntry.getKey(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.getValue(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.setValue(v1); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { emptyIt.remove(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		TestContext.assertEquals(4, badBeforeNext);
		empty.put(k1, v1);
		TestContext.assertTrue(empty.removeKey(k1));
		final FastIntShortMap.EntryIterator tombIt = empty.entryIterator();
		TestContext.assertFalse(tombIt.hasNext());
		boolean noMoreTomb = false;
		try { tombIt.next(); } catch(final NoSuchElementException ex) { noMoreTomb = true; }
		TestContext.assertTrue(noMoreTomb);
		final FastIntShortMap sharedEmpty = (FastIntShortMap) empty.shared();
		TestContext.assertTrue(sharedEmpty.entrySet() == sharedEmpty.entrySet());
		TestContext.assertFalse(sharedEmpty.entrySet().iterator().hasNext());
		TestContext.assertFalse(sharedEmpty.entryIterator().hasNext());
		final FastIntShortMap map = new FastIntShortMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastIntShortMap.EntrySet es = map.entrySet();
		TestContext.assertTrue(es == map.entrySet());
		TestContext.assertEquals(3, es.size());
		TestContext.assertFalse(es.isEmpty());
		TestContext.assertTrue(map.containsEntry(k1, v1));
		TestContext.assertTrue(map.containsEntry(k2, v2));
		TestContext.assertTrue(map.containsEntry(k3, v3));
		TestContext.assertFalse(map.containsEntry(k1, wrongVal));
		TestContext.assertFalse(map.containsEntry(kAbsent, v1));
		TestContext.assertFalse(map.containsEntry(kAbsent, v2));
		TestContext.assertTrue(es.contains(k1, v1));
		TestContext.assertTrue(es.contains(k2, v2));
		TestContext.assertFalse(es.contains(k1, wrongVal));
		TestContext.assertFalse(es.contains(kAbsent, v1));
		final FastIntShortMap unmod = (FastIntShortMap) map.unmodifiable();
		final FastIntShortMap shared = (FastIntShortMap) map.shared();
		final FastIntShortMap sharedUnmod = (FastIntShortMap) shared.unmodifiable();
		TestContext.assertTrue(unmod == map.unmodifiable());
		TestContext.assertTrue(sharedUnmod == shared.unmodifiable());
		TestContext.assertTrue(unmod.entrySet() == unmod.entrySet());
		TestContext.assertTrue(shared.entrySet() == shared.entrySet());
		TestContext.assertTrue(sharedUnmod.entrySet() == sharedUnmod.entrySet());
		TestContext.assertTrue(es.equals(es));
		TestContext.assertFalse(es.equals(null));
		TestContext.assertTrue(es.equals(unmod.entrySet()));
		TestContext.assertTrue(unmod.entrySet().equals(es));
		TestContext.assertTrue(es.equals(shared.entrySet()));
		TestContext.assertTrue(shared.entrySet().equals(es));
		TestContext.assertTrue(sharedUnmod.entrySet().equals(es));
		TestContext.assertEquals(map.hashCode(), es.hashCode());
		TestContext.assertEquals(map.hashCode(), unmod.entrySet().hashCode());
		TestContext.assertEquals(map.hashCode(), shared.entrySet().hashCode());
		TestContext.assertEquals(map.toString(), es.toString());
		TestContext.assertEquals(map.toString(), unmod.entrySet().toString());
		TestContext.assertTrue(unmod.containsEntry(k1, v1));
		TestContext.assertFalse(unmod.containsEntry(k1, wrongVal));
		TestContext.assertTrue(shared.containsEntry(k2, v2));
		TestContext.assertFalse(shared.containsEntry(kAbsent, v2));
		TestContext.assertTrue(sharedUnmod.containsEntry(k3, v3));
		final FastIntShortMap.EntryIterator scan = es.iterator();
		FastIntShortMap.Entry firstFlyweight = null;
		int count = 0;
		while(scan.hasNext()) {
			final FastIntShortMap.Entry entry = scan.next();
			if(firstFlyweight == null) {
				firstFlyweight = entry;
			}
			else {
				TestContext.assertTrue(firstFlyweight == entry);
			}
			TestContext.assertTrue(entry.equals(entry));
			entry.hashCode();
			TestContext.assertEquals(entry.getKey() + "=" + entry.getValue(), entry.toString());
			TestContext.assertTrue(map.containsEntry(entry.getKey(), entry.getValue()));
			++count;
		}
		TestContext.assertEquals(3, count);
		final FastIntShortMap.EntryIterator it = map.entryIterator();
		TestContext.assertTrue(it.hasNext());
		final FastIntShortMap.Entry pair = it.next();
		final int curKey = pair.getKey();
		map.put(curKey, vUpd1);
		TestContext.assertTrue((pair.getValue()) == (vUpd1));
		map.ensureCapacity(128);
		final short prevVal = pair.setValue(vUpd2);
		TestContext.assertTrue((prevVal) == (vUpd1));
		TestContext.assertTrue((pair.getValue()) == (vUpd2));
		TestContext.assertTrue(map.containsEntry(curKey, vUpd2));
		it.next();
		final int remKey = pair.getKey();
		map.ensureCapacity(256);
		it.remove();
		TestContext.assertFalse(map.containsKey(remKey));
		TestContext.assertEquals(2, map.size());
		boolean doubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { doubleRem = true; }
		TestContext.assertTrue(doubleRem);
		TestContext.assertEquals(remKey, pair.getKey());
		final short detachedPrev = pair.setValue(v1);
		TestContext.assertFalse(map.containsKey(remKey));
		it.next();
		final int extKey = pair.getKey();
		final short extOrig = pair.getValue();
		TestContext.assertTrue(map.removeKey(extKey));
		TestContext.assertEquals(1, map.size());
		final short extCur = pair.getValue();
		TestContext.assertTrue((extCur) == (extOrig));
		final short extDetPrev = pair.setValue(vUpd1);
		TestContext.assertTrue((extDetPrev) == (extOrig));
		TestContext.assertFalse(map.containsKey(extKey));
		it.remove();
		TestContext.assertEquals(1, map.size());
		boolean extDoubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { extDoubleRem = true; }
		TestContext.assertTrue(extDoubleRem);
		TestContext.assertFalse(es.remove(curKey, wrongVal));
		TestContext.assertEquals(1, es.size());
		TestContext.assertTrue(es.remove(curKey, vUpd2));
		TestContext.assertTrue(es.isEmpty());
		TestContext.assertEquals(0, map.size());
		map.put(k1, v1);
		TestContext.assertEquals(1, map.size());
		es.clear();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(es.isEmpty());
		final FastIntShortMap backing = new FastIntShortMap();
		backing.put(k1, v1);
		backing.put(k2, v2);
		backing.put(k3, v3);
		final FastIntShortMap bUnmod = (FastIntShortMap) backing.unmodifiable();
		final FastIntShortMap bShared = (FastIntShortMap) backing.shared();
		final FastIntShortMap bSharedUnmod = (FastIntShortMap) bShared.unmodifiable();
		final FastIntShortMap.EntrySet uEs = bUnmod.entrySet();
		final FastIntShortMap.EntrySet sEs = bShared.entrySet();
		final FastIntShortMap.EntrySet suEs = bSharedUnmod.entrySet();
		TestContext.assertTrue(uEs == bUnmod.entrySet());
		TestContext.assertTrue(sEs == bShared.entrySet());
		TestContext.assertTrue(suEs == bSharedUnmod.entrySet());
		for(int pass = 0; pass < 2; ++pass) {
			StackContext.enter();
			try {
				int scCount = 0;
				final FastIntShortMap.EntryIterator pIt = backing.entrySet().iterator();
				while(pIt.hasNext()) { final FastIntShortMap.Entry pE = pIt.next(); TestContext.assertTrue(backing.containsEntry(pE.getKey(), pE.getValue())); ++scCount; }
				TestContext.assertEquals(3, scCount);
				int scShort = 0;
				final FastIntShortMap.EntryIterator pShort = backing.entryIterator();
				while(pShort.hasNext()) { pShort.next(); ++scShort; }
				TestContext.assertEquals(3, scShort);
				int uCount = 0;
				final FastIntShortMap.EntryIterator puIt = uEs.iterator();
				while(puIt.hasNext()) { puIt.next(); ++uCount; }
				TestContext.assertEquals(3, uCount);
				int sCount = 0;
				final FastIntShortMap.EntryIterator psIt = sEs.iterator();
				while(psIt.hasNext()) { psIt.next(); ++sCount; }
				TestContext.assertEquals(3, sCount);
				int suCount = 0;
				final FastIntShortMap.EntryIterator psuIt = bSharedUnmod.entryIterator();
				while(psuIt.hasNext()) { psuIt.next(); ++suCount; }
				TestContext.assertEquals(3, suCount);
			}
			finally {
				StackContext.exit();
			}
		}
		final FastIntShortMap.EntryIterator sit = sEs.iterator();
		final FastIntShortMap.Entry sPair = sit.next();
		final int sk1 = sPair.getKey();
		bShared.put(sk1, vUpd1);
		bShared.ensureCapacity(128);
		sPair.setValue(vUpd2);
		TestContext.assertTrue((sPair.getValue()) == (vUpd2));
		TestContext.assertTrue(bShared.containsEntry(sk1, vUpd2));
		sit.remove();
		TestContext.assertFalse(bShared.containsKey(sk1));
		bShared.put(sk1, v1);
		final FastIntShortMap.EntryIterator uit = uEs.iterator();
		int unmodReject = 0;
		try { uEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uEs.clear(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { ((FastIntShortMap.Entry) uit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		final FastIntShortMap.Entry uPair = uit.next();
		TestContext.assertTrue((uPair.getValue()) == (backing.get(uPair.getKey())));
		try { uPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		TestContext.assertEquals(6, unmodReject);
		final FastIntShortMap.EntryIterator suit = suEs.iterator();
		int sUnmodReject = 0;
		try { suEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suEs.clear(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { ((FastIntShortMap.Entry) suit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		final FastIntShortMap.Entry suPair = suit.next();
		TestContext.assertTrue((suPair.getValue()) == (bShared.get(suPair.getKey())));
		try { suPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		TestContext.assertEquals(6, sUnmodReject);
		final FastIntShortMap copiedFromUnmod = new FastIntShortMap();
		TestContext.assertTrue(copiedFromUnmod.putAll(bUnmod));
		TestContext.assertTrue(copiedFromUnmod.equals(backing));
		final FastIntShortMap copiedFromShared = new FastIntShortMap();
		TestContext.assertTrue(copiedFromShared.putAll(bShared));
		TestContext.assertTrue(copiedFromShared.equals(backing));
		TestContext.assertFalse(backing.putAll(bUnmod));
		TestContext.assertFalse(backing.putAll(bShared));
		TestContext.assertFalse(bShared.putAll(bSharedUnmod));
		try {
			final FastIntShortMap clonedMap = (FastIntShortMap) backing.clone();
			TestContext.assertTrue(clonedMap.unmodifiable() != bUnmod);
			TestContext.assertTrue(clonedMap.entrySet() != backing.entrySet());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkLongBooleanMapEntrySet() {
		final long k1 = Long.MIN_VALUE;
		final long k2 = 0x100000001L;
		final long k3 = 42L;
		final long kAbsent = 9999999999L;
		final boolean v1 = true;
		final boolean v2 = false;
		final boolean v3 = true;
		final boolean vUpd1 = false;
		final boolean vUpd2 = true;
		final boolean wrongVal = false;
		final FastLongBooleanMap empty = new FastLongBooleanMap();
		final FastLongBooleanMap.EntrySet emptyEs = empty.entrySet();
		TestContext.assertTrue(emptyEs == empty.entrySet());
		TestContext.assertTrue(emptyEs.isEmpty());
		TestContext.assertEquals(0, emptyEs.size());
		TestContext.assertFalse(emptyEs.contains(k1, v1));
		final FastLongBooleanMap.EntryIterator emptyIt = emptyEs.iterator();
		TestContext.assertFalse(emptyIt.hasNext());
		TestContext.assertFalse(empty.entryIterator().hasNext());
		boolean noMoreEmpty = false;
		try { emptyIt.next(); } catch(final NoSuchElementException ex) { noMoreEmpty = true; }
		TestContext.assertTrue(noMoreEmpty);
		final FastLongBooleanMap.Entry uninitEntry = (FastLongBooleanMap.Entry) emptyIt;
		TestContext.assertTrue(uninitEntry.equals(uninitEntry));
		TestContext.assertFalse(uninitEntry.equals(null));
		uninitEntry.hashCode();
		TestContext.assertNotNull(uninitEntry.toString());
		int badBeforeNext = 0;
		try { uninitEntry.getKey(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.getValue(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.setValue(v1); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { emptyIt.remove(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		TestContext.assertEquals(4, badBeforeNext);
		empty.put(k1, v1);
		TestContext.assertTrue(empty.removeKey(k1));
		final FastLongBooleanMap.EntryIterator tombIt = empty.entryIterator();
		TestContext.assertFalse(tombIt.hasNext());
		boolean noMoreTomb = false;
		try { tombIt.next(); } catch(final NoSuchElementException ex) { noMoreTomb = true; }
		TestContext.assertTrue(noMoreTomb);
		final FastLongBooleanMap sharedEmpty = (FastLongBooleanMap) empty.shared();
		TestContext.assertTrue(sharedEmpty.entrySet() == sharedEmpty.entrySet());
		TestContext.assertFalse(sharedEmpty.entrySet().iterator().hasNext());
		TestContext.assertFalse(sharedEmpty.entryIterator().hasNext());
		final FastLongBooleanMap map = new FastLongBooleanMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastLongBooleanMap.EntrySet es = map.entrySet();
		TestContext.assertTrue(es == map.entrySet());
		TestContext.assertEquals(3, es.size());
		TestContext.assertFalse(es.isEmpty());
		TestContext.assertTrue(map.containsEntry(k1, v1));
		TestContext.assertTrue(map.containsEntry(k2, v2));
		TestContext.assertTrue(map.containsEntry(k3, v3));
		TestContext.assertFalse(map.containsEntry(k1, wrongVal));
		TestContext.assertFalse(map.containsEntry(kAbsent, v1));
		TestContext.assertFalse(map.containsEntry(kAbsent, v2));
		TestContext.assertTrue(es.contains(k1, v1));
		TestContext.assertTrue(es.contains(k2, v2));
		TestContext.assertFalse(es.contains(k1, wrongVal));
		TestContext.assertFalse(es.contains(kAbsent, v1));
		final FastLongBooleanMap unmod = (FastLongBooleanMap) map.unmodifiable();
		final FastLongBooleanMap shared = (FastLongBooleanMap) map.shared();
		final FastLongBooleanMap sharedUnmod = (FastLongBooleanMap) shared.unmodifiable();
		TestContext.assertTrue(unmod == map.unmodifiable());
		TestContext.assertTrue(sharedUnmod == shared.unmodifiable());
		TestContext.assertTrue(unmod.entrySet() == unmod.entrySet());
		TestContext.assertTrue(shared.entrySet() == shared.entrySet());
		TestContext.assertTrue(sharedUnmod.entrySet() == sharedUnmod.entrySet());
		TestContext.assertTrue(es.equals(es));
		TestContext.assertFalse(es.equals(null));
		TestContext.assertTrue(es.equals(unmod.entrySet()));
		TestContext.assertTrue(unmod.entrySet().equals(es));
		TestContext.assertTrue(es.equals(shared.entrySet()));
		TestContext.assertTrue(shared.entrySet().equals(es));
		TestContext.assertTrue(sharedUnmod.entrySet().equals(es));
		TestContext.assertEquals(map.hashCode(), es.hashCode());
		TestContext.assertEquals(map.hashCode(), unmod.entrySet().hashCode());
		TestContext.assertEquals(map.hashCode(), shared.entrySet().hashCode());
		TestContext.assertEquals(map.toString(), es.toString());
		TestContext.assertEquals(map.toString(), unmod.entrySet().toString());
		TestContext.assertTrue(unmod.containsEntry(k1, v1));
		TestContext.assertFalse(unmod.containsEntry(k1, wrongVal));
		TestContext.assertTrue(shared.containsEntry(k2, v2));
		TestContext.assertFalse(shared.containsEntry(kAbsent, v2));
		TestContext.assertTrue(sharedUnmod.containsEntry(k3, v3));
		final FastLongBooleanMap.EntryIterator scan = es.iterator();
		FastLongBooleanMap.Entry firstFlyweight = null;
		int count = 0;
		while(scan.hasNext()) {
			final FastLongBooleanMap.Entry entry = scan.next();
			if(firstFlyweight == null) {
				firstFlyweight = entry;
			}
			else {
				TestContext.assertTrue(firstFlyweight == entry);
			}
			TestContext.assertTrue(entry.equals(entry));
			entry.hashCode();
			TestContext.assertEquals(entry.getKey() + "=" + entry.getValue(), entry.toString());
			TestContext.assertTrue(map.containsEntry(entry.getKey(), entry.getValue()));
			++count;
		}
		TestContext.assertEquals(3, count);
		final FastLongBooleanMap.EntryIterator it = map.entryIterator();
		TestContext.assertTrue(it.hasNext());
		final FastLongBooleanMap.Entry pair = it.next();
		final long curKey = pair.getKey();
		map.put(curKey, vUpd1);
		TestContext.assertTrue((pair.getValue()) == (vUpd1));
		map.ensureCapacity(128);
		final boolean prevVal = pair.setValue(vUpd2);
		TestContext.assertTrue((prevVal) == (vUpd1));
		TestContext.assertTrue((pair.getValue()) == (vUpd2));
		TestContext.assertTrue(map.containsEntry(curKey, vUpd2));
		it.next();
		final long remKey = pair.getKey();
		map.ensureCapacity(256);
		it.remove();
		TestContext.assertFalse(map.containsKey(remKey));
		TestContext.assertEquals(2, map.size());
		boolean doubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { doubleRem = true; }
		TestContext.assertTrue(doubleRem);
		TestContext.assertEquals(remKey, pair.getKey());
		final boolean detachedPrev = pair.setValue(v1);
		TestContext.assertFalse(map.containsKey(remKey));
		it.next();
		final long extKey = pair.getKey();
		final boolean extOrig = pair.getValue();
		TestContext.assertTrue(map.removeKey(extKey));
		TestContext.assertEquals(1, map.size());
		final boolean extCur = pair.getValue();
		TestContext.assertTrue((extCur) == (extOrig));
		final boolean extDetPrev = pair.setValue(vUpd1);
		TestContext.assertTrue((extDetPrev) == (extOrig));
		TestContext.assertFalse(map.containsKey(extKey));
		it.remove();
		TestContext.assertEquals(1, map.size());
		boolean extDoubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { extDoubleRem = true; }
		TestContext.assertTrue(extDoubleRem);
		TestContext.assertFalse(es.remove(curKey, wrongVal));
		TestContext.assertEquals(1, es.size());
		TestContext.assertTrue(es.remove(curKey, vUpd2));
		TestContext.assertTrue(es.isEmpty());
		TestContext.assertEquals(0, map.size());
		map.put(k1, v1);
		TestContext.assertEquals(1, map.size());
		es.clear();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(es.isEmpty());
		final FastLongBooleanMap backing = new FastLongBooleanMap();
		backing.put(k1, v1);
		backing.put(k2, v2);
		backing.put(k3, v3);
		final FastLongBooleanMap bUnmod = (FastLongBooleanMap) backing.unmodifiable();
		final FastLongBooleanMap bShared = (FastLongBooleanMap) backing.shared();
		final FastLongBooleanMap bSharedUnmod = (FastLongBooleanMap) bShared.unmodifiable();
		final FastLongBooleanMap.EntrySet uEs = bUnmod.entrySet();
		final FastLongBooleanMap.EntrySet sEs = bShared.entrySet();
		final FastLongBooleanMap.EntrySet suEs = bSharedUnmod.entrySet();
		TestContext.assertTrue(uEs == bUnmod.entrySet());
		TestContext.assertTrue(sEs == bShared.entrySet());
		TestContext.assertTrue(suEs == bSharedUnmod.entrySet());
		for(int pass = 0; pass < 2; ++pass) {
			StackContext.enter();
			try {
				int scCount = 0;
				final FastLongBooleanMap.EntryIterator pIt = backing.entrySet().iterator();
				while(pIt.hasNext()) { final FastLongBooleanMap.Entry pE = pIt.next(); TestContext.assertTrue(backing.containsEntry(pE.getKey(), pE.getValue())); ++scCount; }
				TestContext.assertEquals(3, scCount);
				int scShort = 0;
				final FastLongBooleanMap.EntryIterator pShort = backing.entryIterator();
				while(pShort.hasNext()) { pShort.next(); ++scShort; }
				TestContext.assertEquals(3, scShort);
				int uCount = 0;
				final FastLongBooleanMap.EntryIterator puIt = uEs.iterator();
				while(puIt.hasNext()) { puIt.next(); ++uCount; }
				TestContext.assertEquals(3, uCount);
				int sCount = 0;
				final FastLongBooleanMap.EntryIterator psIt = sEs.iterator();
				while(psIt.hasNext()) { psIt.next(); ++sCount; }
				TestContext.assertEquals(3, sCount);
				int suCount = 0;
				final FastLongBooleanMap.EntryIterator psuIt = bSharedUnmod.entryIterator();
				while(psuIt.hasNext()) { psuIt.next(); ++suCount; }
				TestContext.assertEquals(3, suCount);
			}
			finally {
				StackContext.exit();
			}
		}
		final FastLongBooleanMap.EntryIterator sit = sEs.iterator();
		final FastLongBooleanMap.Entry sPair = sit.next();
		final long sk1 = sPair.getKey();
		bShared.put(sk1, vUpd1);
		bShared.ensureCapacity(128);
		sPair.setValue(vUpd2);
		TestContext.assertTrue((sPair.getValue()) == (vUpd2));
		TestContext.assertTrue(bShared.containsEntry(sk1, vUpd2));
		sit.remove();
		TestContext.assertFalse(bShared.containsKey(sk1));
		bShared.put(sk1, v1);
		final FastLongBooleanMap.EntryIterator uit = uEs.iterator();
		int unmodReject = 0;
		try { uEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uEs.clear(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { ((FastLongBooleanMap.Entry) uit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		final FastLongBooleanMap.Entry uPair = uit.next();
		TestContext.assertTrue((uPair.getValue()) == (backing.get(uPair.getKey())));
		try { uPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		TestContext.assertEquals(6, unmodReject);
		final FastLongBooleanMap.EntryIterator suit = suEs.iterator();
		int sUnmodReject = 0;
		try { suEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suEs.clear(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { ((FastLongBooleanMap.Entry) suit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		final FastLongBooleanMap.Entry suPair = suit.next();
		TestContext.assertTrue((suPair.getValue()) == (bShared.get(suPair.getKey())));
		try { suPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		TestContext.assertEquals(6, sUnmodReject);
		final FastLongBooleanMap copiedFromUnmod = new FastLongBooleanMap();
		TestContext.assertTrue(copiedFromUnmod.putAll(bUnmod));
		TestContext.assertTrue(copiedFromUnmod.equals(backing));
		final FastLongBooleanMap copiedFromShared = new FastLongBooleanMap();
		TestContext.assertTrue(copiedFromShared.putAll(bShared));
		TestContext.assertTrue(copiedFromShared.equals(backing));
		TestContext.assertFalse(backing.putAll(bUnmod));
		TestContext.assertFalse(backing.putAll(bShared));
		TestContext.assertFalse(bShared.putAll(bSharedUnmod));
		try {
			final FastLongBooleanMap clonedMap = (FastLongBooleanMap) backing.clone();
			TestContext.assertTrue(clonedMap.unmodifiable() != bUnmod);
			TestContext.assertTrue(clonedMap.entrySet() != backing.entrySet());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkLongByteMapEntrySet() {
		final long k1 = Long.MIN_VALUE;
		final long k2 = 0x100000001L;
		final long k3 = 42L;
		final long kAbsent = 9999999999L;
		final byte v1 = (byte) -128;
		final byte v2 = (byte) 0;
		final byte v3 = (byte) 127;
		final byte vUpd1 = (byte) 42;
		final byte vUpd2 = (byte) -7;
		final byte wrongVal = (byte) 11;
		final FastLongByteMap empty = new FastLongByteMap();
		final FastLongByteMap.EntrySet emptyEs = empty.entrySet();
		TestContext.assertTrue(emptyEs == empty.entrySet());
		TestContext.assertTrue(emptyEs.isEmpty());
		TestContext.assertEquals(0, emptyEs.size());
		TestContext.assertFalse(emptyEs.contains(k1, v1));
		final FastLongByteMap.EntryIterator emptyIt = emptyEs.iterator();
		TestContext.assertFalse(emptyIt.hasNext());
		TestContext.assertFalse(empty.entryIterator().hasNext());
		boolean noMoreEmpty = false;
		try { emptyIt.next(); } catch(final NoSuchElementException ex) { noMoreEmpty = true; }
		TestContext.assertTrue(noMoreEmpty);
		final FastLongByteMap.Entry uninitEntry = (FastLongByteMap.Entry) emptyIt;
		TestContext.assertTrue(uninitEntry.equals(uninitEntry));
		TestContext.assertFalse(uninitEntry.equals(null));
		uninitEntry.hashCode();
		TestContext.assertNotNull(uninitEntry.toString());
		int badBeforeNext = 0;
		try { uninitEntry.getKey(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.getValue(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.setValue(v1); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { emptyIt.remove(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		TestContext.assertEquals(4, badBeforeNext);
		empty.put(k1, v1);
		TestContext.assertTrue(empty.removeKey(k1));
		final FastLongByteMap.EntryIterator tombIt = empty.entryIterator();
		TestContext.assertFalse(tombIt.hasNext());
		boolean noMoreTomb = false;
		try { tombIt.next(); } catch(final NoSuchElementException ex) { noMoreTomb = true; }
		TestContext.assertTrue(noMoreTomb);
		final FastLongByteMap sharedEmpty = (FastLongByteMap) empty.shared();
		TestContext.assertTrue(sharedEmpty.entrySet() == sharedEmpty.entrySet());
		TestContext.assertFalse(sharedEmpty.entrySet().iterator().hasNext());
		TestContext.assertFalse(sharedEmpty.entryIterator().hasNext());
		final FastLongByteMap map = new FastLongByteMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastLongByteMap.EntrySet es = map.entrySet();
		TestContext.assertTrue(es == map.entrySet());
		TestContext.assertEquals(3, es.size());
		TestContext.assertFalse(es.isEmpty());
		TestContext.assertTrue(map.containsEntry(k1, v1));
		TestContext.assertTrue(map.containsEntry(k2, v2));
		TestContext.assertTrue(map.containsEntry(k3, v3));
		TestContext.assertFalse(map.containsEntry(k1, wrongVal));
		TestContext.assertFalse(map.containsEntry(kAbsent, v1));
		TestContext.assertFalse(map.containsEntry(kAbsent, v2));
		TestContext.assertTrue(es.contains(k1, v1));
		TestContext.assertTrue(es.contains(k2, v2));
		TestContext.assertFalse(es.contains(k1, wrongVal));
		TestContext.assertFalse(es.contains(kAbsent, v1));
		final FastLongByteMap unmod = (FastLongByteMap) map.unmodifiable();
		final FastLongByteMap shared = (FastLongByteMap) map.shared();
		final FastLongByteMap sharedUnmod = (FastLongByteMap) shared.unmodifiable();
		TestContext.assertTrue(unmod == map.unmodifiable());
		TestContext.assertTrue(sharedUnmod == shared.unmodifiable());
		TestContext.assertTrue(unmod.entrySet() == unmod.entrySet());
		TestContext.assertTrue(shared.entrySet() == shared.entrySet());
		TestContext.assertTrue(sharedUnmod.entrySet() == sharedUnmod.entrySet());
		TestContext.assertTrue(es.equals(es));
		TestContext.assertFalse(es.equals(null));
		TestContext.assertTrue(es.equals(unmod.entrySet()));
		TestContext.assertTrue(unmod.entrySet().equals(es));
		TestContext.assertTrue(es.equals(shared.entrySet()));
		TestContext.assertTrue(shared.entrySet().equals(es));
		TestContext.assertTrue(sharedUnmod.entrySet().equals(es));
		TestContext.assertEquals(map.hashCode(), es.hashCode());
		TestContext.assertEquals(map.hashCode(), unmod.entrySet().hashCode());
		TestContext.assertEquals(map.hashCode(), shared.entrySet().hashCode());
		TestContext.assertEquals(map.toString(), es.toString());
		TestContext.assertEquals(map.toString(), unmod.entrySet().toString());
		TestContext.assertTrue(unmod.containsEntry(k1, v1));
		TestContext.assertFalse(unmod.containsEntry(k1, wrongVal));
		TestContext.assertTrue(shared.containsEntry(k2, v2));
		TestContext.assertFalse(shared.containsEntry(kAbsent, v2));
		TestContext.assertTrue(sharedUnmod.containsEntry(k3, v3));
		final FastLongByteMap.EntryIterator scan = es.iterator();
		FastLongByteMap.Entry firstFlyweight = null;
		int count = 0;
		while(scan.hasNext()) {
			final FastLongByteMap.Entry entry = scan.next();
			if(firstFlyweight == null) {
				firstFlyweight = entry;
			}
			else {
				TestContext.assertTrue(firstFlyweight == entry);
			}
			TestContext.assertTrue(entry.equals(entry));
			entry.hashCode();
			TestContext.assertEquals(entry.getKey() + "=" + entry.getValue(), entry.toString());
			TestContext.assertTrue(map.containsEntry(entry.getKey(), entry.getValue()));
			++count;
		}
		TestContext.assertEquals(3, count);
		final FastLongByteMap.EntryIterator it = map.entryIterator();
		TestContext.assertTrue(it.hasNext());
		final FastLongByteMap.Entry pair = it.next();
		final long curKey = pair.getKey();
		map.put(curKey, vUpd1);
		TestContext.assertTrue((pair.getValue()) == (vUpd1));
		map.ensureCapacity(128);
		final byte prevVal = pair.setValue(vUpd2);
		TestContext.assertTrue((prevVal) == (vUpd1));
		TestContext.assertTrue((pair.getValue()) == (vUpd2));
		TestContext.assertTrue(map.containsEntry(curKey, vUpd2));
		it.next();
		final long remKey = pair.getKey();
		map.ensureCapacity(256);
		it.remove();
		TestContext.assertFalse(map.containsKey(remKey));
		TestContext.assertEquals(2, map.size());
		boolean doubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { doubleRem = true; }
		TestContext.assertTrue(doubleRem);
		TestContext.assertEquals(remKey, pair.getKey());
		final byte detachedPrev = pair.setValue(v1);
		TestContext.assertFalse(map.containsKey(remKey));
		it.next();
		final long extKey = pair.getKey();
		final byte extOrig = pair.getValue();
		TestContext.assertTrue(map.removeKey(extKey));
		TestContext.assertEquals(1, map.size());
		final byte extCur = pair.getValue();
		TestContext.assertTrue((extCur) == (extOrig));
		final byte extDetPrev = pair.setValue(vUpd1);
		TestContext.assertTrue((extDetPrev) == (extOrig));
		TestContext.assertFalse(map.containsKey(extKey));
		it.remove();
		TestContext.assertEquals(1, map.size());
		boolean extDoubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { extDoubleRem = true; }
		TestContext.assertTrue(extDoubleRem);
		TestContext.assertFalse(es.remove(curKey, wrongVal));
		TestContext.assertEquals(1, es.size());
		TestContext.assertTrue(es.remove(curKey, vUpd2));
		TestContext.assertTrue(es.isEmpty());
		TestContext.assertEquals(0, map.size());
		map.put(k1, v1);
		TestContext.assertEquals(1, map.size());
		es.clear();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(es.isEmpty());
		final FastLongByteMap backing = new FastLongByteMap();
		backing.put(k1, v1);
		backing.put(k2, v2);
		backing.put(k3, v3);
		final FastLongByteMap bUnmod = (FastLongByteMap) backing.unmodifiable();
		final FastLongByteMap bShared = (FastLongByteMap) backing.shared();
		final FastLongByteMap bSharedUnmod = (FastLongByteMap) bShared.unmodifiable();
		final FastLongByteMap.EntrySet uEs = bUnmod.entrySet();
		final FastLongByteMap.EntrySet sEs = bShared.entrySet();
		final FastLongByteMap.EntrySet suEs = bSharedUnmod.entrySet();
		TestContext.assertTrue(uEs == bUnmod.entrySet());
		TestContext.assertTrue(sEs == bShared.entrySet());
		TestContext.assertTrue(suEs == bSharedUnmod.entrySet());
		for(int pass = 0; pass < 2; ++pass) {
			StackContext.enter();
			try {
				int scCount = 0;
				final FastLongByteMap.EntryIterator pIt = backing.entrySet().iterator();
				while(pIt.hasNext()) { final FastLongByteMap.Entry pE = pIt.next(); TestContext.assertTrue(backing.containsEntry(pE.getKey(), pE.getValue())); ++scCount; }
				TestContext.assertEquals(3, scCount);
				int scShort = 0;
				final FastLongByteMap.EntryIterator pShort = backing.entryIterator();
				while(pShort.hasNext()) { pShort.next(); ++scShort; }
				TestContext.assertEquals(3, scShort);
				int uCount = 0;
				final FastLongByteMap.EntryIterator puIt = uEs.iterator();
				while(puIt.hasNext()) { puIt.next(); ++uCount; }
				TestContext.assertEquals(3, uCount);
				int sCount = 0;
				final FastLongByteMap.EntryIterator psIt = sEs.iterator();
				while(psIt.hasNext()) { psIt.next(); ++sCount; }
				TestContext.assertEquals(3, sCount);
				int suCount = 0;
				final FastLongByteMap.EntryIterator psuIt = bSharedUnmod.entryIterator();
				while(psuIt.hasNext()) { psuIt.next(); ++suCount; }
				TestContext.assertEquals(3, suCount);
			}
			finally {
				StackContext.exit();
			}
		}
		final FastLongByteMap.EntryIterator sit = sEs.iterator();
		final FastLongByteMap.Entry sPair = sit.next();
		final long sk1 = sPair.getKey();
		bShared.put(sk1, vUpd1);
		bShared.ensureCapacity(128);
		sPair.setValue(vUpd2);
		TestContext.assertTrue((sPair.getValue()) == (vUpd2));
		TestContext.assertTrue(bShared.containsEntry(sk1, vUpd2));
		sit.remove();
		TestContext.assertFalse(bShared.containsKey(sk1));
		bShared.put(sk1, v1);
		final FastLongByteMap.EntryIterator uit = uEs.iterator();
		int unmodReject = 0;
		try { uEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uEs.clear(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { ((FastLongByteMap.Entry) uit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		final FastLongByteMap.Entry uPair = uit.next();
		TestContext.assertTrue((uPair.getValue()) == (backing.get(uPair.getKey())));
		try { uPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		TestContext.assertEquals(6, unmodReject);
		final FastLongByteMap.EntryIterator suit = suEs.iterator();
		int sUnmodReject = 0;
		try { suEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suEs.clear(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { ((FastLongByteMap.Entry) suit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		final FastLongByteMap.Entry suPair = suit.next();
		TestContext.assertTrue((suPair.getValue()) == (bShared.get(suPair.getKey())));
		try { suPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		TestContext.assertEquals(6, sUnmodReject);
		final FastLongByteMap copiedFromUnmod = new FastLongByteMap();
		TestContext.assertTrue(copiedFromUnmod.putAll(bUnmod));
		TestContext.assertTrue(copiedFromUnmod.equals(backing));
		final FastLongByteMap copiedFromShared = new FastLongByteMap();
		TestContext.assertTrue(copiedFromShared.putAll(bShared));
		TestContext.assertTrue(copiedFromShared.equals(backing));
		TestContext.assertFalse(backing.putAll(bUnmod));
		TestContext.assertFalse(backing.putAll(bShared));
		TestContext.assertFalse(bShared.putAll(bSharedUnmod));
		try {
			final FastLongByteMap clonedMap = (FastLongByteMap) backing.clone();
			TestContext.assertTrue(clonedMap.unmodifiable() != bUnmod);
			TestContext.assertTrue(clonedMap.entrySet() != backing.entrySet());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkLongCharMapEntrySet() {
		final long k1 = Long.MIN_VALUE;
		final long k2 = 0x100000001L;
		final long k3 = 42L;
		final long kAbsent = 9999999999L;
		final char v1 = '\u0000';
		final char v2 = 'A';
		final char v3 = '\uffff';
		final char vUpd1 = 'Z';
		final char vUpd2 = 'q';
		final char wrongVal = '?';
		final FastLongCharMap empty = new FastLongCharMap();
		final FastLongCharMap.EntrySet emptyEs = empty.entrySet();
		TestContext.assertTrue(emptyEs == empty.entrySet());
		TestContext.assertTrue(emptyEs.isEmpty());
		TestContext.assertEquals(0, emptyEs.size());
		TestContext.assertFalse(emptyEs.contains(k1, v1));
		final FastLongCharMap.EntryIterator emptyIt = emptyEs.iterator();
		TestContext.assertFalse(emptyIt.hasNext());
		TestContext.assertFalse(empty.entryIterator().hasNext());
		boolean noMoreEmpty = false;
		try { emptyIt.next(); } catch(final NoSuchElementException ex) { noMoreEmpty = true; }
		TestContext.assertTrue(noMoreEmpty);
		final FastLongCharMap.Entry uninitEntry = (FastLongCharMap.Entry) emptyIt;
		TestContext.assertTrue(uninitEntry.equals(uninitEntry));
		TestContext.assertFalse(uninitEntry.equals(null));
		uninitEntry.hashCode();
		TestContext.assertNotNull(uninitEntry.toString());
		int badBeforeNext = 0;
		try { uninitEntry.getKey(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.getValue(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.setValue(v1); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { emptyIt.remove(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		TestContext.assertEquals(4, badBeforeNext);
		empty.put(k1, v1);
		TestContext.assertTrue(empty.removeKey(k1));
		final FastLongCharMap.EntryIterator tombIt = empty.entryIterator();
		TestContext.assertFalse(tombIt.hasNext());
		boolean noMoreTomb = false;
		try { tombIt.next(); } catch(final NoSuchElementException ex) { noMoreTomb = true; }
		TestContext.assertTrue(noMoreTomb);
		final FastLongCharMap sharedEmpty = (FastLongCharMap) empty.shared();
		TestContext.assertTrue(sharedEmpty.entrySet() == sharedEmpty.entrySet());
		TestContext.assertFalse(sharedEmpty.entrySet().iterator().hasNext());
		TestContext.assertFalse(sharedEmpty.entryIterator().hasNext());
		final FastLongCharMap map = new FastLongCharMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastLongCharMap.EntrySet es = map.entrySet();
		TestContext.assertTrue(es == map.entrySet());
		TestContext.assertEquals(3, es.size());
		TestContext.assertFalse(es.isEmpty());
		TestContext.assertTrue(map.containsEntry(k1, v1));
		TestContext.assertTrue(map.containsEntry(k2, v2));
		TestContext.assertTrue(map.containsEntry(k3, v3));
		TestContext.assertFalse(map.containsEntry(k1, wrongVal));
		TestContext.assertFalse(map.containsEntry(kAbsent, v1));
		TestContext.assertFalse(map.containsEntry(kAbsent, v2));
		TestContext.assertTrue(es.contains(k1, v1));
		TestContext.assertTrue(es.contains(k2, v2));
		TestContext.assertFalse(es.contains(k1, wrongVal));
		TestContext.assertFalse(es.contains(kAbsent, v1));
		final FastLongCharMap unmod = (FastLongCharMap) map.unmodifiable();
		final FastLongCharMap shared = (FastLongCharMap) map.shared();
		final FastLongCharMap sharedUnmod = (FastLongCharMap) shared.unmodifiable();
		TestContext.assertTrue(unmod == map.unmodifiable());
		TestContext.assertTrue(sharedUnmod == shared.unmodifiable());
		TestContext.assertTrue(unmod.entrySet() == unmod.entrySet());
		TestContext.assertTrue(shared.entrySet() == shared.entrySet());
		TestContext.assertTrue(sharedUnmod.entrySet() == sharedUnmod.entrySet());
		TestContext.assertTrue(es.equals(es));
		TestContext.assertFalse(es.equals(null));
		TestContext.assertTrue(es.equals(unmod.entrySet()));
		TestContext.assertTrue(unmod.entrySet().equals(es));
		TestContext.assertTrue(es.equals(shared.entrySet()));
		TestContext.assertTrue(shared.entrySet().equals(es));
		TestContext.assertTrue(sharedUnmod.entrySet().equals(es));
		TestContext.assertEquals(map.hashCode(), es.hashCode());
		TestContext.assertEquals(map.hashCode(), unmod.entrySet().hashCode());
		TestContext.assertEquals(map.hashCode(), shared.entrySet().hashCode());
		TestContext.assertEquals(map.toString(), es.toString());
		TestContext.assertEquals(map.toString(), unmod.entrySet().toString());
		TestContext.assertTrue(unmod.containsEntry(k1, v1));
		TestContext.assertFalse(unmod.containsEntry(k1, wrongVal));
		TestContext.assertTrue(shared.containsEntry(k2, v2));
		TestContext.assertFalse(shared.containsEntry(kAbsent, v2));
		TestContext.assertTrue(sharedUnmod.containsEntry(k3, v3));
		final FastLongCharMap.EntryIterator scan = es.iterator();
		FastLongCharMap.Entry firstFlyweight = null;
		int count = 0;
		while(scan.hasNext()) {
			final FastLongCharMap.Entry entry = scan.next();
			if(firstFlyweight == null) {
				firstFlyweight = entry;
			}
			else {
				TestContext.assertTrue(firstFlyweight == entry);
			}
			TestContext.assertTrue(entry.equals(entry));
			entry.hashCode();
			TestContext.assertEquals(entry.getKey() + "=" + entry.getValue(), entry.toString());
			TestContext.assertTrue(map.containsEntry(entry.getKey(), entry.getValue()));
			++count;
		}
		TestContext.assertEquals(3, count);
		final FastLongCharMap.EntryIterator it = map.entryIterator();
		TestContext.assertTrue(it.hasNext());
		final FastLongCharMap.Entry pair = it.next();
		final long curKey = pair.getKey();
		map.put(curKey, vUpd1);
		TestContext.assertTrue((pair.getValue()) == (vUpd1));
		map.ensureCapacity(128);
		final char prevVal = pair.setValue(vUpd2);
		TestContext.assertTrue((prevVal) == (vUpd1));
		TestContext.assertTrue((pair.getValue()) == (vUpd2));
		TestContext.assertTrue(map.containsEntry(curKey, vUpd2));
		it.next();
		final long remKey = pair.getKey();
		map.ensureCapacity(256);
		it.remove();
		TestContext.assertFalse(map.containsKey(remKey));
		TestContext.assertEquals(2, map.size());
		boolean doubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { doubleRem = true; }
		TestContext.assertTrue(doubleRem);
		TestContext.assertEquals(remKey, pair.getKey());
		final char detachedPrev = pair.setValue(v1);
		TestContext.assertFalse(map.containsKey(remKey));
		it.next();
		final long extKey = pair.getKey();
		final char extOrig = pair.getValue();
		TestContext.assertTrue(map.removeKey(extKey));
		TestContext.assertEquals(1, map.size());
		final char extCur = pair.getValue();
		TestContext.assertTrue((extCur) == (extOrig));
		final char extDetPrev = pair.setValue(vUpd1);
		TestContext.assertTrue((extDetPrev) == (extOrig));
		TestContext.assertFalse(map.containsKey(extKey));
		it.remove();
		TestContext.assertEquals(1, map.size());
		boolean extDoubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { extDoubleRem = true; }
		TestContext.assertTrue(extDoubleRem);
		TestContext.assertFalse(es.remove(curKey, wrongVal));
		TestContext.assertEquals(1, es.size());
		TestContext.assertTrue(es.remove(curKey, vUpd2));
		TestContext.assertTrue(es.isEmpty());
		TestContext.assertEquals(0, map.size());
		map.put(k1, v1);
		TestContext.assertEquals(1, map.size());
		es.clear();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(es.isEmpty());
		final FastLongCharMap backing = new FastLongCharMap();
		backing.put(k1, v1);
		backing.put(k2, v2);
		backing.put(k3, v3);
		final FastLongCharMap bUnmod = (FastLongCharMap) backing.unmodifiable();
		final FastLongCharMap bShared = (FastLongCharMap) backing.shared();
		final FastLongCharMap bSharedUnmod = (FastLongCharMap) bShared.unmodifiable();
		final FastLongCharMap.EntrySet uEs = bUnmod.entrySet();
		final FastLongCharMap.EntrySet sEs = bShared.entrySet();
		final FastLongCharMap.EntrySet suEs = bSharedUnmod.entrySet();
		TestContext.assertTrue(uEs == bUnmod.entrySet());
		TestContext.assertTrue(sEs == bShared.entrySet());
		TestContext.assertTrue(suEs == bSharedUnmod.entrySet());
		for(int pass = 0; pass < 2; ++pass) {
			StackContext.enter();
			try {
				int scCount = 0;
				final FastLongCharMap.EntryIterator pIt = backing.entrySet().iterator();
				while(pIt.hasNext()) { final FastLongCharMap.Entry pE = pIt.next(); TestContext.assertTrue(backing.containsEntry(pE.getKey(), pE.getValue())); ++scCount; }
				TestContext.assertEquals(3, scCount);
				int scShort = 0;
				final FastLongCharMap.EntryIterator pShort = backing.entryIterator();
				while(pShort.hasNext()) { pShort.next(); ++scShort; }
				TestContext.assertEquals(3, scShort);
				int uCount = 0;
				final FastLongCharMap.EntryIterator puIt = uEs.iterator();
				while(puIt.hasNext()) { puIt.next(); ++uCount; }
				TestContext.assertEquals(3, uCount);
				int sCount = 0;
				final FastLongCharMap.EntryIterator psIt = sEs.iterator();
				while(psIt.hasNext()) { psIt.next(); ++sCount; }
				TestContext.assertEquals(3, sCount);
				int suCount = 0;
				final FastLongCharMap.EntryIterator psuIt = bSharedUnmod.entryIterator();
				while(psuIt.hasNext()) { psuIt.next(); ++suCount; }
				TestContext.assertEquals(3, suCount);
			}
			finally {
				StackContext.exit();
			}
		}
		final FastLongCharMap.EntryIterator sit = sEs.iterator();
		final FastLongCharMap.Entry sPair = sit.next();
		final long sk1 = sPair.getKey();
		bShared.put(sk1, vUpd1);
		bShared.ensureCapacity(128);
		sPair.setValue(vUpd2);
		TestContext.assertTrue((sPair.getValue()) == (vUpd2));
		TestContext.assertTrue(bShared.containsEntry(sk1, vUpd2));
		sit.remove();
		TestContext.assertFalse(bShared.containsKey(sk1));
		bShared.put(sk1, v1);
		final FastLongCharMap.EntryIterator uit = uEs.iterator();
		int unmodReject = 0;
		try { uEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uEs.clear(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { ((FastLongCharMap.Entry) uit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		final FastLongCharMap.Entry uPair = uit.next();
		TestContext.assertTrue((uPair.getValue()) == (backing.get(uPair.getKey())));
		try { uPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		TestContext.assertEquals(6, unmodReject);
		final FastLongCharMap.EntryIterator suit = suEs.iterator();
		int sUnmodReject = 0;
		try { suEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suEs.clear(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { ((FastLongCharMap.Entry) suit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		final FastLongCharMap.Entry suPair = suit.next();
		TestContext.assertTrue((suPair.getValue()) == (bShared.get(suPair.getKey())));
		try { suPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		TestContext.assertEquals(6, sUnmodReject);
		final FastLongCharMap copiedFromUnmod = new FastLongCharMap();
		TestContext.assertTrue(copiedFromUnmod.putAll(bUnmod));
		TestContext.assertTrue(copiedFromUnmod.equals(backing));
		final FastLongCharMap copiedFromShared = new FastLongCharMap();
		TestContext.assertTrue(copiedFromShared.putAll(bShared));
		TestContext.assertTrue(copiedFromShared.equals(backing));
		TestContext.assertFalse(backing.putAll(bUnmod));
		TestContext.assertFalse(backing.putAll(bShared));
		TestContext.assertFalse(bShared.putAll(bSharedUnmod));
		try {
			final FastLongCharMap clonedMap = (FastLongCharMap) backing.clone();
			TestContext.assertTrue(clonedMap.unmodifiable() != bUnmod);
			TestContext.assertTrue(clonedMap.entrySet() != backing.entrySet());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkLongDoubleMapEntrySet() {
		final long k1 = Long.MIN_VALUE;
		final long k2 = 0x100000001L;
		final long k3 = 42L;
		final long kAbsent = 9999999999L;
		final double v1 = -0.0;
		final double v2 = Double.NaN;
		final double v3 = Double.MAX_VALUE;
		final double vUpd1 = 1.5;
		final double vUpd2 = 2.5;
		final double wrongVal = 0.0;
		final FastLongDoubleMap empty = new FastLongDoubleMap();
		final FastLongDoubleMap.EntrySet emptyEs = empty.entrySet();
		TestContext.assertTrue(emptyEs == empty.entrySet());
		TestContext.assertTrue(emptyEs.isEmpty());
		TestContext.assertEquals(0, emptyEs.size());
		TestContext.assertFalse(emptyEs.contains(k1, v1));
		final FastLongDoubleMap.EntryIterator emptyIt = emptyEs.iterator();
		TestContext.assertFalse(emptyIt.hasNext());
		TestContext.assertFalse(empty.entryIterator().hasNext());
		boolean noMoreEmpty = false;
		try { emptyIt.next(); } catch(final NoSuchElementException ex) { noMoreEmpty = true; }
		TestContext.assertTrue(noMoreEmpty);
		final FastLongDoubleMap.Entry uninitEntry = (FastLongDoubleMap.Entry) emptyIt;
		TestContext.assertTrue(uninitEntry.equals(uninitEntry));
		TestContext.assertFalse(uninitEntry.equals(null));
		uninitEntry.hashCode();
		TestContext.assertNotNull(uninitEntry.toString());
		int badBeforeNext = 0;
		try { uninitEntry.getKey(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.getValue(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.setValue(v1); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { emptyIt.remove(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		TestContext.assertEquals(4, badBeforeNext);
		empty.put(k1, v1);
		TestContext.assertTrue(empty.removeKey(k1));
		final FastLongDoubleMap.EntryIterator tombIt = empty.entryIterator();
		TestContext.assertFalse(tombIt.hasNext());
		boolean noMoreTomb = false;
		try { tombIt.next(); } catch(final NoSuchElementException ex) { noMoreTomb = true; }
		TestContext.assertTrue(noMoreTomb);
		final FastLongDoubleMap sharedEmpty = (FastLongDoubleMap) empty.shared();
		TestContext.assertTrue(sharedEmpty.entrySet() == sharedEmpty.entrySet());
		TestContext.assertFalse(sharedEmpty.entrySet().iterator().hasNext());
		TestContext.assertFalse(sharedEmpty.entryIterator().hasNext());
		final FastLongDoubleMap map = new FastLongDoubleMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastLongDoubleMap.EntrySet es = map.entrySet();
		TestContext.assertTrue(es == map.entrySet());
		TestContext.assertEquals(3, es.size());
		TestContext.assertFalse(es.isEmpty());
		TestContext.assertTrue(map.containsEntry(k1, v1));
		TestContext.assertTrue(map.containsEntry(k2, v2));
		TestContext.assertTrue(map.containsEntry(k3, v3));
		TestContext.assertFalse(map.containsEntry(k1, wrongVal));
		TestContext.assertFalse(map.containsEntry(kAbsent, v1));
		TestContext.assertFalse(map.containsEntry(kAbsent, v2));
		TestContext.assertTrue(es.contains(k1, v1));
		TestContext.assertTrue(es.contains(k2, v2));
		TestContext.assertFalse(es.contains(k1, wrongVal));
		TestContext.assertFalse(es.contains(kAbsent, v1));
		final FastLongDoubleMap unmod = (FastLongDoubleMap) map.unmodifiable();
		final FastLongDoubleMap shared = (FastLongDoubleMap) map.shared();
		final FastLongDoubleMap sharedUnmod = (FastLongDoubleMap) shared.unmodifiable();
		TestContext.assertTrue(unmod == map.unmodifiable());
		TestContext.assertTrue(sharedUnmod == shared.unmodifiable());
		TestContext.assertTrue(unmod.entrySet() == unmod.entrySet());
		TestContext.assertTrue(shared.entrySet() == shared.entrySet());
		TestContext.assertTrue(sharedUnmod.entrySet() == sharedUnmod.entrySet());
		TestContext.assertTrue(es.equals(es));
		TestContext.assertFalse(es.equals(null));
		TestContext.assertTrue(es.equals(unmod.entrySet()));
		TestContext.assertTrue(unmod.entrySet().equals(es));
		TestContext.assertTrue(es.equals(shared.entrySet()));
		TestContext.assertTrue(shared.entrySet().equals(es));
		TestContext.assertTrue(sharedUnmod.entrySet().equals(es));
		TestContext.assertEquals(map.hashCode(), es.hashCode());
		TestContext.assertEquals(map.hashCode(), unmod.entrySet().hashCode());
		TestContext.assertEquals(map.hashCode(), shared.entrySet().hashCode());
		TestContext.assertEquals(map.toString(), es.toString());
		TestContext.assertEquals(map.toString(), unmod.entrySet().toString());
		TestContext.assertTrue(unmod.containsEntry(k1, v1));
		TestContext.assertFalse(unmod.containsEntry(k1, wrongVal));
		TestContext.assertTrue(shared.containsEntry(k2, v2));
		TestContext.assertFalse(shared.containsEntry(kAbsent, v2));
		TestContext.assertTrue(sharedUnmod.containsEntry(k3, v3));
		final FastLongDoubleMap.EntryIterator scan = es.iterator();
		FastLongDoubleMap.Entry firstFlyweight = null;
		int count = 0;
		while(scan.hasNext()) {
			final FastLongDoubleMap.Entry entry = scan.next();
			if(firstFlyweight == null) {
				firstFlyweight = entry;
			}
			else {
				TestContext.assertTrue(firstFlyweight == entry);
			}
			TestContext.assertTrue(entry.equals(entry));
			entry.hashCode();
			TestContext.assertEquals(entry.getKey() + "=" + entry.getValue(), entry.toString());
			TestContext.assertTrue(map.containsEntry(entry.getKey(), entry.getValue()));
			++count;
		}
		TestContext.assertEquals(3, count);
		final FastLongDoubleMap.EntryIterator it = map.entryIterator();
		TestContext.assertTrue(it.hasNext());
		final FastLongDoubleMap.Entry pair = it.next();
		final long curKey = pair.getKey();
		map.put(curKey, vUpd1);
		TestContext.assertTrue(Double.doubleToLongBits(pair.getValue()) == Double.doubleToLongBits(vUpd1));
		map.ensureCapacity(128);
		final double prevVal = pair.setValue(vUpd2);
		TestContext.assertTrue(Double.doubleToLongBits(prevVal) == Double.doubleToLongBits(vUpd1));
		TestContext.assertTrue(Double.doubleToLongBits(pair.getValue()) == Double.doubleToLongBits(vUpd2));
		TestContext.assertTrue(map.containsEntry(curKey, vUpd2));
		it.next();
		final long remKey = pair.getKey();
		map.ensureCapacity(256);
		it.remove();
		TestContext.assertFalse(map.containsKey(remKey));
		TestContext.assertEquals(2, map.size());
		boolean doubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { doubleRem = true; }
		TestContext.assertTrue(doubleRem);
		TestContext.assertEquals(remKey, pair.getKey());
		final double detachedPrev = pair.setValue(v1);
		TestContext.assertFalse(map.containsKey(remKey));
		it.next();
		final long extKey = pair.getKey();
		final double extOrig = pair.getValue();
		TestContext.assertTrue(map.removeKey(extKey));
		TestContext.assertEquals(1, map.size());
		final double extCur = pair.getValue();
		TestContext.assertTrue(Double.doubleToLongBits(extCur) == Double.doubleToLongBits(extOrig));
		final double extDetPrev = pair.setValue(vUpd1);
		TestContext.assertTrue(Double.doubleToLongBits(extDetPrev) == Double.doubleToLongBits(extOrig));
		TestContext.assertFalse(map.containsKey(extKey));
		it.remove();
		TestContext.assertEquals(1, map.size());
		boolean extDoubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { extDoubleRem = true; }
		TestContext.assertTrue(extDoubleRem);
		TestContext.assertFalse(es.remove(curKey, wrongVal));
		TestContext.assertEquals(1, es.size());
		TestContext.assertTrue(es.remove(curKey, vUpd2));
		TestContext.assertTrue(es.isEmpty());
		TestContext.assertEquals(0, map.size());
		map.put(k1, v1);
		TestContext.assertEquals(1, map.size());
		es.clear();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(es.isEmpty());
		final FastLongDoubleMap backing = new FastLongDoubleMap();
		backing.put(k1, v1);
		backing.put(k2, v2);
		backing.put(k3, v3);
		final FastLongDoubleMap bUnmod = (FastLongDoubleMap) backing.unmodifiable();
		final FastLongDoubleMap bShared = (FastLongDoubleMap) backing.shared();
		final FastLongDoubleMap bSharedUnmod = (FastLongDoubleMap) bShared.unmodifiable();
		final FastLongDoubleMap.EntrySet uEs = bUnmod.entrySet();
		final FastLongDoubleMap.EntrySet sEs = bShared.entrySet();
		final FastLongDoubleMap.EntrySet suEs = bSharedUnmod.entrySet();
		TestContext.assertTrue(uEs == bUnmod.entrySet());
		TestContext.assertTrue(sEs == bShared.entrySet());
		TestContext.assertTrue(suEs == bSharedUnmod.entrySet());
		for(int pass = 0; pass < 2; ++pass) {
			StackContext.enter();
			try {
				int scCount = 0;
				final FastLongDoubleMap.EntryIterator pIt = backing.entrySet().iterator();
				while(pIt.hasNext()) { final FastLongDoubleMap.Entry pE = pIt.next(); TestContext.assertTrue(backing.containsEntry(pE.getKey(), pE.getValue())); ++scCount; }
				TestContext.assertEquals(3, scCount);
				int scShort = 0;
				final FastLongDoubleMap.EntryIterator pShort = backing.entryIterator();
				while(pShort.hasNext()) { pShort.next(); ++scShort; }
				TestContext.assertEquals(3, scShort);
				int uCount = 0;
				final FastLongDoubleMap.EntryIterator puIt = uEs.iterator();
				while(puIt.hasNext()) { puIt.next(); ++uCount; }
				TestContext.assertEquals(3, uCount);
				int sCount = 0;
				final FastLongDoubleMap.EntryIterator psIt = sEs.iterator();
				while(psIt.hasNext()) { psIt.next(); ++sCount; }
				TestContext.assertEquals(3, sCount);
				int suCount = 0;
				final FastLongDoubleMap.EntryIterator psuIt = bSharedUnmod.entryIterator();
				while(psuIt.hasNext()) { psuIt.next(); ++suCount; }
				TestContext.assertEquals(3, suCount);
			}
			finally {
				StackContext.exit();
			}
		}
		final FastLongDoubleMap.EntryIterator sit = sEs.iterator();
		final FastLongDoubleMap.Entry sPair = sit.next();
		final long sk1 = sPair.getKey();
		bShared.put(sk1, vUpd1);
		bShared.ensureCapacity(128);
		sPair.setValue(vUpd2);
		TestContext.assertTrue(Double.doubleToLongBits(sPair.getValue()) == Double.doubleToLongBits(vUpd2));
		TestContext.assertTrue(bShared.containsEntry(sk1, vUpd2));
		sit.remove();
		TestContext.assertFalse(bShared.containsKey(sk1));
		bShared.put(sk1, v1);
		final FastLongDoubleMap.EntryIterator uit = uEs.iterator();
		int unmodReject = 0;
		try { uEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uEs.clear(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { ((FastLongDoubleMap.Entry) uit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		final FastLongDoubleMap.Entry uPair = uit.next();
		TestContext.assertTrue(Double.doubleToLongBits(uPair.getValue()) == Double.doubleToLongBits(backing.get(uPair.getKey())));
		try { uPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		TestContext.assertEquals(6, unmodReject);
		final FastLongDoubleMap.EntryIterator suit = suEs.iterator();
		int sUnmodReject = 0;
		try { suEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suEs.clear(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { ((FastLongDoubleMap.Entry) suit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		final FastLongDoubleMap.Entry suPair = suit.next();
		TestContext.assertTrue(Double.doubleToLongBits(suPair.getValue()) == Double.doubleToLongBits(bShared.get(suPair.getKey())));
		try { suPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		TestContext.assertEquals(6, sUnmodReject);
		final FastLongDoubleMap copiedFromUnmod = new FastLongDoubleMap();
		TestContext.assertTrue(copiedFromUnmod.putAll(bUnmod));
		TestContext.assertTrue(copiedFromUnmod.equals(backing));
		final FastLongDoubleMap copiedFromShared = new FastLongDoubleMap();
		TestContext.assertTrue(copiedFromShared.putAll(bShared));
		TestContext.assertTrue(copiedFromShared.equals(backing));
		TestContext.assertFalse(backing.putAll(bUnmod));
		TestContext.assertFalse(backing.putAll(bShared));
		TestContext.assertFalse(bShared.putAll(bSharedUnmod));
		try {
			final FastLongDoubleMap clonedMap = (FastLongDoubleMap) backing.clone();
			TestContext.assertTrue(clonedMap.unmodifiable() != bUnmod);
			TestContext.assertTrue(clonedMap.entrySet() != backing.entrySet());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkLongFloatMapEntrySet() {
		final long k1 = Long.MIN_VALUE;
		final long k2 = 0x100000001L;
		final long k3 = 42L;
		final long kAbsent = 9999999999L;
		final float v1 = -0.0f;
		final float v2 = Float.NaN;
		final float v3 = Float.MAX_VALUE;
		final float vUpd1 = 1.5f;
		final float vUpd2 = 2.5f;
		final float wrongVal = 0.0f;
		final FastLongFloatMap empty = new FastLongFloatMap();
		final FastLongFloatMap.EntrySet emptyEs = empty.entrySet();
		TestContext.assertTrue(emptyEs == empty.entrySet());
		TestContext.assertTrue(emptyEs.isEmpty());
		TestContext.assertEquals(0, emptyEs.size());
		TestContext.assertFalse(emptyEs.contains(k1, v1));
		final FastLongFloatMap.EntryIterator emptyIt = emptyEs.iterator();
		TestContext.assertFalse(emptyIt.hasNext());
		TestContext.assertFalse(empty.entryIterator().hasNext());
		boolean noMoreEmpty = false;
		try { emptyIt.next(); } catch(final NoSuchElementException ex) { noMoreEmpty = true; }
		TestContext.assertTrue(noMoreEmpty);
		final FastLongFloatMap.Entry uninitEntry = (FastLongFloatMap.Entry) emptyIt;
		TestContext.assertTrue(uninitEntry.equals(uninitEntry));
		TestContext.assertFalse(uninitEntry.equals(null));
		uninitEntry.hashCode();
		TestContext.assertNotNull(uninitEntry.toString());
		int badBeforeNext = 0;
		try { uninitEntry.getKey(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.getValue(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.setValue(v1); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { emptyIt.remove(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		TestContext.assertEquals(4, badBeforeNext);
		empty.put(k1, v1);
		TestContext.assertTrue(empty.removeKey(k1));
		final FastLongFloatMap.EntryIterator tombIt = empty.entryIterator();
		TestContext.assertFalse(tombIt.hasNext());
		boolean noMoreTomb = false;
		try { tombIt.next(); } catch(final NoSuchElementException ex) { noMoreTomb = true; }
		TestContext.assertTrue(noMoreTomb);
		final FastLongFloatMap sharedEmpty = (FastLongFloatMap) empty.shared();
		TestContext.assertTrue(sharedEmpty.entrySet() == sharedEmpty.entrySet());
		TestContext.assertFalse(sharedEmpty.entrySet().iterator().hasNext());
		TestContext.assertFalse(sharedEmpty.entryIterator().hasNext());
		final FastLongFloatMap map = new FastLongFloatMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastLongFloatMap.EntrySet es = map.entrySet();
		TestContext.assertTrue(es == map.entrySet());
		TestContext.assertEquals(3, es.size());
		TestContext.assertFalse(es.isEmpty());
		TestContext.assertTrue(map.containsEntry(k1, v1));
		TestContext.assertTrue(map.containsEntry(k2, v2));
		TestContext.assertTrue(map.containsEntry(k3, v3));
		TestContext.assertFalse(map.containsEntry(k1, wrongVal));
		TestContext.assertFalse(map.containsEntry(kAbsent, v1));
		TestContext.assertFalse(map.containsEntry(kAbsent, v2));
		TestContext.assertTrue(es.contains(k1, v1));
		TestContext.assertTrue(es.contains(k2, v2));
		TestContext.assertFalse(es.contains(k1, wrongVal));
		TestContext.assertFalse(es.contains(kAbsent, v1));
		final FastLongFloatMap unmod = (FastLongFloatMap) map.unmodifiable();
		final FastLongFloatMap shared = (FastLongFloatMap) map.shared();
		final FastLongFloatMap sharedUnmod = (FastLongFloatMap) shared.unmodifiable();
		TestContext.assertTrue(unmod == map.unmodifiable());
		TestContext.assertTrue(sharedUnmod == shared.unmodifiable());
		TestContext.assertTrue(unmod.entrySet() == unmod.entrySet());
		TestContext.assertTrue(shared.entrySet() == shared.entrySet());
		TestContext.assertTrue(sharedUnmod.entrySet() == sharedUnmod.entrySet());
		TestContext.assertTrue(es.equals(es));
		TestContext.assertFalse(es.equals(null));
		TestContext.assertTrue(es.equals(unmod.entrySet()));
		TestContext.assertTrue(unmod.entrySet().equals(es));
		TestContext.assertTrue(es.equals(shared.entrySet()));
		TestContext.assertTrue(shared.entrySet().equals(es));
		TestContext.assertTrue(sharedUnmod.entrySet().equals(es));
		TestContext.assertEquals(map.hashCode(), es.hashCode());
		TestContext.assertEquals(map.hashCode(), unmod.entrySet().hashCode());
		TestContext.assertEquals(map.hashCode(), shared.entrySet().hashCode());
		TestContext.assertEquals(map.toString(), es.toString());
		TestContext.assertEquals(map.toString(), unmod.entrySet().toString());
		TestContext.assertTrue(unmod.containsEntry(k1, v1));
		TestContext.assertFalse(unmod.containsEntry(k1, wrongVal));
		TestContext.assertTrue(shared.containsEntry(k2, v2));
		TestContext.assertFalse(shared.containsEntry(kAbsent, v2));
		TestContext.assertTrue(sharedUnmod.containsEntry(k3, v3));
		final FastLongFloatMap.EntryIterator scan = es.iterator();
		FastLongFloatMap.Entry firstFlyweight = null;
		int count = 0;
		while(scan.hasNext()) {
			final FastLongFloatMap.Entry entry = scan.next();
			if(firstFlyweight == null) {
				firstFlyweight = entry;
			}
			else {
				TestContext.assertTrue(firstFlyweight == entry);
			}
			TestContext.assertTrue(entry.equals(entry));
			entry.hashCode();
			TestContext.assertEquals(entry.getKey() + "=" + entry.getValue(), entry.toString());
			TestContext.assertTrue(map.containsEntry(entry.getKey(), entry.getValue()));
			++count;
		}
		TestContext.assertEquals(3, count);
		final FastLongFloatMap.EntryIterator it = map.entryIterator();
		TestContext.assertTrue(it.hasNext());
		final FastLongFloatMap.Entry pair = it.next();
		final long curKey = pair.getKey();
		map.put(curKey, vUpd1);
		TestContext.assertTrue(Float.floatToIntBits(pair.getValue()) == Float.floatToIntBits(vUpd1));
		map.ensureCapacity(128);
		final float prevVal = pair.setValue(vUpd2);
		TestContext.assertTrue(Float.floatToIntBits(prevVal) == Float.floatToIntBits(vUpd1));
		TestContext.assertTrue(Float.floatToIntBits(pair.getValue()) == Float.floatToIntBits(vUpd2));
		TestContext.assertTrue(map.containsEntry(curKey, vUpd2));
		it.next();
		final long remKey = pair.getKey();
		map.ensureCapacity(256);
		it.remove();
		TestContext.assertFalse(map.containsKey(remKey));
		TestContext.assertEquals(2, map.size());
		boolean doubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { doubleRem = true; }
		TestContext.assertTrue(doubleRem);
		TestContext.assertEquals(remKey, pair.getKey());
		final float detachedPrev = pair.setValue(v1);
		TestContext.assertFalse(map.containsKey(remKey));
		it.next();
		final long extKey = pair.getKey();
		final float extOrig = pair.getValue();
		TestContext.assertTrue(map.removeKey(extKey));
		TestContext.assertEquals(1, map.size());
		final float extCur = pair.getValue();
		TestContext.assertTrue(Float.floatToIntBits(extCur) == Float.floatToIntBits(extOrig));
		final float extDetPrev = pair.setValue(vUpd1);
		TestContext.assertTrue(Float.floatToIntBits(extDetPrev) == Float.floatToIntBits(extOrig));
		TestContext.assertFalse(map.containsKey(extKey));
		it.remove();
		TestContext.assertEquals(1, map.size());
		boolean extDoubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { extDoubleRem = true; }
		TestContext.assertTrue(extDoubleRem);
		TestContext.assertFalse(es.remove(curKey, wrongVal));
		TestContext.assertEquals(1, es.size());
		TestContext.assertTrue(es.remove(curKey, vUpd2));
		TestContext.assertTrue(es.isEmpty());
		TestContext.assertEquals(0, map.size());
		map.put(k1, v1);
		TestContext.assertEquals(1, map.size());
		es.clear();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(es.isEmpty());
		final FastLongFloatMap backing = new FastLongFloatMap();
		backing.put(k1, v1);
		backing.put(k2, v2);
		backing.put(k3, v3);
		final FastLongFloatMap bUnmod = (FastLongFloatMap) backing.unmodifiable();
		final FastLongFloatMap bShared = (FastLongFloatMap) backing.shared();
		final FastLongFloatMap bSharedUnmod = (FastLongFloatMap) bShared.unmodifiable();
		final FastLongFloatMap.EntrySet uEs = bUnmod.entrySet();
		final FastLongFloatMap.EntrySet sEs = bShared.entrySet();
		final FastLongFloatMap.EntrySet suEs = bSharedUnmod.entrySet();
		TestContext.assertTrue(uEs == bUnmod.entrySet());
		TestContext.assertTrue(sEs == bShared.entrySet());
		TestContext.assertTrue(suEs == bSharedUnmod.entrySet());
		for(int pass = 0; pass < 2; ++pass) {
			StackContext.enter();
			try {
				int scCount = 0;
				final FastLongFloatMap.EntryIterator pIt = backing.entrySet().iterator();
				while(pIt.hasNext()) { final FastLongFloatMap.Entry pE = pIt.next(); TestContext.assertTrue(backing.containsEntry(pE.getKey(), pE.getValue())); ++scCount; }
				TestContext.assertEquals(3, scCount);
				int scShort = 0;
				final FastLongFloatMap.EntryIterator pShort = backing.entryIterator();
				while(pShort.hasNext()) { pShort.next(); ++scShort; }
				TestContext.assertEquals(3, scShort);
				int uCount = 0;
				final FastLongFloatMap.EntryIterator puIt = uEs.iterator();
				while(puIt.hasNext()) { puIt.next(); ++uCount; }
				TestContext.assertEquals(3, uCount);
				int sCount = 0;
				final FastLongFloatMap.EntryIterator psIt = sEs.iterator();
				while(psIt.hasNext()) { psIt.next(); ++sCount; }
				TestContext.assertEquals(3, sCount);
				int suCount = 0;
				final FastLongFloatMap.EntryIterator psuIt = bSharedUnmod.entryIterator();
				while(psuIt.hasNext()) { psuIt.next(); ++suCount; }
				TestContext.assertEquals(3, suCount);
			}
			finally {
				StackContext.exit();
			}
		}
		final FastLongFloatMap.EntryIterator sit = sEs.iterator();
		final FastLongFloatMap.Entry sPair = sit.next();
		final long sk1 = sPair.getKey();
		bShared.put(sk1, vUpd1);
		bShared.ensureCapacity(128);
		sPair.setValue(vUpd2);
		TestContext.assertTrue(Float.floatToIntBits(sPair.getValue()) == Float.floatToIntBits(vUpd2));
		TestContext.assertTrue(bShared.containsEntry(sk1, vUpd2));
		sit.remove();
		TestContext.assertFalse(bShared.containsKey(sk1));
		bShared.put(sk1, v1);
		final FastLongFloatMap.EntryIterator uit = uEs.iterator();
		int unmodReject = 0;
		try { uEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uEs.clear(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { ((FastLongFloatMap.Entry) uit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		final FastLongFloatMap.Entry uPair = uit.next();
		TestContext.assertTrue(Float.floatToIntBits(uPair.getValue()) == Float.floatToIntBits(backing.get(uPair.getKey())));
		try { uPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		TestContext.assertEquals(6, unmodReject);
		final FastLongFloatMap.EntryIterator suit = suEs.iterator();
		int sUnmodReject = 0;
		try { suEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suEs.clear(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { ((FastLongFloatMap.Entry) suit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		final FastLongFloatMap.Entry suPair = suit.next();
		TestContext.assertTrue(Float.floatToIntBits(suPair.getValue()) == Float.floatToIntBits(bShared.get(suPair.getKey())));
		try { suPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		TestContext.assertEquals(6, sUnmodReject);
		final FastLongFloatMap copiedFromUnmod = new FastLongFloatMap();
		TestContext.assertTrue(copiedFromUnmod.putAll(bUnmod));
		TestContext.assertTrue(copiedFromUnmod.equals(backing));
		final FastLongFloatMap copiedFromShared = new FastLongFloatMap();
		TestContext.assertTrue(copiedFromShared.putAll(bShared));
		TestContext.assertTrue(copiedFromShared.equals(backing));
		TestContext.assertFalse(backing.putAll(bUnmod));
		TestContext.assertFalse(backing.putAll(bShared));
		TestContext.assertFalse(bShared.putAll(bSharedUnmod));
		try {
			final FastLongFloatMap clonedMap = (FastLongFloatMap) backing.clone();
			TestContext.assertTrue(clonedMap.unmodifiable() != bUnmod);
			TestContext.assertTrue(clonedMap.entrySet() != backing.entrySet());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkLongIntMapEntrySet() {
		final long k1 = Long.MIN_VALUE;
		final long k2 = 0x100000001L;
		final long k3 = 42L;
		final long kAbsent = 9999999999L;
		final int v1 = Integer.MIN_VALUE;
		final int v2 = 0;
		final int v3 = Integer.MAX_VALUE;
		final int vUpd1 = 123;
		final int vUpd2 = 456;
		final int wrongVal = 777;
		final FastLongIntMap empty = new FastLongIntMap();
		final FastLongIntMap.EntrySet emptyEs = empty.entrySet();
		TestContext.assertTrue(emptyEs == empty.entrySet());
		TestContext.assertTrue(emptyEs.isEmpty());
		TestContext.assertEquals(0, emptyEs.size());
		TestContext.assertFalse(emptyEs.contains(k1, v1));
		final FastLongIntMap.EntryIterator emptyIt = emptyEs.iterator();
		TestContext.assertFalse(emptyIt.hasNext());
		TestContext.assertFalse(empty.entryIterator().hasNext());
		boolean noMoreEmpty = false;
		try { emptyIt.next(); } catch(final NoSuchElementException ex) { noMoreEmpty = true; }
		TestContext.assertTrue(noMoreEmpty);
		final FastLongIntMap.Entry uninitEntry = (FastLongIntMap.Entry) emptyIt;
		TestContext.assertTrue(uninitEntry.equals(uninitEntry));
		TestContext.assertFalse(uninitEntry.equals(null));
		uninitEntry.hashCode();
		TestContext.assertNotNull(uninitEntry.toString());
		int badBeforeNext = 0;
		try { uninitEntry.getKey(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.getValue(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.setValue(v1); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { emptyIt.remove(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		TestContext.assertEquals(4, badBeforeNext);
		empty.put(k1, v1);
		TestContext.assertTrue(empty.removeKey(k1));
		final FastLongIntMap.EntryIterator tombIt = empty.entryIterator();
		TestContext.assertFalse(tombIt.hasNext());
		boolean noMoreTomb = false;
		try { tombIt.next(); } catch(final NoSuchElementException ex) { noMoreTomb = true; }
		TestContext.assertTrue(noMoreTomb);
		final FastLongIntMap sharedEmpty = (FastLongIntMap) empty.shared();
		TestContext.assertTrue(sharedEmpty.entrySet() == sharedEmpty.entrySet());
		TestContext.assertFalse(sharedEmpty.entrySet().iterator().hasNext());
		TestContext.assertFalse(sharedEmpty.entryIterator().hasNext());
		final FastLongIntMap map = new FastLongIntMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastLongIntMap.EntrySet es = map.entrySet();
		TestContext.assertTrue(es == map.entrySet());
		TestContext.assertEquals(3, es.size());
		TestContext.assertFalse(es.isEmpty());
		TestContext.assertTrue(map.containsEntry(k1, v1));
		TestContext.assertTrue(map.containsEntry(k2, v2));
		TestContext.assertTrue(map.containsEntry(k3, v3));
		TestContext.assertFalse(map.containsEntry(k1, wrongVal));
		TestContext.assertFalse(map.containsEntry(kAbsent, v1));
		TestContext.assertFalse(map.containsEntry(kAbsent, v2));
		TestContext.assertTrue(es.contains(k1, v1));
		TestContext.assertTrue(es.contains(k2, v2));
		TestContext.assertFalse(es.contains(k1, wrongVal));
		TestContext.assertFalse(es.contains(kAbsent, v1));
		final FastLongIntMap unmod = (FastLongIntMap) map.unmodifiable();
		final FastLongIntMap shared = (FastLongIntMap) map.shared();
		final FastLongIntMap sharedUnmod = (FastLongIntMap) shared.unmodifiable();
		TestContext.assertTrue(unmod == map.unmodifiable());
		TestContext.assertTrue(sharedUnmod == shared.unmodifiable());
		TestContext.assertTrue(unmod.entrySet() == unmod.entrySet());
		TestContext.assertTrue(shared.entrySet() == shared.entrySet());
		TestContext.assertTrue(sharedUnmod.entrySet() == sharedUnmod.entrySet());
		TestContext.assertTrue(es.equals(es));
		TestContext.assertFalse(es.equals(null));
		TestContext.assertTrue(es.equals(unmod.entrySet()));
		TestContext.assertTrue(unmod.entrySet().equals(es));
		TestContext.assertTrue(es.equals(shared.entrySet()));
		TestContext.assertTrue(shared.entrySet().equals(es));
		TestContext.assertTrue(sharedUnmod.entrySet().equals(es));
		TestContext.assertEquals(map.hashCode(), es.hashCode());
		TestContext.assertEquals(map.hashCode(), unmod.entrySet().hashCode());
		TestContext.assertEquals(map.hashCode(), shared.entrySet().hashCode());
		TestContext.assertEquals(map.toString(), es.toString());
		TestContext.assertEquals(map.toString(), unmod.entrySet().toString());
		TestContext.assertTrue(unmod.containsEntry(k1, v1));
		TestContext.assertFalse(unmod.containsEntry(k1, wrongVal));
		TestContext.assertTrue(shared.containsEntry(k2, v2));
		TestContext.assertFalse(shared.containsEntry(kAbsent, v2));
		TestContext.assertTrue(sharedUnmod.containsEntry(k3, v3));
		final FastLongIntMap.EntryIterator scan = es.iterator();
		FastLongIntMap.Entry firstFlyweight = null;
		int count = 0;
		while(scan.hasNext()) {
			final FastLongIntMap.Entry entry = scan.next();
			if(firstFlyweight == null) {
				firstFlyweight = entry;
			}
			else {
				TestContext.assertTrue(firstFlyweight == entry);
			}
			TestContext.assertTrue(entry.equals(entry));
			entry.hashCode();
			TestContext.assertEquals(entry.getKey() + "=" + entry.getValue(), entry.toString());
			TestContext.assertTrue(map.containsEntry(entry.getKey(), entry.getValue()));
			++count;
		}
		TestContext.assertEquals(3, count);
		final FastLongIntMap.EntryIterator it = map.entryIterator();
		TestContext.assertTrue(it.hasNext());
		final FastLongIntMap.Entry pair = it.next();
		final long curKey = pair.getKey();
		map.put(curKey, vUpd1);
		TestContext.assertTrue((pair.getValue()) == (vUpd1));
		map.ensureCapacity(128);
		final int prevVal = pair.setValue(vUpd2);
		TestContext.assertTrue((prevVal) == (vUpd1));
		TestContext.assertTrue((pair.getValue()) == (vUpd2));
		TestContext.assertTrue(map.containsEntry(curKey, vUpd2));
		it.next();
		final long remKey = pair.getKey();
		map.ensureCapacity(256);
		it.remove();
		TestContext.assertFalse(map.containsKey(remKey));
		TestContext.assertEquals(2, map.size());
		boolean doubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { doubleRem = true; }
		TestContext.assertTrue(doubleRem);
		TestContext.assertEquals(remKey, pair.getKey());
		final int detachedPrev = pair.setValue(v1);
		TestContext.assertFalse(map.containsKey(remKey));
		it.next();
		final long extKey = pair.getKey();
		final int extOrig = pair.getValue();
		TestContext.assertTrue(map.removeKey(extKey));
		TestContext.assertEquals(1, map.size());
		final int extCur = pair.getValue();
		TestContext.assertTrue((extCur) == (extOrig));
		final int extDetPrev = pair.setValue(vUpd1);
		TestContext.assertTrue((extDetPrev) == (extOrig));
		TestContext.assertFalse(map.containsKey(extKey));
		it.remove();
		TestContext.assertEquals(1, map.size());
		boolean extDoubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { extDoubleRem = true; }
		TestContext.assertTrue(extDoubleRem);
		TestContext.assertFalse(es.remove(curKey, wrongVal));
		TestContext.assertEquals(1, es.size());
		TestContext.assertTrue(es.remove(curKey, vUpd2));
		TestContext.assertTrue(es.isEmpty());
		TestContext.assertEquals(0, map.size());
		map.put(k1, v1);
		TestContext.assertEquals(1, map.size());
		es.clear();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(es.isEmpty());
		final FastLongIntMap backing = new FastLongIntMap();
		backing.put(k1, v1);
		backing.put(k2, v2);
		backing.put(k3, v3);
		final FastLongIntMap bUnmod = (FastLongIntMap) backing.unmodifiable();
		final FastLongIntMap bShared = (FastLongIntMap) backing.shared();
		final FastLongIntMap bSharedUnmod = (FastLongIntMap) bShared.unmodifiable();
		final FastLongIntMap.EntrySet uEs = bUnmod.entrySet();
		final FastLongIntMap.EntrySet sEs = bShared.entrySet();
		final FastLongIntMap.EntrySet suEs = bSharedUnmod.entrySet();
		TestContext.assertTrue(uEs == bUnmod.entrySet());
		TestContext.assertTrue(sEs == bShared.entrySet());
		TestContext.assertTrue(suEs == bSharedUnmod.entrySet());
		for(int pass = 0; pass < 2; ++pass) {
			StackContext.enter();
			try {
				int scCount = 0;
				final FastLongIntMap.EntryIterator pIt = backing.entrySet().iterator();
				while(pIt.hasNext()) { final FastLongIntMap.Entry pE = pIt.next(); TestContext.assertTrue(backing.containsEntry(pE.getKey(), pE.getValue())); ++scCount; }
				TestContext.assertEquals(3, scCount);
				int scShort = 0;
				final FastLongIntMap.EntryIterator pShort = backing.entryIterator();
				while(pShort.hasNext()) { pShort.next(); ++scShort; }
				TestContext.assertEquals(3, scShort);
				int uCount = 0;
				final FastLongIntMap.EntryIterator puIt = uEs.iterator();
				while(puIt.hasNext()) { puIt.next(); ++uCount; }
				TestContext.assertEquals(3, uCount);
				int sCount = 0;
				final FastLongIntMap.EntryIterator psIt = sEs.iterator();
				while(psIt.hasNext()) { psIt.next(); ++sCount; }
				TestContext.assertEquals(3, sCount);
				int suCount = 0;
				final FastLongIntMap.EntryIterator psuIt = bSharedUnmod.entryIterator();
				while(psuIt.hasNext()) { psuIt.next(); ++suCount; }
				TestContext.assertEquals(3, suCount);
			}
			finally {
				StackContext.exit();
			}
		}
		final FastLongIntMap.EntryIterator sit = sEs.iterator();
		final FastLongIntMap.Entry sPair = sit.next();
		final long sk1 = sPair.getKey();
		bShared.put(sk1, vUpd1);
		bShared.ensureCapacity(128);
		sPair.setValue(vUpd2);
		TestContext.assertTrue((sPair.getValue()) == (vUpd2));
		TestContext.assertTrue(bShared.containsEntry(sk1, vUpd2));
		sit.remove();
		TestContext.assertFalse(bShared.containsKey(sk1));
		bShared.put(sk1, v1);
		final FastLongIntMap.EntryIterator uit = uEs.iterator();
		int unmodReject = 0;
		try { uEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uEs.clear(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { ((FastLongIntMap.Entry) uit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		final FastLongIntMap.Entry uPair = uit.next();
		TestContext.assertTrue((uPair.getValue()) == (backing.get(uPair.getKey())));
		try { uPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		TestContext.assertEquals(6, unmodReject);
		final FastLongIntMap.EntryIterator suit = suEs.iterator();
		int sUnmodReject = 0;
		try { suEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suEs.clear(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { ((FastLongIntMap.Entry) suit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		final FastLongIntMap.Entry suPair = suit.next();
		TestContext.assertTrue((suPair.getValue()) == (bShared.get(suPair.getKey())));
		try { suPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		TestContext.assertEquals(6, sUnmodReject);
		final FastLongIntMap copiedFromUnmod = new FastLongIntMap();
		TestContext.assertTrue(copiedFromUnmod.putAll(bUnmod));
		TestContext.assertTrue(copiedFromUnmod.equals(backing));
		final FastLongIntMap copiedFromShared = new FastLongIntMap();
		TestContext.assertTrue(copiedFromShared.putAll(bShared));
		TestContext.assertTrue(copiedFromShared.equals(backing));
		TestContext.assertFalse(backing.putAll(bUnmod));
		TestContext.assertFalse(backing.putAll(bShared));
		TestContext.assertFalse(bShared.putAll(bSharedUnmod));
		try {
			final FastLongIntMap clonedMap = (FastLongIntMap) backing.clone();
			TestContext.assertTrue(clonedMap.unmodifiable() != bUnmod);
			TestContext.assertTrue(clonedMap.entrySet() != backing.entrySet());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkLongLongMapEntrySet() {
		final long k1 = Long.MIN_VALUE;
		final long k2 = 0x100000001L;
		final long k3 = 42L;
		final long kAbsent = 9999999999L;
		final long v1 = Long.MIN_VALUE;
		final long v2 = 0L;
		final long v3 = Long.MAX_VALUE;
		final long vUpd1 = 0x100000001L;
		final long vUpd2 = 99L;
		final long wrongVal = 888L;
		final FastLongLongMap empty = new FastLongLongMap();
		final FastLongLongMap.EntrySet emptyEs = empty.entrySet();
		TestContext.assertTrue(emptyEs == empty.entrySet());
		TestContext.assertTrue(emptyEs.isEmpty());
		TestContext.assertEquals(0, emptyEs.size());
		TestContext.assertFalse(emptyEs.contains(k1, v1));
		final FastLongLongMap.EntryIterator emptyIt = emptyEs.iterator();
		TestContext.assertFalse(emptyIt.hasNext());
		TestContext.assertFalse(empty.entryIterator().hasNext());
		boolean noMoreEmpty = false;
		try { emptyIt.next(); } catch(final NoSuchElementException ex) { noMoreEmpty = true; }
		TestContext.assertTrue(noMoreEmpty);
		final FastLongLongMap.Entry uninitEntry = (FastLongLongMap.Entry) emptyIt;
		TestContext.assertTrue(uninitEntry.equals(uninitEntry));
		TestContext.assertFalse(uninitEntry.equals(null));
		uninitEntry.hashCode();
		TestContext.assertNotNull(uninitEntry.toString());
		int badBeforeNext = 0;
		try { uninitEntry.getKey(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.getValue(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.setValue(v1); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { emptyIt.remove(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		TestContext.assertEquals(4, badBeforeNext);
		empty.put(k1, v1);
		TestContext.assertTrue(empty.removeKey(k1));
		final FastLongLongMap.EntryIterator tombIt = empty.entryIterator();
		TestContext.assertFalse(tombIt.hasNext());
		boolean noMoreTomb = false;
		try { tombIt.next(); } catch(final NoSuchElementException ex) { noMoreTomb = true; }
		TestContext.assertTrue(noMoreTomb);
		final FastLongLongMap sharedEmpty = (FastLongLongMap) empty.shared();
		TestContext.assertTrue(sharedEmpty.entrySet() == sharedEmpty.entrySet());
		TestContext.assertFalse(sharedEmpty.entrySet().iterator().hasNext());
		TestContext.assertFalse(sharedEmpty.entryIterator().hasNext());
		final FastLongLongMap map = new FastLongLongMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastLongLongMap.EntrySet es = map.entrySet();
		TestContext.assertTrue(es == map.entrySet());
		TestContext.assertEquals(3, es.size());
		TestContext.assertFalse(es.isEmpty());
		TestContext.assertTrue(map.containsEntry(k1, v1));
		TestContext.assertTrue(map.containsEntry(k2, v2));
		TestContext.assertTrue(map.containsEntry(k3, v3));
		TestContext.assertFalse(map.containsEntry(k1, wrongVal));
		TestContext.assertFalse(map.containsEntry(kAbsent, v1));
		TestContext.assertFalse(map.containsEntry(kAbsent, v2));
		TestContext.assertTrue(es.contains(k1, v1));
		TestContext.assertTrue(es.contains(k2, v2));
		TestContext.assertFalse(es.contains(k1, wrongVal));
		TestContext.assertFalse(es.contains(kAbsent, v1));
		final FastLongLongMap unmod = (FastLongLongMap) map.unmodifiable();
		final FastLongLongMap shared = (FastLongLongMap) map.shared();
		final FastLongLongMap sharedUnmod = (FastLongLongMap) shared.unmodifiable();
		TestContext.assertTrue(unmod == map.unmodifiable());
		TestContext.assertTrue(sharedUnmod == shared.unmodifiable());
		TestContext.assertTrue(unmod.entrySet() == unmod.entrySet());
		TestContext.assertTrue(shared.entrySet() == shared.entrySet());
		TestContext.assertTrue(sharedUnmod.entrySet() == sharedUnmod.entrySet());
		TestContext.assertTrue(es.equals(es));
		TestContext.assertFalse(es.equals(null));
		TestContext.assertTrue(es.equals(unmod.entrySet()));
		TestContext.assertTrue(unmod.entrySet().equals(es));
		TestContext.assertTrue(es.equals(shared.entrySet()));
		TestContext.assertTrue(shared.entrySet().equals(es));
		TestContext.assertTrue(sharedUnmod.entrySet().equals(es));
		TestContext.assertEquals(map.hashCode(), es.hashCode());
		TestContext.assertEquals(map.hashCode(), unmod.entrySet().hashCode());
		TestContext.assertEquals(map.hashCode(), shared.entrySet().hashCode());
		TestContext.assertEquals(map.toString(), es.toString());
		TestContext.assertEquals(map.toString(), unmod.entrySet().toString());
		TestContext.assertTrue(unmod.containsEntry(k1, v1));
		TestContext.assertFalse(unmod.containsEntry(k1, wrongVal));
		TestContext.assertTrue(shared.containsEntry(k2, v2));
		TestContext.assertFalse(shared.containsEntry(kAbsent, v2));
		TestContext.assertTrue(sharedUnmod.containsEntry(k3, v3));
		final FastLongLongMap.EntryIterator scan = es.iterator();
		FastLongLongMap.Entry firstFlyweight = null;
		int count = 0;
		while(scan.hasNext()) {
			final FastLongLongMap.Entry entry = scan.next();
			if(firstFlyweight == null) {
				firstFlyweight = entry;
			}
			else {
				TestContext.assertTrue(firstFlyweight == entry);
			}
			TestContext.assertTrue(entry.equals(entry));
			entry.hashCode();
			TestContext.assertEquals(entry.getKey() + "=" + entry.getValue(), entry.toString());
			TestContext.assertTrue(map.containsEntry(entry.getKey(), entry.getValue()));
			++count;
		}
		TestContext.assertEquals(3, count);
		final FastLongLongMap.EntryIterator it = map.entryIterator();
		TestContext.assertTrue(it.hasNext());
		final FastLongLongMap.Entry pair = it.next();
		final long curKey = pair.getKey();
		map.put(curKey, vUpd1);
		TestContext.assertTrue((pair.getValue()) == (vUpd1));
		map.ensureCapacity(128);
		final long prevVal = pair.setValue(vUpd2);
		TestContext.assertTrue((prevVal) == (vUpd1));
		TestContext.assertTrue((pair.getValue()) == (vUpd2));
		TestContext.assertTrue(map.containsEntry(curKey, vUpd2));
		it.next();
		final long remKey = pair.getKey();
		map.ensureCapacity(256);
		it.remove();
		TestContext.assertFalse(map.containsKey(remKey));
		TestContext.assertEquals(2, map.size());
		boolean doubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { doubleRem = true; }
		TestContext.assertTrue(doubleRem);
		TestContext.assertEquals(remKey, pair.getKey());
		final long detachedPrev = pair.setValue(v1);
		TestContext.assertFalse(map.containsKey(remKey));
		it.next();
		final long extKey = pair.getKey();
		final long extOrig = pair.getValue();
		TestContext.assertTrue(map.removeKey(extKey));
		TestContext.assertEquals(1, map.size());
		final long extCur = pair.getValue();
		TestContext.assertTrue((extCur) == (extOrig));
		final long extDetPrev = pair.setValue(vUpd1);
		TestContext.assertTrue((extDetPrev) == (extOrig));
		TestContext.assertFalse(map.containsKey(extKey));
		it.remove();
		TestContext.assertEquals(1, map.size());
		boolean extDoubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { extDoubleRem = true; }
		TestContext.assertTrue(extDoubleRem);
		TestContext.assertFalse(es.remove(curKey, wrongVal));
		TestContext.assertEquals(1, es.size());
		TestContext.assertTrue(es.remove(curKey, vUpd2));
		TestContext.assertTrue(es.isEmpty());
		TestContext.assertEquals(0, map.size());
		map.put(k1, v1);
		TestContext.assertEquals(1, map.size());
		es.clear();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(es.isEmpty());
		final FastLongLongMap backing = new FastLongLongMap();
		backing.put(k1, v1);
		backing.put(k2, v2);
		backing.put(k3, v3);
		final FastLongLongMap bUnmod = (FastLongLongMap) backing.unmodifiable();
		final FastLongLongMap bShared = (FastLongLongMap) backing.shared();
		final FastLongLongMap bSharedUnmod = (FastLongLongMap) bShared.unmodifiable();
		final FastLongLongMap.EntrySet uEs = bUnmod.entrySet();
		final FastLongLongMap.EntrySet sEs = bShared.entrySet();
		final FastLongLongMap.EntrySet suEs = bSharedUnmod.entrySet();
		TestContext.assertTrue(uEs == bUnmod.entrySet());
		TestContext.assertTrue(sEs == bShared.entrySet());
		TestContext.assertTrue(suEs == bSharedUnmod.entrySet());
		for(int pass = 0; pass < 2; ++pass) {
			StackContext.enter();
			try {
				int scCount = 0;
				final FastLongLongMap.EntryIterator pIt = backing.entrySet().iterator();
				while(pIt.hasNext()) { final FastLongLongMap.Entry pE = pIt.next(); TestContext.assertTrue(backing.containsEntry(pE.getKey(), pE.getValue())); ++scCount; }
				TestContext.assertEquals(3, scCount);
				int scShort = 0;
				final FastLongLongMap.EntryIterator pShort = backing.entryIterator();
				while(pShort.hasNext()) { pShort.next(); ++scShort; }
				TestContext.assertEquals(3, scShort);
				int uCount = 0;
				final FastLongLongMap.EntryIterator puIt = uEs.iterator();
				while(puIt.hasNext()) { puIt.next(); ++uCount; }
				TestContext.assertEquals(3, uCount);
				int sCount = 0;
				final FastLongLongMap.EntryIterator psIt = sEs.iterator();
				while(psIt.hasNext()) { psIt.next(); ++sCount; }
				TestContext.assertEquals(3, sCount);
				int suCount = 0;
				final FastLongLongMap.EntryIterator psuIt = bSharedUnmod.entryIterator();
				while(psuIt.hasNext()) { psuIt.next(); ++suCount; }
				TestContext.assertEquals(3, suCount);
			}
			finally {
				StackContext.exit();
			}
		}
		final FastLongLongMap.EntryIterator sit = sEs.iterator();
		final FastLongLongMap.Entry sPair = sit.next();
		final long sk1 = sPair.getKey();
		bShared.put(sk1, vUpd1);
		bShared.ensureCapacity(128);
		sPair.setValue(vUpd2);
		TestContext.assertTrue((sPair.getValue()) == (vUpd2));
		TestContext.assertTrue(bShared.containsEntry(sk1, vUpd2));
		sit.remove();
		TestContext.assertFalse(bShared.containsKey(sk1));
		bShared.put(sk1, v1);
		final FastLongLongMap.EntryIterator uit = uEs.iterator();
		int unmodReject = 0;
		try { uEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uEs.clear(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { ((FastLongLongMap.Entry) uit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		final FastLongLongMap.Entry uPair = uit.next();
		TestContext.assertTrue((uPair.getValue()) == (backing.get(uPair.getKey())));
		try { uPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		TestContext.assertEquals(6, unmodReject);
		final FastLongLongMap.EntryIterator suit = suEs.iterator();
		int sUnmodReject = 0;
		try { suEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suEs.clear(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { ((FastLongLongMap.Entry) suit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		final FastLongLongMap.Entry suPair = suit.next();
		TestContext.assertTrue((suPair.getValue()) == (bShared.get(suPair.getKey())));
		try { suPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		TestContext.assertEquals(6, sUnmodReject);
		final FastLongLongMap copiedFromUnmod = new FastLongLongMap();
		TestContext.assertTrue(copiedFromUnmod.putAll(bUnmod));
		TestContext.assertTrue(copiedFromUnmod.equals(backing));
		final FastLongLongMap copiedFromShared = new FastLongLongMap();
		TestContext.assertTrue(copiedFromShared.putAll(bShared));
		TestContext.assertTrue(copiedFromShared.equals(backing));
		TestContext.assertFalse(backing.putAll(bUnmod));
		TestContext.assertFalse(backing.putAll(bShared));
		TestContext.assertFalse(bShared.putAll(bSharedUnmod));
		try {
			final FastLongLongMap clonedMap = (FastLongLongMap) backing.clone();
			TestContext.assertTrue(clonedMap.unmodifiable() != bUnmod);
			TestContext.assertTrue(clonedMap.entrySet() != backing.entrySet());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkLongObjectMapEntrySet() {
		final long k1 = Long.MIN_VALUE;
		final long k2 = 0x100000001L;
		final long k3 = 42L;
		final long kAbsent = 9999999999L;
		final Object v1 = "v1";
		final Object v2 = null;
		final Object v3 = "v3";
		final Object vUpd1 = "upd1";
		final Object vUpd2 = "upd2";
		final Object wrongVal = "wrong";
		final FastLongObjectMap empty = new FastLongObjectMap();
		final FastLongObjectMap.EntrySet emptyEs = empty.entrySet();
		TestContext.assertTrue(emptyEs == empty.entrySet());
		TestContext.assertTrue(emptyEs.isEmpty());
		TestContext.assertEquals(0, emptyEs.size());
		TestContext.assertFalse(emptyEs.contains(k1, v1));
		final FastLongObjectMap.EntryIterator emptyIt = emptyEs.iterator();
		TestContext.assertFalse(emptyIt.hasNext());
		TestContext.assertFalse(empty.entryIterator().hasNext());
		boolean noMoreEmpty = false;
		try { emptyIt.next(); } catch(final NoSuchElementException ex) { noMoreEmpty = true; }
		TestContext.assertTrue(noMoreEmpty);
		final FastLongObjectMap.Entry uninitEntry = (FastLongObjectMap.Entry) emptyIt;
		TestContext.assertTrue(uninitEntry.equals(uninitEntry));
		TestContext.assertFalse(uninitEntry.equals(null));
		uninitEntry.hashCode();
		TestContext.assertNotNull(uninitEntry.toString());
		int badBeforeNext = 0;
		try { uninitEntry.getKey(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.getValue(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.setValue(v1); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { emptyIt.remove(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		TestContext.assertEquals(4, badBeforeNext);
		empty.put(k1, v1);
		TestContext.assertTrue(empty.removeKey(k1));
		final FastLongObjectMap.EntryIterator tombIt = empty.entryIterator();
		TestContext.assertFalse(tombIt.hasNext());
		boolean noMoreTomb = false;
		try { tombIt.next(); } catch(final NoSuchElementException ex) { noMoreTomb = true; }
		TestContext.assertTrue(noMoreTomb);
		final FastLongObjectMap sharedEmpty = (FastLongObjectMap) empty.shared();
		TestContext.assertTrue(sharedEmpty.entrySet() == sharedEmpty.entrySet());
		TestContext.assertFalse(sharedEmpty.entrySet().iterator().hasNext());
		TestContext.assertFalse(sharedEmpty.entryIterator().hasNext());
		final FastLongObjectMap map = new FastLongObjectMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastLongObjectMap.EntrySet es = map.entrySet();
		TestContext.assertTrue(es == map.entrySet());
		TestContext.assertEquals(3, es.size());
		TestContext.assertFalse(es.isEmpty());
		TestContext.assertTrue(map.containsEntry(k1, v1));
		TestContext.assertTrue(map.containsEntry(k2, v2));
		TestContext.assertTrue(map.containsEntry(k3, v3));
		TestContext.assertFalse(map.containsEntry(k1, wrongVal));
		TestContext.assertFalse(map.containsEntry(kAbsent, v1));
		TestContext.assertFalse(map.containsEntry(kAbsent, v2));
		TestContext.assertTrue(es.contains(k1, v1));
		TestContext.assertTrue(es.contains(k2, v2));
		TestContext.assertFalse(es.contains(k1, wrongVal));
		TestContext.assertFalse(es.contains(kAbsent, v1));
		TestContext.assertTrue(map.containsEntry(k1, new String("v1")));
		TestContext.assertTrue(es.contains(k1, new String("v1")));
		TestContext.assertFalse(map.containsEntry(k2, "null"));
		final FastLongObjectMap unmod = (FastLongObjectMap) map.unmodifiable();
		final FastLongObjectMap shared = (FastLongObjectMap) map.shared();
		final FastLongObjectMap sharedUnmod = (FastLongObjectMap) shared.unmodifiable();
		TestContext.assertTrue(unmod == map.unmodifiable());
		TestContext.assertTrue(sharedUnmod == shared.unmodifiable());
		TestContext.assertTrue(unmod.entrySet() == unmod.entrySet());
		TestContext.assertTrue(shared.entrySet() == shared.entrySet());
		TestContext.assertTrue(sharedUnmod.entrySet() == sharedUnmod.entrySet());
		TestContext.assertTrue(es.equals(es));
		TestContext.assertFalse(es.equals(null));
		TestContext.assertTrue(es.equals(unmod.entrySet()));
		TestContext.assertTrue(unmod.entrySet().equals(es));
		TestContext.assertTrue(es.equals(shared.entrySet()));
		TestContext.assertTrue(shared.entrySet().equals(es));
		TestContext.assertTrue(sharedUnmod.entrySet().equals(es));
		TestContext.assertEquals(map.hashCode(), es.hashCode());
		TestContext.assertEquals(map.hashCode(), unmod.entrySet().hashCode());
		TestContext.assertEquals(map.hashCode(), shared.entrySet().hashCode());
		TestContext.assertEquals(map.toString(), es.toString());
		TestContext.assertEquals(map.toString(), unmod.entrySet().toString());
		TestContext.assertTrue(unmod.containsEntry(k1, v1));
		TestContext.assertFalse(unmod.containsEntry(k1, wrongVal));
		TestContext.assertTrue(shared.containsEntry(k2, v2));
		TestContext.assertFalse(shared.containsEntry(kAbsent, v2));
		TestContext.assertTrue(sharedUnmod.containsEntry(k3, v3));
		final FastLongObjectMap.EntryIterator scan = es.iterator();
		FastLongObjectMap.Entry firstFlyweight = null;
		int count = 0;
		while(scan.hasNext()) {
			final FastLongObjectMap.Entry entry = scan.next();
			if(firstFlyweight == null) {
				firstFlyweight = entry;
			}
			else {
				TestContext.assertTrue(firstFlyweight == entry);
			}
			TestContext.assertTrue(entry.equals(entry));
			entry.hashCode();
			TestContext.assertEquals(entry.getKey() + "=" + entry.getValue(), entry.toString());
			TestContext.assertTrue(map.containsEntry(entry.getKey(), entry.getValue()));
			++count;
		}
		TestContext.assertEquals(3, count);
		final FastLongObjectMap.EntryIterator it = map.entryIterator();
		TestContext.assertTrue(it.hasNext());
		final FastLongObjectMap.Entry pair = it.next();
		final long curKey = pair.getKey();
		map.put(curKey, vUpd1);
		TestContext.assertTrue(((vUpd1) == null ? (pair.getValue()) == null : (vUpd1).equals(pair.getValue())));
		map.ensureCapacity(128);
		final Object prevVal = pair.setValue(vUpd2);
		TestContext.assertTrue(((vUpd1) == null ? (prevVal) == null : (vUpd1).equals(prevVal)));
		TestContext.assertTrue(((vUpd2) == null ? (pair.getValue()) == null : (vUpd2).equals(pair.getValue())));
		TestContext.assertTrue(map.containsEntry(curKey, vUpd2));
		it.next();
		final long remKey = pair.getKey();
		map.ensureCapacity(256);
		it.remove();
		TestContext.assertFalse(map.containsKey(remKey));
		TestContext.assertEquals(2, map.size());
		boolean doubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { doubleRem = true; }
		TestContext.assertTrue(doubleRem);
		TestContext.assertEquals(remKey, pair.getKey());
		final Object detachedPrev = pair.setValue(v1);
		TestContext.assertFalse(map.containsKey(remKey));
		it.next();
		final long extKey = pair.getKey();
		final Object extOrig = pair.getValue();
		TestContext.assertTrue(map.removeKey(extKey));
		TestContext.assertEquals(1, map.size());
		final Object extCur = pair.getValue();
		TestContext.assertTrue(((extOrig) == null ? (extCur) == null : (extOrig).equals(extCur)));
		final Object extDetPrev = pair.setValue(vUpd1);
		TestContext.assertTrue(((extOrig) == null ? (extDetPrev) == null : (extOrig).equals(extDetPrev)));
		TestContext.assertFalse(map.containsKey(extKey));
		it.remove();
		TestContext.assertEquals(1, map.size());
		boolean extDoubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { extDoubleRem = true; }
		TestContext.assertTrue(extDoubleRem);
		TestContext.assertFalse(es.remove(curKey, wrongVal));
		TestContext.assertEquals(1, es.size());
		TestContext.assertTrue(es.remove(curKey, vUpd2));
		TestContext.assertTrue(es.isEmpty());
		TestContext.assertEquals(0, map.size());
		map.put(k1, v1);
		TestContext.assertEquals(1, map.size());
		es.clear();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(es.isEmpty());
		final FastLongObjectMap backing = new FastLongObjectMap();
		backing.put(k1, v1);
		backing.put(k2, v2);
		backing.put(k3, v3);
		final FastLongObjectMap bUnmod = (FastLongObjectMap) backing.unmodifiable();
		final FastLongObjectMap bShared = (FastLongObjectMap) backing.shared();
		final FastLongObjectMap bSharedUnmod = (FastLongObjectMap) bShared.unmodifiable();
		final FastLongObjectMap.EntrySet uEs = bUnmod.entrySet();
		final FastLongObjectMap.EntrySet sEs = bShared.entrySet();
		final FastLongObjectMap.EntrySet suEs = bSharedUnmod.entrySet();
		TestContext.assertTrue(uEs == bUnmod.entrySet());
		TestContext.assertTrue(sEs == bShared.entrySet());
		TestContext.assertTrue(suEs == bSharedUnmod.entrySet());
		for(int pass = 0; pass < 2; ++pass) {
			StackContext.enter();
			try {
				int scCount = 0;
				final FastLongObjectMap.EntryIterator pIt = backing.entrySet().iterator();
				while(pIt.hasNext()) { final FastLongObjectMap.Entry pE = pIt.next(); TestContext.assertTrue(backing.containsEntry(pE.getKey(), pE.getValue())); ++scCount; }
				TestContext.assertEquals(3, scCount);
				int scShort = 0;
				final FastLongObjectMap.EntryIterator pShort = backing.entryIterator();
				while(pShort.hasNext()) { pShort.next(); ++scShort; }
				TestContext.assertEquals(3, scShort);
				int uCount = 0;
				final FastLongObjectMap.EntryIterator puIt = uEs.iterator();
				while(puIt.hasNext()) { puIt.next(); ++uCount; }
				TestContext.assertEquals(3, uCount);
				int sCount = 0;
				final FastLongObjectMap.EntryIterator psIt = sEs.iterator();
				while(psIt.hasNext()) { psIt.next(); ++sCount; }
				TestContext.assertEquals(3, sCount);
				int suCount = 0;
				final FastLongObjectMap.EntryIterator psuIt = bSharedUnmod.entryIterator();
				while(psuIt.hasNext()) { psuIt.next(); ++suCount; }
				TestContext.assertEquals(3, suCount);
			}
			finally {
				StackContext.exit();
			}
		}
		final FastLongObjectMap.EntryIterator sit = sEs.iterator();
		final FastLongObjectMap.Entry sPair = sit.next();
		final long sk1 = sPair.getKey();
		bShared.put(sk1, vUpd1);
		bShared.ensureCapacity(128);
		sPair.setValue(vUpd2);
		TestContext.assertTrue(((vUpd2) == null ? (sPair.getValue()) == null : (vUpd2).equals(sPair.getValue())));
		TestContext.assertTrue(bShared.containsEntry(sk1, vUpd2));
		sit.remove();
		TestContext.assertFalse(bShared.containsKey(sk1));
		bShared.put(sk1, v1);
		final FastLongObjectMap.EntryIterator uit = uEs.iterator();
		int unmodReject = 0;
		try { uEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uEs.clear(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { ((FastLongObjectMap.Entry) uit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		final FastLongObjectMap.Entry uPair = uit.next();
		TestContext.assertTrue(((backing.get(uPair.getKey())) == null ? (uPair.getValue()) == null : (backing.get(uPair.getKey())).equals(uPair.getValue())));
		try { uPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		TestContext.assertEquals(6, unmodReject);
		final FastLongObjectMap.EntryIterator suit = suEs.iterator();
		int sUnmodReject = 0;
		try { suEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suEs.clear(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { ((FastLongObjectMap.Entry) suit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		final FastLongObjectMap.Entry suPair = suit.next();
		TestContext.assertTrue(((bShared.get(suPair.getKey())) == null ? (suPair.getValue()) == null : (bShared.get(suPair.getKey())).equals(suPair.getValue())));
		try { suPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		TestContext.assertEquals(6, sUnmodReject);
		final FastLongObjectMap copiedFromUnmod = new FastLongObjectMap();
		TestContext.assertTrue(copiedFromUnmod.putAll(bUnmod));
		TestContext.assertTrue(copiedFromUnmod.equals(backing));
		final FastLongObjectMap copiedFromShared = new FastLongObjectMap();
		TestContext.assertTrue(copiedFromShared.putAll(bShared));
		TestContext.assertTrue(copiedFromShared.equals(backing));
		TestContext.assertFalse(backing.putAll(bUnmod));
		TestContext.assertFalse(backing.putAll(bShared));
		TestContext.assertFalse(bShared.putAll(bSharedUnmod));
		try {
			final FastLongObjectMap clonedMap = (FastLongObjectMap) backing.clone();
			TestContext.assertTrue(clonedMap.unmodifiable() != bUnmod);
			TestContext.assertTrue(clonedMap.entrySet() != backing.entrySet());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkLongShortMapEntrySet() {
		final long k1 = Long.MIN_VALUE;
		final long k2 = 0x100000001L;
		final long k3 = 42L;
		final long kAbsent = 9999999999L;
		final short v1 = Short.MIN_VALUE;
		final short v2 = (short) 0;
		final short v3 = Short.MAX_VALUE;
		final short vUpd1 = (short) 123;
		final short vUpd2 = (short) 456;
		final short wrongVal = (short) 777;
		final FastLongShortMap empty = new FastLongShortMap();
		final FastLongShortMap.EntrySet emptyEs = empty.entrySet();
		TestContext.assertTrue(emptyEs == empty.entrySet());
		TestContext.assertTrue(emptyEs.isEmpty());
		TestContext.assertEquals(0, emptyEs.size());
		TestContext.assertFalse(emptyEs.contains(k1, v1));
		final FastLongShortMap.EntryIterator emptyIt = emptyEs.iterator();
		TestContext.assertFalse(emptyIt.hasNext());
		TestContext.assertFalse(empty.entryIterator().hasNext());
		boolean noMoreEmpty = false;
		try { emptyIt.next(); } catch(final NoSuchElementException ex) { noMoreEmpty = true; }
		TestContext.assertTrue(noMoreEmpty);
		final FastLongShortMap.Entry uninitEntry = (FastLongShortMap.Entry) emptyIt;
		TestContext.assertTrue(uninitEntry.equals(uninitEntry));
		TestContext.assertFalse(uninitEntry.equals(null));
		uninitEntry.hashCode();
		TestContext.assertNotNull(uninitEntry.toString());
		int badBeforeNext = 0;
		try { uninitEntry.getKey(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.getValue(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { uninitEntry.setValue(v1); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		try { emptyIt.remove(); } catch(final IllegalStateException ex) { ++badBeforeNext; }
		TestContext.assertEquals(4, badBeforeNext);
		empty.put(k1, v1);
		TestContext.assertTrue(empty.removeKey(k1));
		final FastLongShortMap.EntryIterator tombIt = empty.entryIterator();
		TestContext.assertFalse(tombIt.hasNext());
		boolean noMoreTomb = false;
		try { tombIt.next(); } catch(final NoSuchElementException ex) { noMoreTomb = true; }
		TestContext.assertTrue(noMoreTomb);
		final FastLongShortMap sharedEmpty = (FastLongShortMap) empty.shared();
		TestContext.assertTrue(sharedEmpty.entrySet() == sharedEmpty.entrySet());
		TestContext.assertFalse(sharedEmpty.entrySet().iterator().hasNext());
		TestContext.assertFalse(sharedEmpty.entryIterator().hasNext());
		final FastLongShortMap map = new FastLongShortMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastLongShortMap.EntrySet es = map.entrySet();
		TestContext.assertTrue(es == map.entrySet());
		TestContext.assertEquals(3, es.size());
		TestContext.assertFalse(es.isEmpty());
		TestContext.assertTrue(map.containsEntry(k1, v1));
		TestContext.assertTrue(map.containsEntry(k2, v2));
		TestContext.assertTrue(map.containsEntry(k3, v3));
		TestContext.assertFalse(map.containsEntry(k1, wrongVal));
		TestContext.assertFalse(map.containsEntry(kAbsent, v1));
		TestContext.assertFalse(map.containsEntry(kAbsent, v2));
		TestContext.assertTrue(es.contains(k1, v1));
		TestContext.assertTrue(es.contains(k2, v2));
		TestContext.assertFalse(es.contains(k1, wrongVal));
		TestContext.assertFalse(es.contains(kAbsent, v1));
		final FastLongShortMap unmod = (FastLongShortMap) map.unmodifiable();
		final FastLongShortMap shared = (FastLongShortMap) map.shared();
		final FastLongShortMap sharedUnmod = (FastLongShortMap) shared.unmodifiable();
		TestContext.assertTrue(unmod == map.unmodifiable());
		TestContext.assertTrue(sharedUnmod == shared.unmodifiable());
		TestContext.assertTrue(unmod.entrySet() == unmod.entrySet());
		TestContext.assertTrue(shared.entrySet() == shared.entrySet());
		TestContext.assertTrue(sharedUnmod.entrySet() == sharedUnmod.entrySet());
		TestContext.assertTrue(es.equals(es));
		TestContext.assertFalse(es.equals(null));
		TestContext.assertTrue(es.equals(unmod.entrySet()));
		TestContext.assertTrue(unmod.entrySet().equals(es));
		TestContext.assertTrue(es.equals(shared.entrySet()));
		TestContext.assertTrue(shared.entrySet().equals(es));
		TestContext.assertTrue(sharedUnmod.entrySet().equals(es));
		TestContext.assertEquals(map.hashCode(), es.hashCode());
		TestContext.assertEquals(map.hashCode(), unmod.entrySet().hashCode());
		TestContext.assertEquals(map.hashCode(), shared.entrySet().hashCode());
		TestContext.assertEquals(map.toString(), es.toString());
		TestContext.assertEquals(map.toString(), unmod.entrySet().toString());
		TestContext.assertTrue(unmod.containsEntry(k1, v1));
		TestContext.assertFalse(unmod.containsEntry(k1, wrongVal));
		TestContext.assertTrue(shared.containsEntry(k2, v2));
		TestContext.assertFalse(shared.containsEntry(kAbsent, v2));
		TestContext.assertTrue(sharedUnmod.containsEntry(k3, v3));
		final FastLongShortMap.EntryIterator scan = es.iterator();
		FastLongShortMap.Entry firstFlyweight = null;
		int count = 0;
		while(scan.hasNext()) {
			final FastLongShortMap.Entry entry = scan.next();
			if(firstFlyweight == null) {
				firstFlyweight = entry;
			}
			else {
				TestContext.assertTrue(firstFlyweight == entry);
			}
			TestContext.assertTrue(entry.equals(entry));
			entry.hashCode();
			TestContext.assertEquals(entry.getKey() + "=" + entry.getValue(), entry.toString());
			TestContext.assertTrue(map.containsEntry(entry.getKey(), entry.getValue()));
			++count;
		}
		TestContext.assertEquals(3, count);
		final FastLongShortMap.EntryIterator it = map.entryIterator();
		TestContext.assertTrue(it.hasNext());
		final FastLongShortMap.Entry pair = it.next();
		final long curKey = pair.getKey();
		map.put(curKey, vUpd1);
		TestContext.assertTrue((pair.getValue()) == (vUpd1));
		map.ensureCapacity(128);
		final short prevVal = pair.setValue(vUpd2);
		TestContext.assertTrue((prevVal) == (vUpd1));
		TestContext.assertTrue((pair.getValue()) == (vUpd2));
		TestContext.assertTrue(map.containsEntry(curKey, vUpd2));
		it.next();
		final long remKey = pair.getKey();
		map.ensureCapacity(256);
		it.remove();
		TestContext.assertFalse(map.containsKey(remKey));
		TestContext.assertEquals(2, map.size());
		boolean doubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { doubleRem = true; }
		TestContext.assertTrue(doubleRem);
		TestContext.assertEquals(remKey, pair.getKey());
		final short detachedPrev = pair.setValue(v1);
		TestContext.assertFalse(map.containsKey(remKey));
		it.next();
		final long extKey = pair.getKey();
		final short extOrig = pair.getValue();
		TestContext.assertTrue(map.removeKey(extKey));
		TestContext.assertEquals(1, map.size());
		final short extCur = pair.getValue();
		TestContext.assertTrue((extCur) == (extOrig));
		final short extDetPrev = pair.setValue(vUpd1);
		TestContext.assertTrue((extDetPrev) == (extOrig));
		TestContext.assertFalse(map.containsKey(extKey));
		it.remove();
		TestContext.assertEquals(1, map.size());
		boolean extDoubleRem = false;
		try { it.remove(); } catch(final IllegalStateException ex) { extDoubleRem = true; }
		TestContext.assertTrue(extDoubleRem);
		TestContext.assertFalse(es.remove(curKey, wrongVal));
		TestContext.assertEquals(1, es.size());
		TestContext.assertTrue(es.remove(curKey, vUpd2));
		TestContext.assertTrue(es.isEmpty());
		TestContext.assertEquals(0, map.size());
		map.put(k1, v1);
		TestContext.assertEquals(1, map.size());
		es.clear();
		TestContext.assertEquals(0, map.size());
		TestContext.assertTrue(es.isEmpty());
		final FastLongShortMap backing = new FastLongShortMap();
		backing.put(k1, v1);
		backing.put(k2, v2);
		backing.put(k3, v3);
		final FastLongShortMap bUnmod = (FastLongShortMap) backing.unmodifiable();
		final FastLongShortMap bShared = (FastLongShortMap) backing.shared();
		final FastLongShortMap bSharedUnmod = (FastLongShortMap) bShared.unmodifiable();
		final FastLongShortMap.EntrySet uEs = bUnmod.entrySet();
		final FastLongShortMap.EntrySet sEs = bShared.entrySet();
		final FastLongShortMap.EntrySet suEs = bSharedUnmod.entrySet();
		TestContext.assertTrue(uEs == bUnmod.entrySet());
		TestContext.assertTrue(sEs == bShared.entrySet());
		TestContext.assertTrue(suEs == bSharedUnmod.entrySet());
		for(int pass = 0; pass < 2; ++pass) {
			StackContext.enter();
			try {
				int scCount = 0;
				final FastLongShortMap.EntryIterator pIt = backing.entrySet().iterator();
				while(pIt.hasNext()) { final FastLongShortMap.Entry pE = pIt.next(); TestContext.assertTrue(backing.containsEntry(pE.getKey(), pE.getValue())); ++scCount; }
				TestContext.assertEquals(3, scCount);
				int scShort = 0;
				final FastLongShortMap.EntryIterator pShort = backing.entryIterator();
				while(pShort.hasNext()) { pShort.next(); ++scShort; }
				TestContext.assertEquals(3, scShort);
				int uCount = 0;
				final FastLongShortMap.EntryIterator puIt = uEs.iterator();
				while(puIt.hasNext()) { puIt.next(); ++uCount; }
				TestContext.assertEquals(3, uCount);
				int sCount = 0;
				final FastLongShortMap.EntryIterator psIt = sEs.iterator();
				while(psIt.hasNext()) { psIt.next(); ++sCount; }
				TestContext.assertEquals(3, sCount);
				int suCount = 0;
				final FastLongShortMap.EntryIterator psuIt = bSharedUnmod.entryIterator();
				while(psuIt.hasNext()) { psuIt.next(); ++suCount; }
				TestContext.assertEquals(3, suCount);
			}
			finally {
				StackContext.exit();
			}
		}
		final FastLongShortMap.EntryIterator sit = sEs.iterator();
		final FastLongShortMap.Entry sPair = sit.next();
		final long sk1 = sPair.getKey();
		bShared.put(sk1, vUpd1);
		bShared.ensureCapacity(128);
		sPair.setValue(vUpd2);
		TestContext.assertTrue((sPair.getValue()) == (vUpd2));
		TestContext.assertTrue(bShared.containsEntry(sk1, vUpd2));
		sit.remove();
		TestContext.assertFalse(bShared.containsKey(sk1));
		bShared.put(sk1, v1);
		final FastLongShortMap.EntryIterator uit = uEs.iterator();
		int unmodReject = 0;
		try { uEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uEs.clear(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { ((FastLongShortMap.Entry) uit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		final FastLongShortMap.Entry uPair = uit.next();
		TestContext.assertTrue((uPair.getValue()) == (backing.get(uPair.getKey())));
		try { uPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		try { uit.remove(); } catch(final UnsupportedOperationException ex) { ++unmodReject; }
		TestContext.assertEquals(6, unmodReject);
		final FastLongShortMap.EntryIterator suit = suEs.iterator();
		int sUnmodReject = 0;
		try { suEs.remove(k1, v1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suEs.clear(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { ((FastLongShortMap.Entry) suit).setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		final FastLongShortMap.Entry suPair = suit.next();
		TestContext.assertTrue((suPair.getValue()) == (bShared.get(suPair.getKey())));
		try { suPair.setValue(vUpd1); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		try { suit.remove(); } catch(final UnsupportedOperationException ex) { ++sUnmodReject; }
		TestContext.assertEquals(6, sUnmodReject);
		final FastLongShortMap copiedFromUnmod = new FastLongShortMap();
		TestContext.assertTrue(copiedFromUnmod.putAll(bUnmod));
		TestContext.assertTrue(copiedFromUnmod.equals(backing));
		final FastLongShortMap copiedFromShared = new FastLongShortMap();
		TestContext.assertTrue(copiedFromShared.putAll(bShared));
		TestContext.assertTrue(copiedFromShared.equals(backing));
		TestContext.assertFalse(backing.putAll(bUnmod));
		TestContext.assertFalse(backing.putAll(bShared));
		TestContext.assertFalse(bShared.putAll(bSharedUnmod));
		try {
			final FastLongShortMap clonedMap = (FastLongShortMap) backing.clone();
			TestContext.assertTrue(clonedMap.unmodifiable() != bUnmod);
			TestContext.assertTrue(clonedMap.entrySet() != backing.entrySet());
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkConcurrentMapWrites() throws InterruptedException {
		final FastIntIntMap sharedInt = (FastIntIntMap) new FastIntIntMap().shared();
		final FastLongLongMap sharedLong = (FastLongLongMap) new FastLongLongMap().shared();
		final FastIntObjectMap sharedIntObj = (FastIntObjectMap) new FastIntObjectMap().shared();
		final FastLongObjectMap sharedLongObj = (FastLongObjectMap) new FastLongObjectMap().shared();
		final Thread first = new Thread(new Runnable() {
			public void run() {
				for(int i = 0; i < 500; ++i) {
					sharedInt.put(i, i * 3);
					sharedLong.put(0x100000000L + i, i * 5L);
					sharedIntObj.put(i, "i" + i);
					sharedLongObj.put(0x100000000L + i, "l" + i);
				}
			}
		});
		final Thread second = new Thread(new Runnable() {
			public void run() {
				for(int i = 500; i < 1000; ++i) {
					sharedInt.put(i, i * 3);
					sharedLong.put(0x100000000L + i, i * 5L);
					sharedIntObj.put(i, "i" + i);
					sharedLongObj.put(0x100000000L + i, "l" + i);
				}
			}
		});
		final FastIntObjectMap unmodIntObj = (FastIntObjectMap) sharedIntObj.unmodifiable();
		final FastLongObjectMap unmodLongObj = (FastLongObjectMap) sharedLongObj.unmodifiable();
		final FastIntIntMap unmodInt = (FastIntIntMap) sharedInt.unmodifiable();
		final FastLongLongMap unmodLong = (FastLongLongMap) sharedLong.unmodifiable();
		final Thread reader = new Thread(new Runnable() {
			public void run() {
				for(int i = 0; i < 200; ++i) {
					sharedInt.get(i, -1);
					sharedLong.containsKey(0x100000000L + i);
					unmodIntObj.size();
					unmodLongObj.get(0x100000000L + i);
					if((i & 15) == 0) {
						StackContext.enter();
						try {
							final FastIntIntMap.EntryIterator e1 = sharedInt.entrySet().iterator();
							while(e1.hasNext()) {
								final FastIntIntMap.Entry p1 = e1.next();
								TestContext.assertEquals(p1.getKey() * 3, p1.getValue());
							}
							final FastLongLongMap.EntryIterator e2 = unmodLong.entryIterator();
							while(e2.hasNext()) {
								final FastLongLongMap.Entry p2 = e2.next();
								TestContext.assertEquals((p2.getKey() - 0x100000000L) * 5L, p2.getValue());
							}
							final FastIntObjectMap.EntryIterator e3 = unmodIntObj.entrySet().iterator();
							while(e3.hasNext()) {
								final FastIntObjectMap.Entry p3 = e3.next();
								TestContext.assertEquals("i" + p3.getKey(), p3.getValue());
							}
							final FastLongObjectMap.EntryIterator e4 = sharedLongObj.entryIterator();
							while(e4.hasNext()) {
								final FastLongObjectMap.Entry p4 = e4.next();
								TestContext.assertEquals("l" + (p4.getKey() - 0x100000000L), p4.getValue());
							}
						}
						finally {
							StackContext.exit();
						}
					}
				}
			}
		});
		first.start();
		second.start();
		reader.start();
		first.join();
		second.join();
		reader.join();
		TestContext.assertEquals(1000, sharedInt.size());
		TestContext.assertEquals(1000, sharedLong.size());
		TestContext.assertEquals(1000, sharedIntObj.size());
		TestContext.assertEquals(1000, sharedLongObj.size());
		for(int i = 0; i < 1000; ++i) {
			TestContext.assertEquals(i * 3, sharedInt.get(i));
			TestContext.assertEquals(i * 5L, sharedLong.get(0x100000000L + i));
			TestContext.assertEquals("i" + i, (String) sharedIntObj.get(i));
			TestContext.assertEquals("l" + i, (String) sharedLongObj.get(0x100000000L + i));
			TestContext.assertTrue(unmodInt.containsEntry(i, i * 3));
			TestContext.assertTrue(unmodLong.containsEntry(0x100000000L + i, i * 5L));
			TestContext.assertTrue(unmodIntObj.containsEntry(i, "i" + i));
			TestContext.assertTrue(unmodLongObj.containsEntry(0x100000000L + i, "l" + i));
		}
		int finalCount = 0;
		final FastIntObjectMap.EntryIterator finIt = unmodIntObj.entrySet().iterator();
		while(finIt.hasNext()) {
			final FastIntObjectMap.Entry finPair = finIt.next();
			TestContext.assertEquals("i" + finPair.getKey(), finPair.getValue());
			++finalCount;
		}
		TestContext.assertEquals(1000, finalCount);
		int shortCount = 0;
		final FastIntObjectMap.EntryIterator shortIt = unmodIntObj.entryIterator();
		while(shortIt.hasNext()) {
			final FastIntObjectMap.Entry shortPair = shortIt.next();
			TestContext.assertEquals("i" + shortPair.getKey(), shortPair.getValue());
			++shortCount;
		}
		TestContext.assertEquals(1000, shortCount);
	}
	private void checkIntBooleanMapKeySet() {
		final int k1 = Integer.MIN_VALUE;
		final int k2 = 0;
		final int k3 = 42;
		final int k4 = Integer.MAX_VALUE;
		final int kAbsent = 9999;
		final boolean v1 = true;
		final boolean v2 = false;
		final boolean v3 = true;
		final boolean v4 = false;
		final FastIntBooleanMap sPre = (FastIntBooleanMap) new FastIntBooleanMap().shared();
		sPre.put(k1, v1);
		sPre.put(k2, v2);
		TestContext.assertFalse(sPre.removeAllKeys((FastIntSet) null));
		TestContext.assertFalse(sPre.retainAllKeys((FastIntSet) null));
		TestContext.assertEquals(2, sPre.size());
		final FastIntBooleanMap empty = new FastIntBooleanMap();
		final FastIntSet emptyKs = empty.keySet();
		TestContext.assertTrue(emptyKs == empty.keySet());
		TestContext.assertTrue(emptyKs.isEmpty());
		TestContext.assertEquals(0, emptyKs.size());
		TestContext.assertFalse(emptyKs.contains(k1));
		TestContext.assertEquals(0, emptyKs.toArray().length);
		TestContext.assertFalse(emptyKs.iterator().hasNext());
		TestContext.assertEquals(0, emptyKs.hashCode());
		TestContext.assertEquals("[]", emptyKs.toString());
		TestContext.assertTrue(emptyKs.containsAll((int[]) null));
		TestContext.assertTrue(emptyKs.containsAll(new int[0]));
		TestContext.assertTrue(emptyKs.containsAll((FastIntSet) null));
		TestContext.assertTrue(emptyKs.containsAll(new FastIntSet()));
		TestContext.assertFalse(emptyKs.containsAll(new int[] { k1 }));
		TestContext.assertFalse(emptyKs.containsAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertTrue(emptyKs.equals(new FastIntSet()));
		TestContext.assertFalse(emptyKs.remove(k1));
		TestContext.assertFalse(emptyKs.removeElement(k1));
		TestContext.assertFalse(emptyKs.removeAll(new int[] { k1 }));
		TestContext.assertFalse(emptyKs.removeAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertFalse(emptyKs.retainAll(new FastIntSet(new int[] { k1 })));
		final FastIntBooleanMap map = new FastIntBooleanMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastIntSet ks = map.keySet();
		final FastIntBooleanMap u = (FastIntBooleanMap) map.unmodifiable();
		final FastIntBooleanMap s = (FastIntBooleanMap) map.shared();
		final FastIntBooleanMap su = (FastIntBooleanMap) s.unmodifiable();
		final FastIntSet uks = u.keySet();
		final FastIntSet sks = s.keySet();
		final FastIntSet suks = su.keySet();
		TestContext.assertTrue(ks == map.keySet());
		TestContext.assertTrue(uks == u.keySet());
		TestContext.assertTrue(uks == (FastIntSet) ks.unmodifiable());
		TestContext.assertTrue(sks == s.keySet());
		TestContext.assertTrue(suks == su.keySet());
		TestContext.assertTrue(suks == (FastIntSet) sks.unmodifiable());
		map.put(k4, v4);
		TestContext.assertEquals(4, ks.size());
		TestContext.assertEquals(4, uks.size());
		TestContext.assertEquals(4, sks.size());
		TestContext.assertEquals(4, suks.size());
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(uks.contains(k4));
		TestContext.assertTrue(sks.contains(k4));
		TestContext.assertTrue(suks.contains(k4));
		TestContext.assertFalse(ks.contains(kAbsent));
		TestContext.assertTrue(ks.containsAll(new int[] { k1, k2, k3, k4 }));
		TestContext.assertFalse(ks.containsAll(new int[] { k1, kAbsent }));
		TestContext.assertTrue(ks.containsAll(ks));
		TestContext.assertTrue(ks.containsAll(uks));
		TestContext.assertFalse(ks.containsAll(new FastIntSet(new int[] { k1, kAbsent })));
		TestContext.assertEquals(4, ks.toArray().length);
		final FastIntSet detached = new FastIntSet(ks);
		TestContext.assertEquals(4, detached.size());
		TestContext.assertTrue(ks.equals(ks));
		TestContext.assertFalse(ks.equals(null));
		TestContext.assertFalse(ks.equals("x"));
		TestContext.assertFalse(ks.equals(new FastIntSet(new int[] { k1 })));
		TestContext.assertTrue(ks.equals(detached));
		TestContext.assertTrue(detached.equals(ks));
		TestContext.assertTrue(uks.equals(detached));
		TestContext.assertTrue(detached.equals(uks));
		TestContext.assertTrue(sks.equals(detached));
		TestContext.assertTrue(detached.equals(sks));
		TestContext.assertTrue(suks.equals(detached));
		TestContext.assertTrue(detached.equals(suks));
		TestContext.assertEquals(detached.hashCode(), ks.hashCode());
		TestContext.assertEquals(detached.hashCode(), uks.hashCode());
		TestContext.assertEquals(detached.hashCode(), sks.hashCode());
		TestContext.assertEquals(detached.hashCode(), suks.hashCode());
		TestContext.assertTrue(ks.toString().indexOf('[') == 0);
		TestContext.assertEquals(ks.toString(), uks.toString());
		TestContext.assertEquals(ks.toString(), sks.toString());
		TestContext.assertEquals(ks.toString(), suks.toString());
		final FastIntSet interop = new FastIntSet();
		TestContext.assertTrue(interop.addAll(ks));
		TestContext.assertEquals(4, interop.size());
		TestContext.assertTrue(interop.containsAll(ks));
		interop.add(kAbsent);
		TestContext.assertTrue(interop.retainAll(ks));
		TestContext.assertFalse(interop.contains(kAbsent));
		TestContext.assertTrue(interop.removeAll(ks));
		TestContext.assertTrue(interop.isEmpty());
		TestContext.assertTrue(ks.remove(k4));
		TestContext.assertFalse(ks.remove(k4));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertEquals(3, uks.size());
		TestContext.assertTrue(ks.removeElement(k3));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertEquals(2, sks.size());
		map.put(k3, v3);
		map.put(k4, v4);
		final FastIntIterator ksIt = (FastIntIterator) ks.iterator();
		TestContext.assertTrue(ksIt.hasNext());
		final int itRemKey = ksIt.next();
		ksIt.remove();
		TestContext.assertFalse(map.containsKey(itRemKey));
		TestContext.assertEquals(3, map.size());
		boolean ksDoubleRem = false;
		try { ksIt.remove(); } catch(final IllegalStateException ex) { ksDoubleRem = true; }
		TestContext.assertTrue(ksDoubleRem);
		map.put(itRemKey, v1);
		TestContext.assertTrue(ks.removeAll(new int[] { k4 }));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertTrue(ks.removeAll(new FastIntSet(new int[] { k3 })));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertTrue(ks.retainAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		ks.clear();
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue(uks.isEmpty());
		map.put(k1, v1);
		ks.reset();
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		TestContext.assertTrue(sks.remove(k3));
		TestContext.assertFalse(s.containsKey(k3));
		TestContext.assertTrue(sks.removeElement(k2));
		TestContext.assertFalse(s.containsKey(k2));
		s.put(k2, v2);
		s.put(k3, v3);
		final FastIntIterator sksIt = (FastIntIterator) sks.iterator();
		final int sItRemKey = sksIt.next();
		sksIt.remove();
		TestContext.assertFalse(s.containsKey(sItRemKey));
		TestContext.assertEquals(2, s.size());
		s.put(sItRemKey, v1);
		TestContext.assertTrue(sks.removeAll(new int[] { k3 }));
		TestContext.assertTrue(sks.removeAll(new FastIntSet(new int[] { k2 })));
		s.put(k2, v2);
		TestContext.assertTrue(sks.retainAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertEquals(1, s.size());
		sks.clear();
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		sks.reset();
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertFalse(map.retainAllKeys(ks));
		TestContext.assertFalse(ks.retainAll(ks));
		TestContext.assertFalse(map.retainAllKeys(uks));
		TestContext.assertFalse(s.retainAllKeys(sks));
		TestContext.assertFalse(sks.retainAll(sks));
		TestContext.assertFalse(s.retainAllKeys(suks));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue(map.removeAllKeys(ks));
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertFalse(map.removeAllKeys(ks));
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(ks.removeAll(ks));
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(map.removeAllKeys(uks));
		TestContext.assertTrue(map.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(sks));
		TestContext.assertTrue(s.isEmpty());
		TestContext.assertFalse(s.removeAllKeys(sks));
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(sks.removeAll(sks));
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(suks));
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		int ksRej = 0;
		try { ks.add(k3); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.shared(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		TestContext.assertEquals(6, ksRej);
		int sksRej = 0;
		try { sks.add(k3); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.shared(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		TestContext.assertEquals(6, sksRej);
		int uksRej = 0;
		try { uks.add(k3); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.remove(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(new int[] { k1 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.clear(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.reset(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.shared(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		final FastIntIterator uksIt = (FastIntIterator) uks.iterator();
		uksIt.next();
		try { uksIt.remove(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		TestContext.assertEquals(14, uksRej);
		int suksRej = 0;
		try { suks.add(k3); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.remove(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(new int[] { k1 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.clear(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.reset(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.shared(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		final FastIntIterator suksIt = (FastIntIterator) suks.iterator();
		suksIt.next();
		try { suksIt.remove(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		TestContext.assertEquals(14, suksRej);
		TestContext.assertEquals(2, map.size());
		try {
			final FastIntBooleanMap clonedMap = (FastIntBooleanMap) map.clone();
			TestContext.assertTrue(clonedMap.keySet() != ks);
			final FastIntSet clonedKs = (FastIntSet) ks.clone();
			final FastIntSet clonedUks = (FastIntSet) uks.clone();
			TestContext.assertTrue(clonedKs.equals(ks));
			TestContext.assertTrue(clonedUks.equals(uks));
			TestContext.assertTrue(clonedKs.add(kAbsent));
			TestContext.assertTrue(clonedUks.add(kAbsent));
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkIntByteMapKeySet() {
		final int k1 = Integer.MIN_VALUE;
		final int k2 = 0;
		final int k3 = 42;
		final int k4 = Integer.MAX_VALUE;
		final int kAbsent = 9999;
		final byte v1 = (byte) -1;
		final byte v2 = (byte) 0;
		final byte v3 = (byte) 42;
		final byte v4 = (byte) 127;
		final FastIntByteMap sPre = (FastIntByteMap) new FastIntByteMap().shared();
		sPre.put(k1, v1);
		sPre.put(k2, v2);
		TestContext.assertFalse(sPre.removeAllKeys((FastIntSet) null));
		TestContext.assertFalse(sPre.retainAllKeys((FastIntSet) null));
		TestContext.assertEquals(2, sPre.size());
		final FastIntByteMap empty = new FastIntByteMap();
		final FastIntSet emptyKs = empty.keySet();
		TestContext.assertTrue(emptyKs == empty.keySet());
		TestContext.assertTrue(emptyKs.isEmpty());
		TestContext.assertEquals(0, emptyKs.size());
		TestContext.assertFalse(emptyKs.contains(k1));
		TestContext.assertEquals(0, emptyKs.toArray().length);
		TestContext.assertFalse(emptyKs.iterator().hasNext());
		TestContext.assertEquals(0, emptyKs.hashCode());
		TestContext.assertEquals("[]", emptyKs.toString());
		TestContext.assertTrue(emptyKs.containsAll((int[]) null));
		TestContext.assertTrue(emptyKs.containsAll(new int[0]));
		TestContext.assertTrue(emptyKs.containsAll((FastIntSet) null));
		TestContext.assertTrue(emptyKs.containsAll(new FastIntSet()));
		TestContext.assertFalse(emptyKs.containsAll(new int[] { k1 }));
		TestContext.assertFalse(emptyKs.containsAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertTrue(emptyKs.equals(new FastIntSet()));
		TestContext.assertFalse(emptyKs.remove(k1));
		TestContext.assertFalse(emptyKs.removeElement(k1));
		TestContext.assertFalse(emptyKs.removeAll(new int[] { k1 }));
		TestContext.assertFalse(emptyKs.removeAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertFalse(emptyKs.retainAll(new FastIntSet(new int[] { k1 })));
		final FastIntByteMap map = new FastIntByteMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastIntSet ks = map.keySet();
		final FastIntByteMap u = (FastIntByteMap) map.unmodifiable();
		final FastIntByteMap s = (FastIntByteMap) map.shared();
		final FastIntByteMap su = (FastIntByteMap) s.unmodifiable();
		final FastIntSet uks = u.keySet();
		final FastIntSet sks = s.keySet();
		final FastIntSet suks = su.keySet();
		TestContext.assertTrue(ks == map.keySet());
		TestContext.assertTrue(uks == u.keySet());
		TestContext.assertTrue(uks == (FastIntSet) ks.unmodifiable());
		TestContext.assertTrue(sks == s.keySet());
		TestContext.assertTrue(suks == su.keySet());
		TestContext.assertTrue(suks == (FastIntSet) sks.unmodifiable());
		map.put(k4, v4);
		TestContext.assertEquals(4, ks.size());
		TestContext.assertEquals(4, uks.size());
		TestContext.assertEquals(4, sks.size());
		TestContext.assertEquals(4, suks.size());
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(uks.contains(k4));
		TestContext.assertTrue(sks.contains(k4));
		TestContext.assertTrue(suks.contains(k4));
		TestContext.assertFalse(ks.contains(kAbsent));
		TestContext.assertTrue(ks.containsAll(new int[] { k1, k2, k3, k4 }));
		TestContext.assertFalse(ks.containsAll(new int[] { k1, kAbsent }));
		TestContext.assertTrue(ks.containsAll(ks));
		TestContext.assertTrue(ks.containsAll(uks));
		TestContext.assertFalse(ks.containsAll(new FastIntSet(new int[] { k1, kAbsent })));
		TestContext.assertEquals(4, ks.toArray().length);
		final FastIntSet detached = new FastIntSet(ks);
		TestContext.assertEquals(4, detached.size());
		TestContext.assertTrue(ks.equals(ks));
		TestContext.assertFalse(ks.equals(null));
		TestContext.assertFalse(ks.equals("x"));
		TestContext.assertFalse(ks.equals(new FastIntSet(new int[] { k1 })));
		TestContext.assertTrue(ks.equals(detached));
		TestContext.assertTrue(detached.equals(ks));
		TestContext.assertTrue(uks.equals(detached));
		TestContext.assertTrue(detached.equals(uks));
		TestContext.assertTrue(sks.equals(detached));
		TestContext.assertTrue(detached.equals(sks));
		TestContext.assertTrue(suks.equals(detached));
		TestContext.assertTrue(detached.equals(suks));
		TestContext.assertEquals(detached.hashCode(), ks.hashCode());
		TestContext.assertEquals(detached.hashCode(), uks.hashCode());
		TestContext.assertEquals(detached.hashCode(), sks.hashCode());
		TestContext.assertEquals(detached.hashCode(), suks.hashCode());
		TestContext.assertTrue(ks.toString().indexOf('[') == 0);
		TestContext.assertEquals(ks.toString(), uks.toString());
		TestContext.assertEquals(ks.toString(), sks.toString());
		TestContext.assertEquals(ks.toString(), suks.toString());
		final FastIntSet interop = new FastIntSet();
		TestContext.assertTrue(interop.addAll(ks));
		TestContext.assertEquals(4, interop.size());
		TestContext.assertTrue(interop.containsAll(ks));
		interop.add(kAbsent);
		TestContext.assertTrue(interop.retainAll(ks));
		TestContext.assertFalse(interop.contains(kAbsent));
		TestContext.assertTrue(interop.removeAll(ks));
		TestContext.assertTrue(interop.isEmpty());
		TestContext.assertTrue(ks.remove(k4));
		TestContext.assertFalse(ks.remove(k4));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertEquals(3, uks.size());
		TestContext.assertTrue(ks.removeElement(k3));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertEquals(2, sks.size());
		map.put(k3, v3);
		map.put(k4, v4);
		final FastIntIterator ksIt = (FastIntIterator) ks.iterator();
		TestContext.assertTrue(ksIt.hasNext());
		final int itRemKey = ksIt.next();
		ksIt.remove();
		TestContext.assertFalse(map.containsKey(itRemKey));
		TestContext.assertEquals(3, map.size());
		boolean ksDoubleRem = false;
		try { ksIt.remove(); } catch(final IllegalStateException ex) { ksDoubleRem = true; }
		TestContext.assertTrue(ksDoubleRem);
		map.put(itRemKey, v1);
		TestContext.assertTrue(ks.removeAll(new int[] { k4 }));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertTrue(ks.removeAll(new FastIntSet(new int[] { k3 })));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertTrue(ks.retainAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		ks.clear();
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue(uks.isEmpty());
		map.put(k1, v1);
		ks.reset();
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		TestContext.assertTrue(sks.remove(k3));
		TestContext.assertFalse(s.containsKey(k3));
		TestContext.assertTrue(sks.removeElement(k2));
		TestContext.assertFalse(s.containsKey(k2));
		s.put(k2, v2);
		s.put(k3, v3);
		final FastIntIterator sksIt = (FastIntIterator) sks.iterator();
		final int sItRemKey = sksIt.next();
		sksIt.remove();
		TestContext.assertFalse(s.containsKey(sItRemKey));
		TestContext.assertEquals(2, s.size());
		s.put(sItRemKey, v1);
		TestContext.assertTrue(sks.removeAll(new int[] { k3 }));
		TestContext.assertTrue(sks.removeAll(new FastIntSet(new int[] { k2 })));
		s.put(k2, v2);
		TestContext.assertTrue(sks.retainAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertEquals(1, s.size());
		sks.clear();
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		sks.reset();
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertFalse(map.retainAllKeys(ks));
		TestContext.assertFalse(ks.retainAll(ks));
		TestContext.assertFalse(map.retainAllKeys(uks));
		TestContext.assertFalse(s.retainAllKeys(sks));
		TestContext.assertFalse(sks.retainAll(sks));
		TestContext.assertFalse(s.retainAllKeys(suks));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue(map.removeAllKeys(ks));
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertFalse(map.removeAllKeys(ks));
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(ks.removeAll(ks));
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(map.removeAllKeys(uks));
		TestContext.assertTrue(map.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(sks));
		TestContext.assertTrue(s.isEmpty());
		TestContext.assertFalse(s.removeAllKeys(sks));
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(sks.removeAll(sks));
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(suks));
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		int ksRej = 0;
		try { ks.add(k3); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.shared(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		TestContext.assertEquals(6, ksRej);
		int sksRej = 0;
		try { sks.add(k3); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.shared(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		TestContext.assertEquals(6, sksRej);
		int uksRej = 0;
		try { uks.add(k3); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.remove(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(new int[] { k1 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.clear(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.reset(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.shared(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		final FastIntIterator uksIt = (FastIntIterator) uks.iterator();
		uksIt.next();
		try { uksIt.remove(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		TestContext.assertEquals(14, uksRej);
		int suksRej = 0;
		try { suks.add(k3); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.remove(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(new int[] { k1 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.clear(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.reset(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.shared(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		final FastIntIterator suksIt = (FastIntIterator) suks.iterator();
		suksIt.next();
		try { suksIt.remove(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		TestContext.assertEquals(14, suksRej);
		TestContext.assertEquals(2, map.size());
		try {
			final FastIntByteMap clonedMap = (FastIntByteMap) map.clone();
			TestContext.assertTrue(clonedMap.keySet() != ks);
			final FastIntSet clonedKs = (FastIntSet) ks.clone();
			final FastIntSet clonedUks = (FastIntSet) uks.clone();
			TestContext.assertTrue(clonedKs.equals(ks));
			TestContext.assertTrue(clonedUks.equals(uks));
			TestContext.assertTrue(clonedKs.add(kAbsent));
			TestContext.assertTrue(clonedUks.add(kAbsent));
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkIntCharMapKeySet() {
		final int k1 = Integer.MIN_VALUE;
		final int k2 = 0;
		final int k3 = 42;
		final int k4 = Integer.MAX_VALUE;
		final int kAbsent = 9999;
		final char v1 = 'a';
		final char v2 = '\0';
		final char v3 = 'Z';
		final char v4 = (char) 0xFFFF;
		final FastIntCharMap sPre = (FastIntCharMap) new FastIntCharMap().shared();
		sPre.put(k1, v1);
		sPre.put(k2, v2);
		TestContext.assertFalse(sPre.removeAllKeys((FastIntSet) null));
		TestContext.assertFalse(sPre.retainAllKeys((FastIntSet) null));
		TestContext.assertEquals(2, sPre.size());
		final FastIntCharMap empty = new FastIntCharMap();
		final FastIntSet emptyKs = empty.keySet();
		TestContext.assertTrue(emptyKs == empty.keySet());
		TestContext.assertTrue(emptyKs.isEmpty());
		TestContext.assertEquals(0, emptyKs.size());
		TestContext.assertFalse(emptyKs.contains(k1));
		TestContext.assertEquals(0, emptyKs.toArray().length);
		TestContext.assertFalse(emptyKs.iterator().hasNext());
		TestContext.assertEquals(0, emptyKs.hashCode());
		TestContext.assertEquals("[]", emptyKs.toString());
		TestContext.assertTrue(emptyKs.containsAll((int[]) null));
		TestContext.assertTrue(emptyKs.containsAll(new int[0]));
		TestContext.assertTrue(emptyKs.containsAll((FastIntSet) null));
		TestContext.assertTrue(emptyKs.containsAll(new FastIntSet()));
		TestContext.assertFalse(emptyKs.containsAll(new int[] { k1 }));
		TestContext.assertFalse(emptyKs.containsAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertTrue(emptyKs.equals(new FastIntSet()));
		TestContext.assertFalse(emptyKs.remove(k1));
		TestContext.assertFalse(emptyKs.removeElement(k1));
		TestContext.assertFalse(emptyKs.removeAll(new int[] { k1 }));
		TestContext.assertFalse(emptyKs.removeAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertFalse(emptyKs.retainAll(new FastIntSet(new int[] { k1 })));
		final FastIntCharMap map = new FastIntCharMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastIntSet ks = map.keySet();
		final FastIntCharMap u = (FastIntCharMap) map.unmodifiable();
		final FastIntCharMap s = (FastIntCharMap) map.shared();
		final FastIntCharMap su = (FastIntCharMap) s.unmodifiable();
		final FastIntSet uks = u.keySet();
		final FastIntSet sks = s.keySet();
		final FastIntSet suks = su.keySet();
		TestContext.assertTrue(ks == map.keySet());
		TestContext.assertTrue(uks == u.keySet());
		TestContext.assertTrue(uks == (FastIntSet) ks.unmodifiable());
		TestContext.assertTrue(sks == s.keySet());
		TestContext.assertTrue(suks == su.keySet());
		TestContext.assertTrue(suks == (FastIntSet) sks.unmodifiable());
		map.put(k4, v4);
		TestContext.assertEquals(4, ks.size());
		TestContext.assertEquals(4, uks.size());
		TestContext.assertEquals(4, sks.size());
		TestContext.assertEquals(4, suks.size());
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(uks.contains(k4));
		TestContext.assertTrue(sks.contains(k4));
		TestContext.assertTrue(suks.contains(k4));
		TestContext.assertFalse(ks.contains(kAbsent));
		TestContext.assertTrue(ks.containsAll(new int[] { k1, k2, k3, k4 }));
		TestContext.assertFalse(ks.containsAll(new int[] { k1, kAbsent }));
		TestContext.assertTrue(ks.containsAll(ks));
		TestContext.assertTrue(ks.containsAll(uks));
		TestContext.assertFalse(ks.containsAll(new FastIntSet(new int[] { k1, kAbsent })));
		TestContext.assertEquals(4, ks.toArray().length);
		final FastIntSet detached = new FastIntSet(ks);
		TestContext.assertEquals(4, detached.size());
		TestContext.assertTrue(ks.equals(ks));
		TestContext.assertFalse(ks.equals(null));
		TestContext.assertFalse(ks.equals("x"));
		TestContext.assertFalse(ks.equals(new FastIntSet(new int[] { k1 })));
		TestContext.assertTrue(ks.equals(detached));
		TestContext.assertTrue(detached.equals(ks));
		TestContext.assertTrue(uks.equals(detached));
		TestContext.assertTrue(detached.equals(uks));
		TestContext.assertTrue(sks.equals(detached));
		TestContext.assertTrue(detached.equals(sks));
		TestContext.assertTrue(suks.equals(detached));
		TestContext.assertTrue(detached.equals(suks));
		TestContext.assertEquals(detached.hashCode(), ks.hashCode());
		TestContext.assertEquals(detached.hashCode(), uks.hashCode());
		TestContext.assertEquals(detached.hashCode(), sks.hashCode());
		TestContext.assertEquals(detached.hashCode(), suks.hashCode());
		TestContext.assertTrue(ks.toString().indexOf('[') == 0);
		TestContext.assertEquals(ks.toString(), uks.toString());
		TestContext.assertEquals(ks.toString(), sks.toString());
		TestContext.assertEquals(ks.toString(), suks.toString());
		final FastIntSet interop = new FastIntSet();
		TestContext.assertTrue(interop.addAll(ks));
		TestContext.assertEquals(4, interop.size());
		TestContext.assertTrue(interop.containsAll(ks));
		interop.add(kAbsent);
		TestContext.assertTrue(interop.retainAll(ks));
		TestContext.assertFalse(interop.contains(kAbsent));
		TestContext.assertTrue(interop.removeAll(ks));
		TestContext.assertTrue(interop.isEmpty());
		TestContext.assertTrue(ks.remove(k4));
		TestContext.assertFalse(ks.remove(k4));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertEquals(3, uks.size());
		TestContext.assertTrue(ks.removeElement(k3));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertEquals(2, sks.size());
		map.put(k3, v3);
		map.put(k4, v4);
		final FastIntIterator ksIt = (FastIntIterator) ks.iterator();
		TestContext.assertTrue(ksIt.hasNext());
		final int itRemKey = ksIt.next();
		ksIt.remove();
		TestContext.assertFalse(map.containsKey(itRemKey));
		TestContext.assertEquals(3, map.size());
		boolean ksDoubleRem = false;
		try { ksIt.remove(); } catch(final IllegalStateException ex) { ksDoubleRem = true; }
		TestContext.assertTrue(ksDoubleRem);
		map.put(itRemKey, v1);
		TestContext.assertTrue(ks.removeAll(new int[] { k4 }));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertTrue(ks.removeAll(new FastIntSet(new int[] { k3 })));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertTrue(ks.retainAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		ks.clear();
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue(uks.isEmpty());
		map.put(k1, v1);
		ks.reset();
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		TestContext.assertTrue(sks.remove(k3));
		TestContext.assertFalse(s.containsKey(k3));
		TestContext.assertTrue(sks.removeElement(k2));
		TestContext.assertFalse(s.containsKey(k2));
		s.put(k2, v2);
		s.put(k3, v3);
		final FastIntIterator sksIt = (FastIntIterator) sks.iterator();
		final int sItRemKey = sksIt.next();
		sksIt.remove();
		TestContext.assertFalse(s.containsKey(sItRemKey));
		TestContext.assertEquals(2, s.size());
		s.put(sItRemKey, v1);
		TestContext.assertTrue(sks.removeAll(new int[] { k3 }));
		TestContext.assertTrue(sks.removeAll(new FastIntSet(new int[] { k2 })));
		s.put(k2, v2);
		TestContext.assertTrue(sks.retainAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertEquals(1, s.size());
		sks.clear();
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		sks.reset();
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertFalse(map.retainAllKeys(ks));
		TestContext.assertFalse(ks.retainAll(ks));
		TestContext.assertFalse(map.retainAllKeys(uks));
		TestContext.assertFalse(s.retainAllKeys(sks));
		TestContext.assertFalse(sks.retainAll(sks));
		TestContext.assertFalse(s.retainAllKeys(suks));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue(map.removeAllKeys(ks));
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertFalse(map.removeAllKeys(ks));
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(ks.removeAll(ks));
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(map.removeAllKeys(uks));
		TestContext.assertTrue(map.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(sks));
		TestContext.assertTrue(s.isEmpty());
		TestContext.assertFalse(s.removeAllKeys(sks));
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(sks.removeAll(sks));
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(suks));
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		int ksRej = 0;
		try { ks.add(k3); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.shared(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		TestContext.assertEquals(6, ksRej);
		int sksRej = 0;
		try { sks.add(k3); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.shared(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		TestContext.assertEquals(6, sksRej);
		int uksRej = 0;
		try { uks.add(k3); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.remove(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(new int[] { k1 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.clear(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.reset(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.shared(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		final FastIntIterator uksIt = (FastIntIterator) uks.iterator();
		uksIt.next();
		try { uksIt.remove(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		TestContext.assertEquals(14, uksRej);
		int suksRej = 0;
		try { suks.add(k3); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.remove(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(new int[] { k1 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.clear(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.reset(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.shared(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		final FastIntIterator suksIt = (FastIntIterator) suks.iterator();
		suksIt.next();
		try { suksIt.remove(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		TestContext.assertEquals(14, suksRej);
		TestContext.assertEquals(2, map.size());
		try {
			final FastIntCharMap clonedMap = (FastIntCharMap) map.clone();
			TestContext.assertTrue(clonedMap.keySet() != ks);
			final FastIntSet clonedKs = (FastIntSet) ks.clone();
			final FastIntSet clonedUks = (FastIntSet) uks.clone();
			TestContext.assertTrue(clonedKs.equals(ks));
			TestContext.assertTrue(clonedUks.equals(uks));
			TestContext.assertTrue(clonedKs.add(kAbsent));
			TestContext.assertTrue(clonedUks.add(kAbsent));
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkIntDoubleMapKeySet() {
		final int k1 = Integer.MIN_VALUE;
		final int k2 = 0;
		final int k3 = 42;
		final int k4 = Integer.MAX_VALUE;
		final int kAbsent = 9999;
		final double v1 = 1.25d;
		final double v2 = -2.5d;
		final double v3 = 0.0d;
		final double v4 = 9.75d;
		final FastIntDoubleMap sPre = (FastIntDoubleMap) new FastIntDoubleMap().shared();
		sPre.put(k1, v1);
		sPre.put(k2, v2);
		TestContext.assertFalse(sPre.removeAllKeys((FastIntSet) null));
		TestContext.assertFalse(sPre.retainAllKeys((FastIntSet) null));
		TestContext.assertEquals(2, sPre.size());
		final FastIntDoubleMap empty = new FastIntDoubleMap();
		final FastIntSet emptyKs = empty.keySet();
		TestContext.assertTrue(emptyKs == empty.keySet());
		TestContext.assertTrue(emptyKs.isEmpty());
		TestContext.assertEquals(0, emptyKs.size());
		TestContext.assertFalse(emptyKs.contains(k1));
		TestContext.assertEquals(0, emptyKs.toArray().length);
		TestContext.assertFalse(emptyKs.iterator().hasNext());
		TestContext.assertEquals(0, emptyKs.hashCode());
		TestContext.assertEquals("[]", emptyKs.toString());
		TestContext.assertTrue(emptyKs.containsAll((int[]) null));
		TestContext.assertTrue(emptyKs.containsAll(new int[0]));
		TestContext.assertTrue(emptyKs.containsAll((FastIntSet) null));
		TestContext.assertTrue(emptyKs.containsAll(new FastIntSet()));
		TestContext.assertFalse(emptyKs.containsAll(new int[] { k1 }));
		TestContext.assertFalse(emptyKs.containsAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertTrue(emptyKs.equals(new FastIntSet()));
		TestContext.assertFalse(emptyKs.remove(k1));
		TestContext.assertFalse(emptyKs.removeElement(k1));
		TestContext.assertFalse(emptyKs.removeAll(new int[] { k1 }));
		TestContext.assertFalse(emptyKs.removeAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertFalse(emptyKs.retainAll(new FastIntSet(new int[] { k1 })));
		final FastIntDoubleMap map = new FastIntDoubleMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastIntSet ks = map.keySet();
		final FastIntDoubleMap u = (FastIntDoubleMap) map.unmodifiable();
		final FastIntDoubleMap s = (FastIntDoubleMap) map.shared();
		final FastIntDoubleMap su = (FastIntDoubleMap) s.unmodifiable();
		final FastIntSet uks = u.keySet();
		final FastIntSet sks = s.keySet();
		final FastIntSet suks = su.keySet();
		TestContext.assertTrue(ks == map.keySet());
		TestContext.assertTrue(uks == u.keySet());
		TestContext.assertTrue(uks == (FastIntSet) ks.unmodifiable());
		TestContext.assertTrue(sks == s.keySet());
		TestContext.assertTrue(suks == su.keySet());
		TestContext.assertTrue(suks == (FastIntSet) sks.unmodifiable());
		map.put(k4, v4);
		TestContext.assertEquals(4, ks.size());
		TestContext.assertEquals(4, uks.size());
		TestContext.assertEquals(4, sks.size());
		TestContext.assertEquals(4, suks.size());
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(uks.contains(k4));
		TestContext.assertTrue(sks.contains(k4));
		TestContext.assertTrue(suks.contains(k4));
		TestContext.assertFalse(ks.contains(kAbsent));
		TestContext.assertTrue(ks.containsAll(new int[] { k1, k2, k3, k4 }));
		TestContext.assertFalse(ks.containsAll(new int[] { k1, kAbsent }));
		TestContext.assertTrue(ks.containsAll(ks));
		TestContext.assertTrue(ks.containsAll(uks));
		TestContext.assertFalse(ks.containsAll(new FastIntSet(new int[] { k1, kAbsent })));
		TestContext.assertEquals(4, ks.toArray().length);
		final FastIntSet detached = new FastIntSet(ks);
		TestContext.assertEquals(4, detached.size());
		TestContext.assertTrue(ks.equals(ks));
		TestContext.assertFalse(ks.equals(null));
		TestContext.assertFalse(ks.equals("x"));
		TestContext.assertFalse(ks.equals(new FastIntSet(new int[] { k1 })));
		TestContext.assertTrue(ks.equals(detached));
		TestContext.assertTrue(detached.equals(ks));
		TestContext.assertTrue(uks.equals(detached));
		TestContext.assertTrue(detached.equals(uks));
		TestContext.assertTrue(sks.equals(detached));
		TestContext.assertTrue(detached.equals(sks));
		TestContext.assertTrue(suks.equals(detached));
		TestContext.assertTrue(detached.equals(suks));
		TestContext.assertEquals(detached.hashCode(), ks.hashCode());
		TestContext.assertEquals(detached.hashCode(), uks.hashCode());
		TestContext.assertEquals(detached.hashCode(), sks.hashCode());
		TestContext.assertEquals(detached.hashCode(), suks.hashCode());
		TestContext.assertTrue(ks.toString().indexOf('[') == 0);
		TestContext.assertEquals(ks.toString(), uks.toString());
		TestContext.assertEquals(ks.toString(), sks.toString());
		TestContext.assertEquals(ks.toString(), suks.toString());
		final FastIntSet interop = new FastIntSet();
		TestContext.assertTrue(interop.addAll(ks));
		TestContext.assertEquals(4, interop.size());
		TestContext.assertTrue(interop.containsAll(ks));
		interop.add(kAbsent);
		TestContext.assertTrue(interop.retainAll(ks));
		TestContext.assertFalse(interop.contains(kAbsent));
		TestContext.assertTrue(interop.removeAll(ks));
		TestContext.assertTrue(interop.isEmpty());
		TestContext.assertTrue(ks.remove(k4));
		TestContext.assertFalse(ks.remove(k4));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertEquals(3, uks.size());
		TestContext.assertTrue(ks.removeElement(k3));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertEquals(2, sks.size());
		map.put(k3, v3);
		map.put(k4, v4);
		final FastIntIterator ksIt = (FastIntIterator) ks.iterator();
		TestContext.assertTrue(ksIt.hasNext());
		final int itRemKey = ksIt.next();
		ksIt.remove();
		TestContext.assertFalse(map.containsKey(itRemKey));
		TestContext.assertEquals(3, map.size());
		boolean ksDoubleRem = false;
		try { ksIt.remove(); } catch(final IllegalStateException ex) { ksDoubleRem = true; }
		TestContext.assertTrue(ksDoubleRem);
		map.put(itRemKey, v1);
		TestContext.assertTrue(ks.removeAll(new int[] { k4 }));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertTrue(ks.removeAll(new FastIntSet(new int[] { k3 })));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertTrue(ks.retainAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		ks.clear();
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue(uks.isEmpty());
		map.put(k1, v1);
		ks.reset();
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		TestContext.assertTrue(sks.remove(k3));
		TestContext.assertFalse(s.containsKey(k3));
		TestContext.assertTrue(sks.removeElement(k2));
		TestContext.assertFalse(s.containsKey(k2));
		s.put(k2, v2);
		s.put(k3, v3);
		final FastIntIterator sksIt = (FastIntIterator) sks.iterator();
		final int sItRemKey = sksIt.next();
		sksIt.remove();
		TestContext.assertFalse(s.containsKey(sItRemKey));
		TestContext.assertEquals(2, s.size());
		s.put(sItRemKey, v1);
		TestContext.assertTrue(sks.removeAll(new int[] { k3 }));
		TestContext.assertTrue(sks.removeAll(new FastIntSet(new int[] { k2 })));
		s.put(k2, v2);
		TestContext.assertTrue(sks.retainAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertEquals(1, s.size());
		sks.clear();
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		sks.reset();
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertFalse(map.retainAllKeys(ks));
		TestContext.assertFalse(ks.retainAll(ks));
		TestContext.assertFalse(map.retainAllKeys(uks));
		TestContext.assertFalse(s.retainAllKeys(sks));
		TestContext.assertFalse(sks.retainAll(sks));
		TestContext.assertFalse(s.retainAllKeys(suks));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue(map.removeAllKeys(ks));
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertFalse(map.removeAllKeys(ks));
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(ks.removeAll(ks));
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(map.removeAllKeys(uks));
		TestContext.assertTrue(map.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(sks));
		TestContext.assertTrue(s.isEmpty());
		TestContext.assertFalse(s.removeAllKeys(sks));
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(sks.removeAll(sks));
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(suks));
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		int ksRej = 0;
		try { ks.add(k3); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.shared(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		TestContext.assertEquals(6, ksRej);
		int sksRej = 0;
		try { sks.add(k3); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.shared(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		TestContext.assertEquals(6, sksRej);
		int uksRej = 0;
		try { uks.add(k3); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.remove(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(new int[] { k1 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.clear(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.reset(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.shared(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		final FastIntIterator uksIt = (FastIntIterator) uks.iterator();
		uksIt.next();
		try { uksIt.remove(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		TestContext.assertEquals(14, uksRej);
		int suksRej = 0;
		try { suks.add(k3); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.remove(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(new int[] { k1 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.clear(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.reset(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.shared(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		final FastIntIterator suksIt = (FastIntIterator) suks.iterator();
		suksIt.next();
		try { suksIt.remove(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		TestContext.assertEquals(14, suksRej);
		TestContext.assertEquals(2, map.size());
		try {
			final FastIntDoubleMap clonedMap = (FastIntDoubleMap) map.clone();
			TestContext.assertTrue(clonedMap.keySet() != ks);
			final FastIntSet clonedKs = (FastIntSet) ks.clone();
			final FastIntSet clonedUks = (FastIntSet) uks.clone();
			TestContext.assertTrue(clonedKs.equals(ks));
			TestContext.assertTrue(clonedUks.equals(uks));
			TestContext.assertTrue(clonedKs.add(kAbsent));
			TestContext.assertTrue(clonedUks.add(kAbsent));
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkIntFloatMapKeySet() {
		final int k1 = Integer.MIN_VALUE;
		final int k2 = 0;
		final int k3 = 42;
		final int k4 = Integer.MAX_VALUE;
		final int kAbsent = 9999;
		final float v1 = 1.5f;
		final float v2 = -3.25f;
		final float v3 = 0.0f;
		final float v4 = 8.5f;
		final FastIntFloatMap sPre = (FastIntFloatMap) new FastIntFloatMap().shared();
		sPre.put(k1, v1);
		sPre.put(k2, v2);
		TestContext.assertFalse(sPre.removeAllKeys((FastIntSet) null));
		TestContext.assertFalse(sPre.retainAllKeys((FastIntSet) null));
		TestContext.assertEquals(2, sPre.size());
		final FastIntFloatMap empty = new FastIntFloatMap();
		final FastIntSet emptyKs = empty.keySet();
		TestContext.assertTrue(emptyKs == empty.keySet());
		TestContext.assertTrue(emptyKs.isEmpty());
		TestContext.assertEquals(0, emptyKs.size());
		TestContext.assertFalse(emptyKs.contains(k1));
		TestContext.assertEquals(0, emptyKs.toArray().length);
		TestContext.assertFalse(emptyKs.iterator().hasNext());
		TestContext.assertEquals(0, emptyKs.hashCode());
		TestContext.assertEquals("[]", emptyKs.toString());
		TestContext.assertTrue(emptyKs.containsAll((int[]) null));
		TestContext.assertTrue(emptyKs.containsAll(new int[0]));
		TestContext.assertTrue(emptyKs.containsAll((FastIntSet) null));
		TestContext.assertTrue(emptyKs.containsAll(new FastIntSet()));
		TestContext.assertFalse(emptyKs.containsAll(new int[] { k1 }));
		TestContext.assertFalse(emptyKs.containsAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertTrue(emptyKs.equals(new FastIntSet()));
		TestContext.assertFalse(emptyKs.remove(k1));
		TestContext.assertFalse(emptyKs.removeElement(k1));
		TestContext.assertFalse(emptyKs.removeAll(new int[] { k1 }));
		TestContext.assertFalse(emptyKs.removeAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertFalse(emptyKs.retainAll(new FastIntSet(new int[] { k1 })));
		final FastIntFloatMap map = new FastIntFloatMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastIntSet ks = map.keySet();
		final FastIntFloatMap u = (FastIntFloatMap) map.unmodifiable();
		final FastIntFloatMap s = (FastIntFloatMap) map.shared();
		final FastIntFloatMap su = (FastIntFloatMap) s.unmodifiable();
		final FastIntSet uks = u.keySet();
		final FastIntSet sks = s.keySet();
		final FastIntSet suks = su.keySet();
		TestContext.assertTrue(ks == map.keySet());
		TestContext.assertTrue(uks == u.keySet());
		TestContext.assertTrue(uks == (FastIntSet) ks.unmodifiable());
		TestContext.assertTrue(sks == s.keySet());
		TestContext.assertTrue(suks == su.keySet());
		TestContext.assertTrue(suks == (FastIntSet) sks.unmodifiable());
		map.put(k4, v4);
		TestContext.assertEquals(4, ks.size());
		TestContext.assertEquals(4, uks.size());
		TestContext.assertEquals(4, sks.size());
		TestContext.assertEquals(4, suks.size());
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(uks.contains(k4));
		TestContext.assertTrue(sks.contains(k4));
		TestContext.assertTrue(suks.contains(k4));
		TestContext.assertFalse(ks.contains(kAbsent));
		TestContext.assertTrue(ks.containsAll(new int[] { k1, k2, k3, k4 }));
		TestContext.assertFalse(ks.containsAll(new int[] { k1, kAbsent }));
		TestContext.assertTrue(ks.containsAll(ks));
		TestContext.assertTrue(ks.containsAll(uks));
		TestContext.assertFalse(ks.containsAll(new FastIntSet(new int[] { k1, kAbsent })));
		TestContext.assertEquals(4, ks.toArray().length);
		final FastIntSet detached = new FastIntSet(ks);
		TestContext.assertEquals(4, detached.size());
		TestContext.assertTrue(ks.equals(ks));
		TestContext.assertFalse(ks.equals(null));
		TestContext.assertFalse(ks.equals("x"));
		TestContext.assertFalse(ks.equals(new FastIntSet(new int[] { k1 })));
		TestContext.assertTrue(ks.equals(detached));
		TestContext.assertTrue(detached.equals(ks));
		TestContext.assertTrue(uks.equals(detached));
		TestContext.assertTrue(detached.equals(uks));
		TestContext.assertTrue(sks.equals(detached));
		TestContext.assertTrue(detached.equals(sks));
		TestContext.assertTrue(suks.equals(detached));
		TestContext.assertTrue(detached.equals(suks));
		TestContext.assertEquals(detached.hashCode(), ks.hashCode());
		TestContext.assertEquals(detached.hashCode(), uks.hashCode());
		TestContext.assertEquals(detached.hashCode(), sks.hashCode());
		TestContext.assertEquals(detached.hashCode(), suks.hashCode());
		TestContext.assertTrue(ks.toString().indexOf('[') == 0);
		TestContext.assertEquals(ks.toString(), uks.toString());
		TestContext.assertEquals(ks.toString(), sks.toString());
		TestContext.assertEquals(ks.toString(), suks.toString());
		final FastIntSet interop = new FastIntSet();
		TestContext.assertTrue(interop.addAll(ks));
		TestContext.assertEquals(4, interop.size());
		TestContext.assertTrue(interop.containsAll(ks));
		interop.add(kAbsent);
		TestContext.assertTrue(interop.retainAll(ks));
		TestContext.assertFalse(interop.contains(kAbsent));
		TestContext.assertTrue(interop.removeAll(ks));
		TestContext.assertTrue(interop.isEmpty());
		TestContext.assertTrue(ks.remove(k4));
		TestContext.assertFalse(ks.remove(k4));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertEquals(3, uks.size());
		TestContext.assertTrue(ks.removeElement(k3));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertEquals(2, sks.size());
		map.put(k3, v3);
		map.put(k4, v4);
		final FastIntIterator ksIt = (FastIntIterator) ks.iterator();
		TestContext.assertTrue(ksIt.hasNext());
		final int itRemKey = ksIt.next();
		ksIt.remove();
		TestContext.assertFalse(map.containsKey(itRemKey));
		TestContext.assertEquals(3, map.size());
		boolean ksDoubleRem = false;
		try { ksIt.remove(); } catch(final IllegalStateException ex) { ksDoubleRem = true; }
		TestContext.assertTrue(ksDoubleRem);
		map.put(itRemKey, v1);
		TestContext.assertTrue(ks.removeAll(new int[] { k4 }));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertTrue(ks.removeAll(new FastIntSet(new int[] { k3 })));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertTrue(ks.retainAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		ks.clear();
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue(uks.isEmpty());
		map.put(k1, v1);
		ks.reset();
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		TestContext.assertTrue(sks.remove(k3));
		TestContext.assertFalse(s.containsKey(k3));
		TestContext.assertTrue(sks.removeElement(k2));
		TestContext.assertFalse(s.containsKey(k2));
		s.put(k2, v2);
		s.put(k3, v3);
		final FastIntIterator sksIt = (FastIntIterator) sks.iterator();
		final int sItRemKey = sksIt.next();
		sksIt.remove();
		TestContext.assertFalse(s.containsKey(sItRemKey));
		TestContext.assertEquals(2, s.size());
		s.put(sItRemKey, v1);
		TestContext.assertTrue(sks.removeAll(new int[] { k3 }));
		TestContext.assertTrue(sks.removeAll(new FastIntSet(new int[] { k2 })));
		s.put(k2, v2);
		TestContext.assertTrue(sks.retainAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertEquals(1, s.size());
		sks.clear();
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		sks.reset();
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertFalse(map.retainAllKeys(ks));
		TestContext.assertFalse(ks.retainAll(ks));
		TestContext.assertFalse(map.retainAllKeys(uks));
		TestContext.assertFalse(s.retainAllKeys(sks));
		TestContext.assertFalse(sks.retainAll(sks));
		TestContext.assertFalse(s.retainAllKeys(suks));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue(map.removeAllKeys(ks));
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertFalse(map.removeAllKeys(ks));
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(ks.removeAll(ks));
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(map.removeAllKeys(uks));
		TestContext.assertTrue(map.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(sks));
		TestContext.assertTrue(s.isEmpty());
		TestContext.assertFalse(s.removeAllKeys(sks));
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(sks.removeAll(sks));
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(suks));
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		int ksRej = 0;
		try { ks.add(k3); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.shared(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		TestContext.assertEquals(6, ksRej);
		int sksRej = 0;
		try { sks.add(k3); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.shared(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		TestContext.assertEquals(6, sksRej);
		int uksRej = 0;
		try { uks.add(k3); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.remove(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(new int[] { k1 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.clear(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.reset(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.shared(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		final FastIntIterator uksIt = (FastIntIterator) uks.iterator();
		uksIt.next();
		try { uksIt.remove(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		TestContext.assertEquals(14, uksRej);
		int suksRej = 0;
		try { suks.add(k3); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.remove(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(new int[] { k1 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.clear(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.reset(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.shared(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		final FastIntIterator suksIt = (FastIntIterator) suks.iterator();
		suksIt.next();
		try { suksIt.remove(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		TestContext.assertEquals(14, suksRej);
		TestContext.assertEquals(2, map.size());
		try {
			final FastIntFloatMap clonedMap = (FastIntFloatMap) map.clone();
			TestContext.assertTrue(clonedMap.keySet() != ks);
			final FastIntSet clonedKs = (FastIntSet) ks.clone();
			final FastIntSet clonedUks = (FastIntSet) uks.clone();
			TestContext.assertTrue(clonedKs.equals(ks));
			TestContext.assertTrue(clonedUks.equals(uks));
			TestContext.assertTrue(clonedKs.add(kAbsent));
			TestContext.assertTrue(clonedUks.add(kAbsent));
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkIntIntMapKeySet() {
		final int k1 = Integer.MIN_VALUE;
		final int k2 = 0;
		final int k3 = 42;
		final int k4 = Integer.MAX_VALUE;
		final int kAbsent = 9999;
		final int v1 = Integer.MIN_VALUE;
		final int v2 = 0;
		final int v3 = 7;
		final int v4 = Integer.MAX_VALUE;
		final FastIntIntMap sPre = (FastIntIntMap) new FastIntIntMap().shared();
		sPre.put(k1, v1);
		sPre.put(k2, v2);
		TestContext.assertFalse(sPre.removeAllKeys((FastIntSet) null));
		TestContext.assertFalse(sPre.retainAllKeys((FastIntSet) null));
		TestContext.assertEquals(2, sPre.size());
		final FastIntIntMap empty = new FastIntIntMap();
		final FastIntSet emptyKs = empty.keySet();
		TestContext.assertTrue(emptyKs == empty.keySet());
		TestContext.assertTrue(emptyKs.isEmpty());
		TestContext.assertEquals(0, emptyKs.size());
		TestContext.assertFalse(emptyKs.contains(k1));
		TestContext.assertEquals(0, emptyKs.toArray().length);
		TestContext.assertFalse(emptyKs.iterator().hasNext());
		TestContext.assertEquals(0, emptyKs.hashCode());
		TestContext.assertEquals("[]", emptyKs.toString());
		TestContext.assertTrue(emptyKs.containsAll((int[]) null));
		TestContext.assertTrue(emptyKs.containsAll(new int[0]));
		TestContext.assertTrue(emptyKs.containsAll((FastIntSet) null));
		TestContext.assertTrue(emptyKs.containsAll(new FastIntSet()));
		TestContext.assertFalse(emptyKs.containsAll(new int[] { k1 }));
		TestContext.assertFalse(emptyKs.containsAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertTrue(emptyKs.equals(new FastIntSet()));
		TestContext.assertFalse(emptyKs.remove(k1));
		TestContext.assertFalse(emptyKs.removeElement(k1));
		TestContext.assertFalse(emptyKs.removeAll(new int[] { k1 }));
		TestContext.assertFalse(emptyKs.removeAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertFalse(emptyKs.retainAll(new FastIntSet(new int[] { k1 })));
		final FastIntIntMap map = new FastIntIntMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastIntSet ks = map.keySet();
		final FastIntIntMap u = (FastIntIntMap) map.unmodifiable();
		final FastIntIntMap s = (FastIntIntMap) map.shared();
		final FastIntIntMap su = (FastIntIntMap) s.unmodifiable();
		final FastIntSet uks = u.keySet();
		final FastIntSet sks = s.keySet();
		final FastIntSet suks = su.keySet();
		TestContext.assertTrue(ks == map.keySet());
		TestContext.assertTrue(uks == u.keySet());
		TestContext.assertTrue(uks == (FastIntSet) ks.unmodifiable());
		TestContext.assertTrue(sks == s.keySet());
		TestContext.assertTrue(suks == su.keySet());
		TestContext.assertTrue(suks == (FastIntSet) sks.unmodifiable());
		map.put(k4, v4);
		TestContext.assertEquals(4, ks.size());
		TestContext.assertEquals(4, uks.size());
		TestContext.assertEquals(4, sks.size());
		TestContext.assertEquals(4, suks.size());
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(uks.contains(k4));
		TestContext.assertTrue(sks.contains(k4));
		TestContext.assertTrue(suks.contains(k4));
		TestContext.assertFalse(ks.contains(kAbsent));
		TestContext.assertTrue(ks.containsAll(new int[] { k1, k2, k3, k4 }));
		TestContext.assertFalse(ks.containsAll(new int[] { k1, kAbsent }));
		TestContext.assertTrue(ks.containsAll(ks));
		TestContext.assertTrue(ks.containsAll(uks));
		TestContext.assertFalse(ks.containsAll(new FastIntSet(new int[] { k1, kAbsent })));
		TestContext.assertEquals(4, ks.toArray().length);
		final FastIntSet detached = new FastIntSet(ks);
		TestContext.assertEquals(4, detached.size());
		TestContext.assertTrue(ks.equals(ks));
		TestContext.assertFalse(ks.equals(null));
		TestContext.assertFalse(ks.equals("x"));
		TestContext.assertFalse(ks.equals(new FastIntSet(new int[] { k1 })));
		TestContext.assertTrue(ks.equals(detached));
		TestContext.assertTrue(detached.equals(ks));
		TestContext.assertTrue(uks.equals(detached));
		TestContext.assertTrue(detached.equals(uks));
		TestContext.assertTrue(sks.equals(detached));
		TestContext.assertTrue(detached.equals(sks));
		TestContext.assertTrue(suks.equals(detached));
		TestContext.assertTrue(detached.equals(suks));
		TestContext.assertEquals(detached.hashCode(), ks.hashCode());
		TestContext.assertEquals(detached.hashCode(), uks.hashCode());
		TestContext.assertEquals(detached.hashCode(), sks.hashCode());
		TestContext.assertEquals(detached.hashCode(), suks.hashCode());
		TestContext.assertTrue(ks.toString().indexOf('[') == 0);
		TestContext.assertEquals(ks.toString(), uks.toString());
		TestContext.assertEquals(ks.toString(), sks.toString());
		TestContext.assertEquals(ks.toString(), suks.toString());
		final FastIntSet interop = new FastIntSet();
		TestContext.assertTrue(interop.addAll(ks));
		TestContext.assertEquals(4, interop.size());
		TestContext.assertTrue(interop.containsAll(ks));
		interop.add(kAbsent);
		TestContext.assertTrue(interop.retainAll(ks));
		TestContext.assertFalse(interop.contains(kAbsent));
		TestContext.assertTrue(interop.removeAll(ks));
		TestContext.assertTrue(interop.isEmpty());
		TestContext.assertTrue(ks.remove(k4));
		TestContext.assertFalse(ks.remove(k4));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertEquals(3, uks.size());
		TestContext.assertTrue(ks.removeElement(k3));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertEquals(2, sks.size());
		map.put(k3, v3);
		map.put(k4, v4);
		final FastIntIterator ksIt = (FastIntIterator) ks.iterator();
		TestContext.assertTrue(ksIt.hasNext());
		final int itRemKey = ksIt.next();
		ksIt.remove();
		TestContext.assertFalse(map.containsKey(itRemKey));
		TestContext.assertEquals(3, map.size());
		boolean ksDoubleRem = false;
		try { ksIt.remove(); } catch(final IllegalStateException ex) { ksDoubleRem = true; }
		TestContext.assertTrue(ksDoubleRem);
		map.put(itRemKey, v1);
		TestContext.assertTrue(ks.removeAll(new int[] { k4 }));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertTrue(ks.removeAll(new FastIntSet(new int[] { k3 })));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertTrue(ks.retainAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		ks.clear();
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue(uks.isEmpty());
		map.put(k1, v1);
		ks.reset();
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		TestContext.assertTrue(sks.remove(k3));
		TestContext.assertFalse(s.containsKey(k3));
		TestContext.assertTrue(sks.removeElement(k2));
		TestContext.assertFalse(s.containsKey(k2));
		s.put(k2, v2);
		s.put(k3, v3);
		final FastIntIterator sksIt = (FastIntIterator) sks.iterator();
		final int sItRemKey = sksIt.next();
		sksIt.remove();
		TestContext.assertFalse(s.containsKey(sItRemKey));
		TestContext.assertEquals(2, s.size());
		s.put(sItRemKey, v1);
		TestContext.assertTrue(sks.removeAll(new int[] { k3 }));
		TestContext.assertTrue(sks.removeAll(new FastIntSet(new int[] { k2 })));
		s.put(k2, v2);
		TestContext.assertTrue(sks.retainAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertEquals(1, s.size());
		sks.clear();
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		sks.reset();
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertFalse(map.retainAllKeys(ks));
		TestContext.assertFalse(ks.retainAll(ks));
		TestContext.assertFalse(map.retainAllKeys(uks));
		TestContext.assertFalse(s.retainAllKeys(sks));
		TestContext.assertFalse(sks.retainAll(sks));
		TestContext.assertFalse(s.retainAllKeys(suks));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue(map.removeAllKeys(ks));
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertFalse(map.removeAllKeys(ks));
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(ks.removeAll(ks));
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(map.removeAllKeys(uks));
		TestContext.assertTrue(map.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(sks));
		TestContext.assertTrue(s.isEmpty());
		TestContext.assertFalse(s.removeAllKeys(sks));
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(sks.removeAll(sks));
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(suks));
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		int ksRej = 0;
		try { ks.add(k3); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.shared(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		TestContext.assertEquals(6, ksRej);
		int sksRej = 0;
		try { sks.add(k3); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.shared(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		TestContext.assertEquals(6, sksRej);
		int uksRej = 0;
		try { uks.add(k3); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.remove(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(new int[] { k1 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.clear(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.reset(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.shared(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		final FastIntIterator uksIt = (FastIntIterator) uks.iterator();
		uksIt.next();
		try { uksIt.remove(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		TestContext.assertEquals(14, uksRej);
		int suksRej = 0;
		try { suks.add(k3); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.remove(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(new int[] { k1 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.clear(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.reset(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.shared(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		final FastIntIterator suksIt = (FastIntIterator) suks.iterator();
		suksIt.next();
		try { suksIt.remove(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		TestContext.assertEquals(14, suksRej);
		TestContext.assertEquals(2, map.size());
		try {
			final FastIntIntMap clonedMap = (FastIntIntMap) map.clone();
			TestContext.assertTrue(clonedMap.keySet() != ks);
			final FastIntSet clonedKs = (FastIntSet) ks.clone();
			final FastIntSet clonedUks = (FastIntSet) uks.clone();
			TestContext.assertTrue(clonedKs.equals(ks));
			TestContext.assertTrue(clonedUks.equals(uks));
			TestContext.assertTrue(clonedKs.add(kAbsent));
			TestContext.assertTrue(clonedUks.add(kAbsent));
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkIntLongMapKeySet() {
		final int k1 = Integer.MIN_VALUE;
		final int k2 = 0;
		final int k3 = 42;
		final int k4 = Integer.MAX_VALUE;
		final int kAbsent = 9999;
		final long v1 = Long.MIN_VALUE;
		final long v2 = 0L;
		final long v3 = 123L;
		final long v4 = Long.MAX_VALUE;
		final FastIntLongMap sPre = (FastIntLongMap) new FastIntLongMap().shared();
		sPre.put(k1, v1);
		sPre.put(k2, v2);
		TestContext.assertFalse(sPre.removeAllKeys((FastIntSet) null));
		TestContext.assertFalse(sPre.retainAllKeys((FastIntSet) null));
		TestContext.assertEquals(2, sPre.size());
		final FastIntLongMap empty = new FastIntLongMap();
		final FastIntSet emptyKs = empty.keySet();
		TestContext.assertTrue(emptyKs == empty.keySet());
		TestContext.assertTrue(emptyKs.isEmpty());
		TestContext.assertEquals(0, emptyKs.size());
		TestContext.assertFalse(emptyKs.contains(k1));
		TestContext.assertEquals(0, emptyKs.toArray().length);
		TestContext.assertFalse(emptyKs.iterator().hasNext());
		TestContext.assertEquals(0, emptyKs.hashCode());
		TestContext.assertEquals("[]", emptyKs.toString());
		TestContext.assertTrue(emptyKs.containsAll((int[]) null));
		TestContext.assertTrue(emptyKs.containsAll(new int[0]));
		TestContext.assertTrue(emptyKs.containsAll((FastIntSet) null));
		TestContext.assertTrue(emptyKs.containsAll(new FastIntSet()));
		TestContext.assertFalse(emptyKs.containsAll(new int[] { k1 }));
		TestContext.assertFalse(emptyKs.containsAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertTrue(emptyKs.equals(new FastIntSet()));
		TestContext.assertFalse(emptyKs.remove(k1));
		TestContext.assertFalse(emptyKs.removeElement(k1));
		TestContext.assertFalse(emptyKs.removeAll(new int[] { k1 }));
		TestContext.assertFalse(emptyKs.removeAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertFalse(emptyKs.retainAll(new FastIntSet(new int[] { k1 })));
		final FastIntLongMap map = new FastIntLongMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastIntSet ks = map.keySet();
		final FastIntLongMap u = (FastIntLongMap) map.unmodifiable();
		final FastIntLongMap s = (FastIntLongMap) map.shared();
		final FastIntLongMap su = (FastIntLongMap) s.unmodifiable();
		final FastIntSet uks = u.keySet();
		final FastIntSet sks = s.keySet();
		final FastIntSet suks = su.keySet();
		TestContext.assertTrue(ks == map.keySet());
		TestContext.assertTrue(uks == u.keySet());
		TestContext.assertTrue(uks == (FastIntSet) ks.unmodifiable());
		TestContext.assertTrue(sks == s.keySet());
		TestContext.assertTrue(suks == su.keySet());
		TestContext.assertTrue(suks == (FastIntSet) sks.unmodifiable());
		map.put(k4, v4);
		TestContext.assertEquals(4, ks.size());
		TestContext.assertEquals(4, uks.size());
		TestContext.assertEquals(4, sks.size());
		TestContext.assertEquals(4, suks.size());
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(uks.contains(k4));
		TestContext.assertTrue(sks.contains(k4));
		TestContext.assertTrue(suks.contains(k4));
		TestContext.assertFalse(ks.contains(kAbsent));
		TestContext.assertTrue(ks.containsAll(new int[] { k1, k2, k3, k4 }));
		TestContext.assertFalse(ks.containsAll(new int[] { k1, kAbsent }));
		TestContext.assertTrue(ks.containsAll(ks));
		TestContext.assertTrue(ks.containsAll(uks));
		TestContext.assertFalse(ks.containsAll(new FastIntSet(new int[] { k1, kAbsent })));
		TestContext.assertEquals(4, ks.toArray().length);
		final FastIntSet detached = new FastIntSet(ks);
		TestContext.assertEquals(4, detached.size());
		TestContext.assertTrue(ks.equals(ks));
		TestContext.assertFalse(ks.equals(null));
		TestContext.assertFalse(ks.equals("x"));
		TestContext.assertFalse(ks.equals(new FastIntSet(new int[] { k1 })));
		TestContext.assertTrue(ks.equals(detached));
		TestContext.assertTrue(detached.equals(ks));
		TestContext.assertTrue(uks.equals(detached));
		TestContext.assertTrue(detached.equals(uks));
		TestContext.assertTrue(sks.equals(detached));
		TestContext.assertTrue(detached.equals(sks));
		TestContext.assertTrue(suks.equals(detached));
		TestContext.assertTrue(detached.equals(suks));
		TestContext.assertEquals(detached.hashCode(), ks.hashCode());
		TestContext.assertEquals(detached.hashCode(), uks.hashCode());
		TestContext.assertEquals(detached.hashCode(), sks.hashCode());
		TestContext.assertEquals(detached.hashCode(), suks.hashCode());
		TestContext.assertTrue(ks.toString().indexOf('[') == 0);
		TestContext.assertEquals(ks.toString(), uks.toString());
		TestContext.assertEquals(ks.toString(), sks.toString());
		TestContext.assertEquals(ks.toString(), suks.toString());
		final FastIntSet interop = new FastIntSet();
		TestContext.assertTrue(interop.addAll(ks));
		TestContext.assertEquals(4, interop.size());
		TestContext.assertTrue(interop.containsAll(ks));
		interop.add(kAbsent);
		TestContext.assertTrue(interop.retainAll(ks));
		TestContext.assertFalse(interop.contains(kAbsent));
		TestContext.assertTrue(interop.removeAll(ks));
		TestContext.assertTrue(interop.isEmpty());
		TestContext.assertTrue(ks.remove(k4));
		TestContext.assertFalse(ks.remove(k4));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertEquals(3, uks.size());
		TestContext.assertTrue(ks.removeElement(k3));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertEquals(2, sks.size());
		map.put(k3, v3);
		map.put(k4, v4);
		final FastIntIterator ksIt = (FastIntIterator) ks.iterator();
		TestContext.assertTrue(ksIt.hasNext());
		final int itRemKey = ksIt.next();
		ksIt.remove();
		TestContext.assertFalse(map.containsKey(itRemKey));
		TestContext.assertEquals(3, map.size());
		boolean ksDoubleRem = false;
		try { ksIt.remove(); } catch(final IllegalStateException ex) { ksDoubleRem = true; }
		TestContext.assertTrue(ksDoubleRem);
		map.put(itRemKey, v1);
		TestContext.assertTrue(ks.removeAll(new int[] { k4 }));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertTrue(ks.removeAll(new FastIntSet(new int[] { k3 })));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertTrue(ks.retainAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		ks.clear();
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue(uks.isEmpty());
		map.put(k1, v1);
		ks.reset();
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		TestContext.assertTrue(sks.remove(k3));
		TestContext.assertFalse(s.containsKey(k3));
		TestContext.assertTrue(sks.removeElement(k2));
		TestContext.assertFalse(s.containsKey(k2));
		s.put(k2, v2);
		s.put(k3, v3);
		final FastIntIterator sksIt = (FastIntIterator) sks.iterator();
		final int sItRemKey = sksIt.next();
		sksIt.remove();
		TestContext.assertFalse(s.containsKey(sItRemKey));
		TestContext.assertEquals(2, s.size());
		s.put(sItRemKey, v1);
		TestContext.assertTrue(sks.removeAll(new int[] { k3 }));
		TestContext.assertTrue(sks.removeAll(new FastIntSet(new int[] { k2 })));
		s.put(k2, v2);
		TestContext.assertTrue(sks.retainAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertEquals(1, s.size());
		sks.clear();
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		sks.reset();
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertFalse(map.retainAllKeys(ks));
		TestContext.assertFalse(ks.retainAll(ks));
		TestContext.assertFalse(map.retainAllKeys(uks));
		TestContext.assertFalse(s.retainAllKeys(sks));
		TestContext.assertFalse(sks.retainAll(sks));
		TestContext.assertFalse(s.retainAllKeys(suks));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue(map.removeAllKeys(ks));
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertFalse(map.removeAllKeys(ks));
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(ks.removeAll(ks));
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(map.removeAllKeys(uks));
		TestContext.assertTrue(map.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(sks));
		TestContext.assertTrue(s.isEmpty());
		TestContext.assertFalse(s.removeAllKeys(sks));
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(sks.removeAll(sks));
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(suks));
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		int ksRej = 0;
		try { ks.add(k3); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.shared(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		TestContext.assertEquals(6, ksRej);
		int sksRej = 0;
		try { sks.add(k3); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.shared(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		TestContext.assertEquals(6, sksRej);
		int uksRej = 0;
		try { uks.add(k3); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.remove(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(new int[] { k1 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.clear(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.reset(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.shared(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		final FastIntIterator uksIt = (FastIntIterator) uks.iterator();
		uksIt.next();
		try { uksIt.remove(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		TestContext.assertEquals(14, uksRej);
		int suksRej = 0;
		try { suks.add(k3); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.remove(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(new int[] { k1 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.clear(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.reset(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.shared(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		final FastIntIterator suksIt = (FastIntIterator) suks.iterator();
		suksIt.next();
		try { suksIt.remove(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		TestContext.assertEquals(14, suksRej);
		TestContext.assertEquals(2, map.size());
		try {
			final FastIntLongMap clonedMap = (FastIntLongMap) map.clone();
			TestContext.assertTrue(clonedMap.keySet() != ks);
			final FastIntSet clonedKs = (FastIntSet) ks.clone();
			final FastIntSet clonedUks = (FastIntSet) uks.clone();
			TestContext.assertTrue(clonedKs.equals(ks));
			TestContext.assertTrue(clonedUks.equals(uks));
			TestContext.assertTrue(clonedKs.add(kAbsent));
			TestContext.assertTrue(clonedUks.add(kAbsent));
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkIntObjectMapKeySet() {
		final int k1 = Integer.MIN_VALUE;
		final int k2 = 0;
		final int k3 = 42;
		final int k4 = Integer.MAX_VALUE;
		final int kAbsent = 9999;
		final Object v1 = "v1";
		final Object v2 = null;
		final Object v3 = "v3";
		final Object v4 = "v4";
		final FastIntObjectMap sPre = (FastIntObjectMap) new FastIntObjectMap().shared();
		sPre.put(k1, v1);
		sPre.put(k2, v2);
		TestContext.assertFalse(sPre.removeAllKeys((FastIntSet) null));
		TestContext.assertFalse(sPre.retainAllKeys((FastIntSet) null));
		TestContext.assertEquals(2, sPre.size());
		final FastIntObjectMap empty = new FastIntObjectMap();
		final FastIntSet emptyKs = empty.keySet();
		TestContext.assertTrue(emptyKs == empty.keySet());
		TestContext.assertTrue(emptyKs.isEmpty());
		TestContext.assertEquals(0, emptyKs.size());
		TestContext.assertFalse(emptyKs.contains(k1));
		TestContext.assertEquals(0, emptyKs.toArray().length);
		TestContext.assertFalse(emptyKs.iterator().hasNext());
		TestContext.assertEquals(0, emptyKs.hashCode());
		TestContext.assertEquals("[]", emptyKs.toString());
		TestContext.assertTrue(emptyKs.containsAll((int[]) null));
		TestContext.assertTrue(emptyKs.containsAll(new int[0]));
		TestContext.assertTrue(emptyKs.containsAll((FastIntSet) null));
		TestContext.assertTrue(emptyKs.containsAll(new FastIntSet()));
		TestContext.assertFalse(emptyKs.containsAll(new int[] { k1 }));
		TestContext.assertFalse(emptyKs.containsAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertTrue(emptyKs.equals(new FastIntSet()));
		TestContext.assertFalse(emptyKs.remove(k1));
		TestContext.assertFalse(emptyKs.removeElement(k1));
		TestContext.assertFalse(emptyKs.removeAll(new int[] { k1 }));
		TestContext.assertFalse(emptyKs.removeAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertFalse(emptyKs.retainAll(new FastIntSet(new int[] { k1 })));
		final FastIntObjectMap map = new FastIntObjectMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastIntSet ks = map.keySet();
		final FastIntObjectMap u = (FastIntObjectMap) map.unmodifiable();
		final FastIntObjectMap s = (FastIntObjectMap) map.shared();
		final FastIntObjectMap su = (FastIntObjectMap) s.unmodifiable();
		final FastIntSet uks = u.keySet();
		final FastIntSet sks = s.keySet();
		final FastIntSet suks = su.keySet();
		TestContext.assertTrue(ks == map.keySet());
		TestContext.assertTrue(uks == u.keySet());
		TestContext.assertTrue(uks == (FastIntSet) ks.unmodifiable());
		TestContext.assertTrue(sks == s.keySet());
		TestContext.assertTrue(suks == su.keySet());
		TestContext.assertTrue(suks == (FastIntSet) sks.unmodifiable());
		map.put(k4, v4);
		TestContext.assertEquals(4, ks.size());
		TestContext.assertEquals(4, uks.size());
		TestContext.assertEquals(4, sks.size());
		TestContext.assertEquals(4, suks.size());
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(uks.contains(k4));
		TestContext.assertTrue(sks.contains(k4));
		TestContext.assertTrue(suks.contains(k4));
		TestContext.assertFalse(ks.contains(kAbsent));
		TestContext.assertTrue(ks.containsAll(new int[] { k1, k2, k3, k4 }));
		TestContext.assertFalse(ks.containsAll(new int[] { k1, kAbsent }));
		TestContext.assertTrue(ks.containsAll(ks));
		TestContext.assertTrue(ks.containsAll(uks));
		TestContext.assertFalse(ks.containsAll(new FastIntSet(new int[] { k1, kAbsent })));
		TestContext.assertEquals(4, ks.toArray().length);
		final FastIntSet detached = new FastIntSet(ks);
		TestContext.assertEquals(4, detached.size());
		TestContext.assertTrue(ks.equals(ks));
		TestContext.assertFalse(ks.equals(null));
		TestContext.assertFalse(ks.equals("x"));
		TestContext.assertFalse(ks.equals(new FastIntSet(new int[] { k1 })));
		TestContext.assertTrue(ks.equals(detached));
		TestContext.assertTrue(detached.equals(ks));
		TestContext.assertTrue(uks.equals(detached));
		TestContext.assertTrue(detached.equals(uks));
		TestContext.assertTrue(sks.equals(detached));
		TestContext.assertTrue(detached.equals(sks));
		TestContext.assertTrue(suks.equals(detached));
		TestContext.assertTrue(detached.equals(suks));
		TestContext.assertEquals(detached.hashCode(), ks.hashCode());
		TestContext.assertEquals(detached.hashCode(), uks.hashCode());
		TestContext.assertEquals(detached.hashCode(), sks.hashCode());
		TestContext.assertEquals(detached.hashCode(), suks.hashCode());
		TestContext.assertTrue(ks.toString().indexOf('[') == 0);
		TestContext.assertEquals(ks.toString(), uks.toString());
		TestContext.assertEquals(ks.toString(), sks.toString());
		TestContext.assertEquals(ks.toString(), suks.toString());
		final FastIntSet interop = new FastIntSet();
		TestContext.assertTrue(interop.addAll(ks));
		TestContext.assertEquals(4, interop.size());
		TestContext.assertTrue(interop.containsAll(ks));
		interop.add(kAbsent);
		TestContext.assertTrue(interop.retainAll(ks));
		TestContext.assertFalse(interop.contains(kAbsent));
		TestContext.assertTrue(interop.removeAll(ks));
		TestContext.assertTrue(interop.isEmpty());
		TestContext.assertTrue(ks.remove(k4));
		TestContext.assertFalse(ks.remove(k4));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertEquals(3, uks.size());
		TestContext.assertTrue(ks.removeElement(k3));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertEquals(2, sks.size());
		map.put(k3, v3);
		map.put(k4, v4);
		final FastIntIterator ksIt = (FastIntIterator) ks.iterator();
		TestContext.assertTrue(ksIt.hasNext());
		final int itRemKey = ksIt.next();
		ksIt.remove();
		TestContext.assertFalse(map.containsKey(itRemKey));
		TestContext.assertEquals(3, map.size());
		boolean ksDoubleRem = false;
		try { ksIt.remove(); } catch(final IllegalStateException ex) { ksDoubleRem = true; }
		TestContext.assertTrue(ksDoubleRem);
		map.put(itRemKey, v1);
		TestContext.assertTrue(ks.removeAll(new int[] { k4 }));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertTrue(ks.removeAll(new FastIntSet(new int[] { k3 })));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertTrue(ks.retainAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		ks.clear();
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue(uks.isEmpty());
		map.put(k1, v1);
		ks.reset();
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		TestContext.assertTrue(sks.remove(k3));
		TestContext.assertFalse(s.containsKey(k3));
		TestContext.assertTrue(sks.removeElement(k2));
		TestContext.assertFalse(s.containsKey(k2));
		s.put(k2, v2);
		s.put(k3, v3);
		final FastIntIterator sksIt = (FastIntIterator) sks.iterator();
		final int sItRemKey = sksIt.next();
		sksIt.remove();
		TestContext.assertFalse(s.containsKey(sItRemKey));
		TestContext.assertEquals(2, s.size());
		s.put(sItRemKey, v1);
		TestContext.assertTrue(sks.removeAll(new int[] { k3 }));
		TestContext.assertTrue(sks.removeAll(new FastIntSet(new int[] { k2 })));
		s.put(k2, v2);
		TestContext.assertTrue(sks.retainAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertEquals(1, s.size());
		sks.clear();
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		sks.reset();
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertFalse(map.retainAllKeys(ks));
		TestContext.assertFalse(ks.retainAll(ks));
		TestContext.assertFalse(map.retainAllKeys(uks));
		TestContext.assertFalse(s.retainAllKeys(sks));
		TestContext.assertFalse(sks.retainAll(sks));
		TestContext.assertFalse(s.retainAllKeys(suks));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue(map.removeAllKeys(ks));
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertFalse(map.removeAllKeys(ks));
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(ks.removeAll(ks));
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(map.removeAllKeys(uks));
		TestContext.assertTrue(map.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(sks));
		TestContext.assertTrue(s.isEmpty());
		TestContext.assertFalse(s.removeAllKeys(sks));
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(sks.removeAll(sks));
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(suks));
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		int ksRej = 0;
		try { ks.add(k3); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.shared(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		TestContext.assertEquals(6, ksRej);
		int sksRej = 0;
		try { sks.add(k3); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.shared(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		TestContext.assertEquals(6, sksRej);
		int uksRej = 0;
		try { uks.add(k3); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.remove(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(new int[] { k1 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.clear(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.reset(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.shared(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		final FastIntIterator uksIt = (FastIntIterator) uks.iterator();
		uksIt.next();
		try { uksIt.remove(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		TestContext.assertEquals(14, uksRej);
		int suksRej = 0;
		try { suks.add(k3); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.remove(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(new int[] { k1 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.clear(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.reset(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.shared(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		final FastIntIterator suksIt = (FastIntIterator) suks.iterator();
		suksIt.next();
		try { suksIt.remove(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		TestContext.assertEquals(14, suksRej);
		TestContext.assertEquals(2, map.size());
		try {
			final FastIntObjectMap clonedMap = (FastIntObjectMap) map.clone();
			TestContext.assertTrue(clonedMap.keySet() != ks);
			final FastIntSet clonedKs = (FastIntSet) ks.clone();
			final FastIntSet clonedUks = (FastIntSet) uks.clone();
			TestContext.assertTrue(clonedKs.equals(ks));
			TestContext.assertTrue(clonedUks.equals(uks));
			TestContext.assertTrue(clonedKs.add(kAbsent));
			TestContext.assertTrue(clonedUks.add(kAbsent));
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkIntShortMapKeySet() {
		final int k1 = Integer.MIN_VALUE;
		final int k2 = 0;
		final int k3 = 42;
		final int k4 = Integer.MAX_VALUE;
		final int kAbsent = 9999;
		final short v1 = (short) -1;
		final short v2 = (short) 0;
		final short v3 = (short) 42;
		final short v4 = Short.MAX_VALUE;
		final FastIntShortMap sPre = (FastIntShortMap) new FastIntShortMap().shared();
		sPre.put(k1, v1);
		sPre.put(k2, v2);
		TestContext.assertFalse(sPre.removeAllKeys((FastIntSet) null));
		TestContext.assertFalse(sPre.retainAllKeys((FastIntSet) null));
		TestContext.assertEquals(2, sPre.size());
		final FastIntShortMap empty = new FastIntShortMap();
		final FastIntSet emptyKs = empty.keySet();
		TestContext.assertTrue(emptyKs == empty.keySet());
		TestContext.assertTrue(emptyKs.isEmpty());
		TestContext.assertEquals(0, emptyKs.size());
		TestContext.assertFalse(emptyKs.contains(k1));
		TestContext.assertEquals(0, emptyKs.toArray().length);
		TestContext.assertFalse(emptyKs.iterator().hasNext());
		TestContext.assertEquals(0, emptyKs.hashCode());
		TestContext.assertEquals("[]", emptyKs.toString());
		TestContext.assertTrue(emptyKs.containsAll((int[]) null));
		TestContext.assertTrue(emptyKs.containsAll(new int[0]));
		TestContext.assertTrue(emptyKs.containsAll((FastIntSet) null));
		TestContext.assertTrue(emptyKs.containsAll(new FastIntSet()));
		TestContext.assertFalse(emptyKs.containsAll(new int[] { k1 }));
		TestContext.assertFalse(emptyKs.containsAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertTrue(emptyKs.equals(new FastIntSet()));
		TestContext.assertFalse(emptyKs.remove(k1));
		TestContext.assertFalse(emptyKs.removeElement(k1));
		TestContext.assertFalse(emptyKs.removeAll(new int[] { k1 }));
		TestContext.assertFalse(emptyKs.removeAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertFalse(emptyKs.retainAll(new FastIntSet(new int[] { k1 })));
		final FastIntShortMap map = new FastIntShortMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastIntSet ks = map.keySet();
		final FastIntShortMap u = (FastIntShortMap) map.unmodifiable();
		final FastIntShortMap s = (FastIntShortMap) map.shared();
		final FastIntShortMap su = (FastIntShortMap) s.unmodifiable();
		final FastIntSet uks = u.keySet();
		final FastIntSet sks = s.keySet();
		final FastIntSet suks = su.keySet();
		TestContext.assertTrue(ks == map.keySet());
		TestContext.assertTrue(uks == u.keySet());
		TestContext.assertTrue(uks == (FastIntSet) ks.unmodifiable());
		TestContext.assertTrue(sks == s.keySet());
		TestContext.assertTrue(suks == su.keySet());
		TestContext.assertTrue(suks == (FastIntSet) sks.unmodifiable());
		map.put(k4, v4);
		TestContext.assertEquals(4, ks.size());
		TestContext.assertEquals(4, uks.size());
		TestContext.assertEquals(4, sks.size());
		TestContext.assertEquals(4, suks.size());
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(uks.contains(k4));
		TestContext.assertTrue(sks.contains(k4));
		TestContext.assertTrue(suks.contains(k4));
		TestContext.assertFalse(ks.contains(kAbsent));
		TestContext.assertTrue(ks.containsAll(new int[] { k1, k2, k3, k4 }));
		TestContext.assertFalse(ks.containsAll(new int[] { k1, kAbsent }));
		TestContext.assertTrue(ks.containsAll(ks));
		TestContext.assertTrue(ks.containsAll(uks));
		TestContext.assertFalse(ks.containsAll(new FastIntSet(new int[] { k1, kAbsent })));
		TestContext.assertEquals(4, ks.toArray().length);
		final FastIntSet detached = new FastIntSet(ks);
		TestContext.assertEquals(4, detached.size());
		TestContext.assertTrue(ks.equals(ks));
		TestContext.assertFalse(ks.equals(null));
		TestContext.assertFalse(ks.equals("x"));
		TestContext.assertFalse(ks.equals(new FastIntSet(new int[] { k1 })));
		TestContext.assertTrue(ks.equals(detached));
		TestContext.assertTrue(detached.equals(ks));
		TestContext.assertTrue(uks.equals(detached));
		TestContext.assertTrue(detached.equals(uks));
		TestContext.assertTrue(sks.equals(detached));
		TestContext.assertTrue(detached.equals(sks));
		TestContext.assertTrue(suks.equals(detached));
		TestContext.assertTrue(detached.equals(suks));
		TestContext.assertEquals(detached.hashCode(), ks.hashCode());
		TestContext.assertEquals(detached.hashCode(), uks.hashCode());
		TestContext.assertEquals(detached.hashCode(), sks.hashCode());
		TestContext.assertEquals(detached.hashCode(), suks.hashCode());
		TestContext.assertTrue(ks.toString().indexOf('[') == 0);
		TestContext.assertEquals(ks.toString(), uks.toString());
		TestContext.assertEquals(ks.toString(), sks.toString());
		TestContext.assertEquals(ks.toString(), suks.toString());
		final FastIntSet interop = new FastIntSet();
		TestContext.assertTrue(interop.addAll(ks));
		TestContext.assertEquals(4, interop.size());
		TestContext.assertTrue(interop.containsAll(ks));
		interop.add(kAbsent);
		TestContext.assertTrue(interop.retainAll(ks));
		TestContext.assertFalse(interop.contains(kAbsent));
		TestContext.assertTrue(interop.removeAll(ks));
		TestContext.assertTrue(interop.isEmpty());
		TestContext.assertTrue(ks.remove(k4));
		TestContext.assertFalse(ks.remove(k4));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertEquals(3, uks.size());
		TestContext.assertTrue(ks.removeElement(k3));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertEquals(2, sks.size());
		map.put(k3, v3);
		map.put(k4, v4);
		final FastIntIterator ksIt = (FastIntIterator) ks.iterator();
		TestContext.assertTrue(ksIt.hasNext());
		final int itRemKey = ksIt.next();
		ksIt.remove();
		TestContext.assertFalse(map.containsKey(itRemKey));
		TestContext.assertEquals(3, map.size());
		boolean ksDoubleRem = false;
		try { ksIt.remove(); } catch(final IllegalStateException ex) { ksDoubleRem = true; }
		TestContext.assertTrue(ksDoubleRem);
		map.put(itRemKey, v1);
		TestContext.assertTrue(ks.removeAll(new int[] { k4 }));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertTrue(ks.removeAll(new FastIntSet(new int[] { k3 })));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertTrue(ks.retainAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		ks.clear();
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue(uks.isEmpty());
		map.put(k1, v1);
		ks.reset();
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		TestContext.assertTrue(sks.remove(k3));
		TestContext.assertFalse(s.containsKey(k3));
		TestContext.assertTrue(sks.removeElement(k2));
		TestContext.assertFalse(s.containsKey(k2));
		s.put(k2, v2);
		s.put(k3, v3);
		final FastIntIterator sksIt = (FastIntIterator) sks.iterator();
		final int sItRemKey = sksIt.next();
		sksIt.remove();
		TestContext.assertFalse(s.containsKey(sItRemKey));
		TestContext.assertEquals(2, s.size());
		s.put(sItRemKey, v1);
		TestContext.assertTrue(sks.removeAll(new int[] { k3 }));
		TestContext.assertTrue(sks.removeAll(new FastIntSet(new int[] { k2 })));
		s.put(k2, v2);
		TestContext.assertTrue(sks.retainAll(new FastIntSet(new int[] { k1 })));
		TestContext.assertEquals(1, s.size());
		sks.clear();
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		sks.reset();
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertFalse(map.retainAllKeys(ks));
		TestContext.assertFalse(ks.retainAll(ks));
		TestContext.assertFalse(map.retainAllKeys(uks));
		TestContext.assertFalse(s.retainAllKeys(sks));
		TestContext.assertFalse(sks.retainAll(sks));
		TestContext.assertFalse(s.retainAllKeys(suks));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue(map.removeAllKeys(ks));
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertFalse(map.removeAllKeys(ks));
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(ks.removeAll(ks));
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(map.removeAllKeys(uks));
		TestContext.assertTrue(map.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(sks));
		TestContext.assertTrue(s.isEmpty());
		TestContext.assertFalse(s.removeAllKeys(sks));
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(sks.removeAll(sks));
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(suks));
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		int ksRej = 0;
		try { ks.add(k3); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.shared(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		TestContext.assertEquals(6, ksRej);
		int sksRej = 0;
		try { sks.add(k3); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.shared(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		TestContext.assertEquals(6, sksRej);
		int uksRej = 0;
		try { uks.add(k3); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.remove(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(new int[] { k1 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.clear(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.reset(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.shared(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		final FastIntIterator uksIt = (FastIntIterator) uks.iterator();
		uksIt.next();
		try { uksIt.remove(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		TestContext.assertEquals(14, uksRej);
		int suksRej = 0;
		try { suks.add(k3); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(new int[] { k3 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.remove(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(new int[] { k1 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.clear(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.reset(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.shared(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		final FastIntIterator suksIt = (FastIntIterator) suks.iterator();
		suksIt.next();
		try { suksIt.remove(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		TestContext.assertEquals(14, suksRej);
		TestContext.assertEquals(2, map.size());
		try {
			final FastIntShortMap clonedMap = (FastIntShortMap) map.clone();
			TestContext.assertTrue(clonedMap.keySet() != ks);
			final FastIntSet clonedKs = (FastIntSet) ks.clone();
			final FastIntSet clonedUks = (FastIntSet) uks.clone();
			TestContext.assertTrue(clonedKs.equals(ks));
			TestContext.assertTrue(clonedUks.equals(uks));
			TestContext.assertTrue(clonedKs.add(kAbsent));
			TestContext.assertTrue(clonedUks.add(kAbsent));
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkLongBooleanMapKeySet() {
		final long k1 = Long.MIN_VALUE;
		final long k2 = 0L;
		final long k3 = 0x100000001L;
		final long k4 = Long.MAX_VALUE;
		final long kAbsent = 9999999999L;
		final boolean v1 = true;
		final boolean v2 = false;
		final boolean v3 = true;
		final boolean v4 = false;
		final FastLongBooleanMap sPre = (FastLongBooleanMap) new FastLongBooleanMap().shared();
		sPre.put(k1, v1);
		sPre.put(k2, v2);
		TestContext.assertFalse(sPre.removeAllKeys((FastLongSet) null));
		TestContext.assertFalse(sPre.retainAllKeys((FastLongSet) null));
		TestContext.assertEquals(2, sPre.size());
		final FastLongBooleanMap empty = new FastLongBooleanMap();
		final FastLongSet emptyKs = empty.keySet();
		TestContext.assertTrue(emptyKs == empty.keySet());
		TestContext.assertTrue(emptyKs.isEmpty());
		TestContext.assertEquals(0, emptyKs.size());
		TestContext.assertFalse(emptyKs.contains(k1));
		TestContext.assertEquals(0, emptyKs.toArray().length);
		TestContext.assertFalse(emptyKs.iterator().hasNext());
		TestContext.assertEquals(0, emptyKs.hashCode());
		TestContext.assertEquals("[]", emptyKs.toString());
		TestContext.assertTrue(emptyKs.containsAll((long[]) null));
		TestContext.assertTrue(emptyKs.containsAll(new long[0]));
		TestContext.assertTrue(emptyKs.containsAll((FastLongSet) null));
		TestContext.assertTrue(emptyKs.containsAll(new FastLongSet()));
		TestContext.assertFalse(emptyKs.containsAll(new long[] { k1 }));
		TestContext.assertFalse(emptyKs.containsAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertTrue(emptyKs.equals(new FastLongSet()));
		TestContext.assertFalse(emptyKs.remove(k1));
		TestContext.assertFalse(emptyKs.removeElement(k1));
		TestContext.assertFalse(emptyKs.removeAll(new long[] { k1 }));
		TestContext.assertFalse(emptyKs.removeAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertFalse(emptyKs.retainAll(new FastLongSet(new long[] { k1 })));
		final FastLongBooleanMap map = new FastLongBooleanMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastLongSet ks = map.keySet();
		final FastLongBooleanMap u = (FastLongBooleanMap) map.unmodifiable();
		final FastLongBooleanMap s = (FastLongBooleanMap) map.shared();
		final FastLongBooleanMap su = (FastLongBooleanMap) s.unmodifiable();
		final FastLongSet uks = u.keySet();
		final FastLongSet sks = s.keySet();
		final FastLongSet suks = su.keySet();
		TestContext.assertTrue(ks == map.keySet());
		TestContext.assertTrue(uks == u.keySet());
		TestContext.assertTrue(uks == (FastLongSet) ks.unmodifiable());
		TestContext.assertTrue(sks == s.keySet());
		TestContext.assertTrue(suks == su.keySet());
		TestContext.assertTrue(suks == (FastLongSet) sks.unmodifiable());
		map.put(k4, v4);
		TestContext.assertEquals(4, ks.size());
		TestContext.assertEquals(4, uks.size());
		TestContext.assertEquals(4, sks.size());
		TestContext.assertEquals(4, suks.size());
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(uks.contains(k4));
		TestContext.assertTrue(sks.contains(k4));
		TestContext.assertTrue(suks.contains(k4));
		TestContext.assertFalse(ks.contains(kAbsent));
		TestContext.assertTrue(ks.containsAll(new long[] { k1, k2, k3, k4 }));
		TestContext.assertFalse(ks.containsAll(new long[] { k1, kAbsent }));
		TestContext.assertTrue(ks.containsAll(ks));
		TestContext.assertTrue(ks.containsAll(uks));
		TestContext.assertFalse(ks.containsAll(new FastLongSet(new long[] { k1, kAbsent })));
		TestContext.assertEquals(4, ks.toArray().length);
		final FastLongSet detached = new FastLongSet(ks);
		TestContext.assertEquals(4, detached.size());
		TestContext.assertTrue(ks.equals(ks));
		TestContext.assertFalse(ks.equals(null));
		TestContext.assertFalse(ks.equals("x"));
		TestContext.assertFalse(ks.equals(new FastLongSet(new long[] { k1 })));
		TestContext.assertTrue(ks.equals(detached));
		TestContext.assertTrue(detached.equals(ks));
		TestContext.assertTrue(uks.equals(detached));
		TestContext.assertTrue(detached.equals(uks));
		TestContext.assertTrue(sks.equals(detached));
		TestContext.assertTrue(detached.equals(sks));
		TestContext.assertTrue(suks.equals(detached));
		TestContext.assertTrue(detached.equals(suks));
		TestContext.assertEquals(detached.hashCode(), ks.hashCode());
		TestContext.assertEquals(detached.hashCode(), uks.hashCode());
		TestContext.assertEquals(detached.hashCode(), sks.hashCode());
		TestContext.assertEquals(detached.hashCode(), suks.hashCode());
		TestContext.assertTrue(ks.toString().indexOf('[') == 0);
		TestContext.assertEquals(ks.toString(), uks.toString());
		TestContext.assertEquals(ks.toString(), sks.toString());
		TestContext.assertEquals(ks.toString(), suks.toString());
		final FastLongSet interop = new FastLongSet();
		TestContext.assertTrue(interop.addAll(ks));
		TestContext.assertEquals(4, interop.size());
		TestContext.assertTrue(interop.containsAll(ks));
		interop.add(kAbsent);
		TestContext.assertTrue(interop.retainAll(ks));
		TestContext.assertFalse(interop.contains(kAbsent));
		TestContext.assertTrue(interop.removeAll(ks));
		TestContext.assertTrue(interop.isEmpty());
		TestContext.assertTrue(ks.remove(k4));
		TestContext.assertFalse(ks.remove(k4));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertEquals(3, uks.size());
		TestContext.assertTrue(ks.removeElement(k3));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertEquals(2, sks.size());
		map.put(k3, v3);
		map.put(k4, v4);
		final FastLongIterator ksIt = (FastLongIterator) ks.iterator();
		TestContext.assertTrue(ksIt.hasNext());
		final long itRemKey = ksIt.next();
		ksIt.remove();
		TestContext.assertFalse(map.containsKey(itRemKey));
		TestContext.assertEquals(3, map.size());
		boolean ksDoubleRem = false;
		try { ksIt.remove(); } catch(final IllegalStateException ex) { ksDoubleRem = true; }
		TestContext.assertTrue(ksDoubleRem);
		map.put(itRemKey, v1);
		TestContext.assertTrue(ks.removeAll(new long[] { k4 }));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertTrue(ks.removeAll(new FastLongSet(new long[] { k3 })));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertTrue(ks.retainAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		ks.clear();
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue(uks.isEmpty());
		map.put(k1, v1);
		ks.reset();
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		TestContext.assertTrue(sks.remove(k3));
		TestContext.assertFalse(s.containsKey(k3));
		TestContext.assertTrue(sks.removeElement(k2));
		TestContext.assertFalse(s.containsKey(k2));
		s.put(k2, v2);
		s.put(k3, v3);
		final FastLongIterator sksIt = (FastLongIterator) sks.iterator();
		final long sItRemKey = sksIt.next();
		sksIt.remove();
		TestContext.assertFalse(s.containsKey(sItRemKey));
		TestContext.assertEquals(2, s.size());
		s.put(sItRemKey, v1);
		TestContext.assertTrue(sks.removeAll(new long[] { k3 }));
		TestContext.assertTrue(sks.removeAll(new FastLongSet(new long[] { k2 })));
		s.put(k2, v2);
		TestContext.assertTrue(sks.retainAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertEquals(1, s.size());
		sks.clear();
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		sks.reset();
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertFalse(map.retainAllKeys(ks));
		TestContext.assertFalse(ks.retainAll(ks));
		TestContext.assertFalse(map.retainAllKeys(uks));
		TestContext.assertFalse(s.retainAllKeys(sks));
		TestContext.assertFalse(sks.retainAll(sks));
		TestContext.assertFalse(s.retainAllKeys(suks));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue(map.removeAllKeys(ks));
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertFalse(map.removeAllKeys(ks));
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(ks.removeAll(ks));
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(map.removeAllKeys(uks));
		TestContext.assertTrue(map.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(sks));
		TestContext.assertTrue(s.isEmpty());
		TestContext.assertFalse(s.removeAllKeys(sks));
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(sks.removeAll(sks));
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(suks));
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		int ksRej = 0;
		try { ks.add(k3); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.shared(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		TestContext.assertEquals(6, ksRej);
		int sksRej = 0;
		try { sks.add(k3); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.shared(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		TestContext.assertEquals(6, sksRej);
		int uksRej = 0;
		try { uks.add(k3); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.remove(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(new long[] { k1 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.clear(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.reset(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.shared(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		final FastLongIterator uksIt = (FastLongIterator) uks.iterator();
		uksIt.next();
		try { uksIt.remove(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		TestContext.assertEquals(14, uksRej);
		int suksRej = 0;
		try { suks.add(k3); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.remove(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(new long[] { k1 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.clear(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.reset(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.shared(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		final FastLongIterator suksIt = (FastLongIterator) suks.iterator();
		suksIt.next();
		try { suksIt.remove(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		TestContext.assertEquals(14, suksRej);
		TestContext.assertEquals(2, map.size());
		try {
			final FastLongBooleanMap clonedMap = (FastLongBooleanMap) map.clone();
			TestContext.assertTrue(clonedMap.keySet() != ks);
			final FastLongSet clonedKs = (FastLongSet) ks.clone();
			final FastLongSet clonedUks = (FastLongSet) uks.clone();
			TestContext.assertTrue(clonedKs.equals(ks));
			TestContext.assertTrue(clonedUks.equals(uks));
			TestContext.assertTrue(clonedKs.add(kAbsent));
			TestContext.assertTrue(clonedUks.add(kAbsent));
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkLongByteMapKeySet() {
		final long k1 = Long.MIN_VALUE;
		final long k2 = 0L;
		final long k3 = 0x100000001L;
		final long k4 = Long.MAX_VALUE;
		final long kAbsent = 9999999999L;
		final byte v1 = (byte) -1;
		final byte v2 = (byte) 0;
		final byte v3 = (byte) 42;
		final byte v4 = (byte) 127;
		final FastLongByteMap sPre = (FastLongByteMap) new FastLongByteMap().shared();
		sPre.put(k1, v1);
		sPre.put(k2, v2);
		TestContext.assertFalse(sPre.removeAllKeys((FastLongSet) null));
		TestContext.assertFalse(sPre.retainAllKeys((FastLongSet) null));
		TestContext.assertEquals(2, sPre.size());
		final FastLongByteMap empty = new FastLongByteMap();
		final FastLongSet emptyKs = empty.keySet();
		TestContext.assertTrue(emptyKs == empty.keySet());
		TestContext.assertTrue(emptyKs.isEmpty());
		TestContext.assertEquals(0, emptyKs.size());
		TestContext.assertFalse(emptyKs.contains(k1));
		TestContext.assertEquals(0, emptyKs.toArray().length);
		TestContext.assertFalse(emptyKs.iterator().hasNext());
		TestContext.assertEquals(0, emptyKs.hashCode());
		TestContext.assertEquals("[]", emptyKs.toString());
		TestContext.assertTrue(emptyKs.containsAll((long[]) null));
		TestContext.assertTrue(emptyKs.containsAll(new long[0]));
		TestContext.assertTrue(emptyKs.containsAll((FastLongSet) null));
		TestContext.assertTrue(emptyKs.containsAll(new FastLongSet()));
		TestContext.assertFalse(emptyKs.containsAll(new long[] { k1 }));
		TestContext.assertFalse(emptyKs.containsAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertTrue(emptyKs.equals(new FastLongSet()));
		TestContext.assertFalse(emptyKs.remove(k1));
		TestContext.assertFalse(emptyKs.removeElement(k1));
		TestContext.assertFalse(emptyKs.removeAll(new long[] { k1 }));
		TestContext.assertFalse(emptyKs.removeAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertFalse(emptyKs.retainAll(new FastLongSet(new long[] { k1 })));
		final FastLongByteMap map = new FastLongByteMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastLongSet ks = map.keySet();
		final FastLongByteMap u = (FastLongByteMap) map.unmodifiable();
		final FastLongByteMap s = (FastLongByteMap) map.shared();
		final FastLongByteMap su = (FastLongByteMap) s.unmodifiable();
		final FastLongSet uks = u.keySet();
		final FastLongSet sks = s.keySet();
		final FastLongSet suks = su.keySet();
		TestContext.assertTrue(ks == map.keySet());
		TestContext.assertTrue(uks == u.keySet());
		TestContext.assertTrue(uks == (FastLongSet) ks.unmodifiable());
		TestContext.assertTrue(sks == s.keySet());
		TestContext.assertTrue(suks == su.keySet());
		TestContext.assertTrue(suks == (FastLongSet) sks.unmodifiable());
		map.put(k4, v4);
		TestContext.assertEquals(4, ks.size());
		TestContext.assertEquals(4, uks.size());
		TestContext.assertEquals(4, sks.size());
		TestContext.assertEquals(4, suks.size());
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(uks.contains(k4));
		TestContext.assertTrue(sks.contains(k4));
		TestContext.assertTrue(suks.contains(k4));
		TestContext.assertFalse(ks.contains(kAbsent));
		TestContext.assertTrue(ks.containsAll(new long[] { k1, k2, k3, k4 }));
		TestContext.assertFalse(ks.containsAll(new long[] { k1, kAbsent }));
		TestContext.assertTrue(ks.containsAll(ks));
		TestContext.assertTrue(ks.containsAll(uks));
		TestContext.assertFalse(ks.containsAll(new FastLongSet(new long[] { k1, kAbsent })));
		TestContext.assertEquals(4, ks.toArray().length);
		final FastLongSet detached = new FastLongSet(ks);
		TestContext.assertEquals(4, detached.size());
		TestContext.assertTrue(ks.equals(ks));
		TestContext.assertFalse(ks.equals(null));
		TestContext.assertFalse(ks.equals("x"));
		TestContext.assertFalse(ks.equals(new FastLongSet(new long[] { k1 })));
		TestContext.assertTrue(ks.equals(detached));
		TestContext.assertTrue(detached.equals(ks));
		TestContext.assertTrue(uks.equals(detached));
		TestContext.assertTrue(detached.equals(uks));
		TestContext.assertTrue(sks.equals(detached));
		TestContext.assertTrue(detached.equals(sks));
		TestContext.assertTrue(suks.equals(detached));
		TestContext.assertTrue(detached.equals(suks));
		TestContext.assertEquals(detached.hashCode(), ks.hashCode());
		TestContext.assertEquals(detached.hashCode(), uks.hashCode());
		TestContext.assertEquals(detached.hashCode(), sks.hashCode());
		TestContext.assertEquals(detached.hashCode(), suks.hashCode());
		TestContext.assertTrue(ks.toString().indexOf('[') == 0);
		TestContext.assertEquals(ks.toString(), uks.toString());
		TestContext.assertEquals(ks.toString(), sks.toString());
		TestContext.assertEquals(ks.toString(), suks.toString());
		final FastLongSet interop = new FastLongSet();
		TestContext.assertTrue(interop.addAll(ks));
		TestContext.assertEquals(4, interop.size());
		TestContext.assertTrue(interop.containsAll(ks));
		interop.add(kAbsent);
		TestContext.assertTrue(interop.retainAll(ks));
		TestContext.assertFalse(interop.contains(kAbsent));
		TestContext.assertTrue(interop.removeAll(ks));
		TestContext.assertTrue(interop.isEmpty());
		TestContext.assertTrue(ks.remove(k4));
		TestContext.assertFalse(ks.remove(k4));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertEquals(3, uks.size());
		TestContext.assertTrue(ks.removeElement(k3));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertEquals(2, sks.size());
		map.put(k3, v3);
		map.put(k4, v4);
		final FastLongIterator ksIt = (FastLongIterator) ks.iterator();
		TestContext.assertTrue(ksIt.hasNext());
		final long itRemKey = ksIt.next();
		ksIt.remove();
		TestContext.assertFalse(map.containsKey(itRemKey));
		TestContext.assertEquals(3, map.size());
		boolean ksDoubleRem = false;
		try { ksIt.remove(); } catch(final IllegalStateException ex) { ksDoubleRem = true; }
		TestContext.assertTrue(ksDoubleRem);
		map.put(itRemKey, v1);
		TestContext.assertTrue(ks.removeAll(new long[] { k4 }));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertTrue(ks.removeAll(new FastLongSet(new long[] { k3 })));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertTrue(ks.retainAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		ks.clear();
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue(uks.isEmpty());
		map.put(k1, v1);
		ks.reset();
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		TestContext.assertTrue(sks.remove(k3));
		TestContext.assertFalse(s.containsKey(k3));
		TestContext.assertTrue(sks.removeElement(k2));
		TestContext.assertFalse(s.containsKey(k2));
		s.put(k2, v2);
		s.put(k3, v3);
		final FastLongIterator sksIt = (FastLongIterator) sks.iterator();
		final long sItRemKey = sksIt.next();
		sksIt.remove();
		TestContext.assertFalse(s.containsKey(sItRemKey));
		TestContext.assertEquals(2, s.size());
		s.put(sItRemKey, v1);
		TestContext.assertTrue(sks.removeAll(new long[] { k3 }));
		TestContext.assertTrue(sks.removeAll(new FastLongSet(new long[] { k2 })));
		s.put(k2, v2);
		TestContext.assertTrue(sks.retainAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertEquals(1, s.size());
		sks.clear();
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		sks.reset();
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertFalse(map.retainAllKeys(ks));
		TestContext.assertFalse(ks.retainAll(ks));
		TestContext.assertFalse(map.retainAllKeys(uks));
		TestContext.assertFalse(s.retainAllKeys(sks));
		TestContext.assertFalse(sks.retainAll(sks));
		TestContext.assertFalse(s.retainAllKeys(suks));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue(map.removeAllKeys(ks));
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertFalse(map.removeAllKeys(ks));
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(ks.removeAll(ks));
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(map.removeAllKeys(uks));
		TestContext.assertTrue(map.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(sks));
		TestContext.assertTrue(s.isEmpty());
		TestContext.assertFalse(s.removeAllKeys(sks));
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(sks.removeAll(sks));
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(suks));
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		int ksRej = 0;
		try { ks.add(k3); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.shared(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		TestContext.assertEquals(6, ksRej);
		int sksRej = 0;
		try { sks.add(k3); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.shared(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		TestContext.assertEquals(6, sksRej);
		int uksRej = 0;
		try { uks.add(k3); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.remove(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(new long[] { k1 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.clear(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.reset(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.shared(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		final FastLongIterator uksIt = (FastLongIterator) uks.iterator();
		uksIt.next();
		try { uksIt.remove(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		TestContext.assertEquals(14, uksRej);
		int suksRej = 0;
		try { suks.add(k3); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.remove(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(new long[] { k1 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.clear(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.reset(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.shared(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		final FastLongIterator suksIt = (FastLongIterator) suks.iterator();
		suksIt.next();
		try { suksIt.remove(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		TestContext.assertEquals(14, suksRej);
		TestContext.assertEquals(2, map.size());
		try {
			final FastLongByteMap clonedMap = (FastLongByteMap) map.clone();
			TestContext.assertTrue(clonedMap.keySet() != ks);
			final FastLongSet clonedKs = (FastLongSet) ks.clone();
			final FastLongSet clonedUks = (FastLongSet) uks.clone();
			TestContext.assertTrue(clonedKs.equals(ks));
			TestContext.assertTrue(clonedUks.equals(uks));
			TestContext.assertTrue(clonedKs.add(kAbsent));
			TestContext.assertTrue(clonedUks.add(kAbsent));
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkLongCharMapKeySet() {
		final long k1 = Long.MIN_VALUE;
		final long k2 = 0L;
		final long k3 = 0x100000001L;
		final long k4 = Long.MAX_VALUE;
		final long kAbsent = 9999999999L;
		final char v1 = 'a';
		final char v2 = '\0';
		final char v3 = 'Z';
		final char v4 = (char) 0xFFFF;
		final FastLongCharMap sPre = (FastLongCharMap) new FastLongCharMap().shared();
		sPre.put(k1, v1);
		sPre.put(k2, v2);
		TestContext.assertFalse(sPre.removeAllKeys((FastLongSet) null));
		TestContext.assertFalse(sPre.retainAllKeys((FastLongSet) null));
		TestContext.assertEquals(2, sPre.size());
		final FastLongCharMap empty = new FastLongCharMap();
		final FastLongSet emptyKs = empty.keySet();
		TestContext.assertTrue(emptyKs == empty.keySet());
		TestContext.assertTrue(emptyKs.isEmpty());
		TestContext.assertEquals(0, emptyKs.size());
		TestContext.assertFalse(emptyKs.contains(k1));
		TestContext.assertEquals(0, emptyKs.toArray().length);
		TestContext.assertFalse(emptyKs.iterator().hasNext());
		TestContext.assertEquals(0, emptyKs.hashCode());
		TestContext.assertEquals("[]", emptyKs.toString());
		TestContext.assertTrue(emptyKs.containsAll((long[]) null));
		TestContext.assertTrue(emptyKs.containsAll(new long[0]));
		TestContext.assertTrue(emptyKs.containsAll((FastLongSet) null));
		TestContext.assertTrue(emptyKs.containsAll(new FastLongSet()));
		TestContext.assertFalse(emptyKs.containsAll(new long[] { k1 }));
		TestContext.assertFalse(emptyKs.containsAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertTrue(emptyKs.equals(new FastLongSet()));
		TestContext.assertFalse(emptyKs.remove(k1));
		TestContext.assertFalse(emptyKs.removeElement(k1));
		TestContext.assertFalse(emptyKs.removeAll(new long[] { k1 }));
		TestContext.assertFalse(emptyKs.removeAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertFalse(emptyKs.retainAll(new FastLongSet(new long[] { k1 })));
		final FastLongCharMap map = new FastLongCharMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastLongSet ks = map.keySet();
		final FastLongCharMap u = (FastLongCharMap) map.unmodifiable();
		final FastLongCharMap s = (FastLongCharMap) map.shared();
		final FastLongCharMap su = (FastLongCharMap) s.unmodifiable();
		final FastLongSet uks = u.keySet();
		final FastLongSet sks = s.keySet();
		final FastLongSet suks = su.keySet();
		TestContext.assertTrue(ks == map.keySet());
		TestContext.assertTrue(uks == u.keySet());
		TestContext.assertTrue(uks == (FastLongSet) ks.unmodifiable());
		TestContext.assertTrue(sks == s.keySet());
		TestContext.assertTrue(suks == su.keySet());
		TestContext.assertTrue(suks == (FastLongSet) sks.unmodifiable());
		map.put(k4, v4);
		TestContext.assertEquals(4, ks.size());
		TestContext.assertEquals(4, uks.size());
		TestContext.assertEquals(4, sks.size());
		TestContext.assertEquals(4, suks.size());
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(uks.contains(k4));
		TestContext.assertTrue(sks.contains(k4));
		TestContext.assertTrue(suks.contains(k4));
		TestContext.assertFalse(ks.contains(kAbsent));
		TestContext.assertTrue(ks.containsAll(new long[] { k1, k2, k3, k4 }));
		TestContext.assertFalse(ks.containsAll(new long[] { k1, kAbsent }));
		TestContext.assertTrue(ks.containsAll(ks));
		TestContext.assertTrue(ks.containsAll(uks));
		TestContext.assertFalse(ks.containsAll(new FastLongSet(new long[] { k1, kAbsent })));
		TestContext.assertEquals(4, ks.toArray().length);
		final FastLongSet detached = new FastLongSet(ks);
		TestContext.assertEquals(4, detached.size());
		TestContext.assertTrue(ks.equals(ks));
		TestContext.assertFalse(ks.equals(null));
		TestContext.assertFalse(ks.equals("x"));
		TestContext.assertFalse(ks.equals(new FastLongSet(new long[] { k1 })));
		TestContext.assertTrue(ks.equals(detached));
		TestContext.assertTrue(detached.equals(ks));
		TestContext.assertTrue(uks.equals(detached));
		TestContext.assertTrue(detached.equals(uks));
		TestContext.assertTrue(sks.equals(detached));
		TestContext.assertTrue(detached.equals(sks));
		TestContext.assertTrue(suks.equals(detached));
		TestContext.assertTrue(detached.equals(suks));
		TestContext.assertEquals(detached.hashCode(), ks.hashCode());
		TestContext.assertEquals(detached.hashCode(), uks.hashCode());
		TestContext.assertEquals(detached.hashCode(), sks.hashCode());
		TestContext.assertEquals(detached.hashCode(), suks.hashCode());
		TestContext.assertTrue(ks.toString().indexOf('[') == 0);
		TestContext.assertEquals(ks.toString(), uks.toString());
		TestContext.assertEquals(ks.toString(), sks.toString());
		TestContext.assertEquals(ks.toString(), suks.toString());
		final FastLongSet interop = new FastLongSet();
		TestContext.assertTrue(interop.addAll(ks));
		TestContext.assertEquals(4, interop.size());
		TestContext.assertTrue(interop.containsAll(ks));
		interop.add(kAbsent);
		TestContext.assertTrue(interop.retainAll(ks));
		TestContext.assertFalse(interop.contains(kAbsent));
		TestContext.assertTrue(interop.removeAll(ks));
		TestContext.assertTrue(interop.isEmpty());
		TestContext.assertTrue(ks.remove(k4));
		TestContext.assertFalse(ks.remove(k4));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertEquals(3, uks.size());
		TestContext.assertTrue(ks.removeElement(k3));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertEquals(2, sks.size());
		map.put(k3, v3);
		map.put(k4, v4);
		final FastLongIterator ksIt = (FastLongIterator) ks.iterator();
		TestContext.assertTrue(ksIt.hasNext());
		final long itRemKey = ksIt.next();
		ksIt.remove();
		TestContext.assertFalse(map.containsKey(itRemKey));
		TestContext.assertEquals(3, map.size());
		boolean ksDoubleRem = false;
		try { ksIt.remove(); } catch(final IllegalStateException ex) { ksDoubleRem = true; }
		TestContext.assertTrue(ksDoubleRem);
		map.put(itRemKey, v1);
		TestContext.assertTrue(ks.removeAll(new long[] { k4 }));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertTrue(ks.removeAll(new FastLongSet(new long[] { k3 })));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertTrue(ks.retainAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		ks.clear();
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue(uks.isEmpty());
		map.put(k1, v1);
		ks.reset();
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		TestContext.assertTrue(sks.remove(k3));
		TestContext.assertFalse(s.containsKey(k3));
		TestContext.assertTrue(sks.removeElement(k2));
		TestContext.assertFalse(s.containsKey(k2));
		s.put(k2, v2);
		s.put(k3, v3);
		final FastLongIterator sksIt = (FastLongIterator) sks.iterator();
		final long sItRemKey = sksIt.next();
		sksIt.remove();
		TestContext.assertFalse(s.containsKey(sItRemKey));
		TestContext.assertEquals(2, s.size());
		s.put(sItRemKey, v1);
		TestContext.assertTrue(sks.removeAll(new long[] { k3 }));
		TestContext.assertTrue(sks.removeAll(new FastLongSet(new long[] { k2 })));
		s.put(k2, v2);
		TestContext.assertTrue(sks.retainAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertEquals(1, s.size());
		sks.clear();
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		sks.reset();
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertFalse(map.retainAllKeys(ks));
		TestContext.assertFalse(ks.retainAll(ks));
		TestContext.assertFalse(map.retainAllKeys(uks));
		TestContext.assertFalse(s.retainAllKeys(sks));
		TestContext.assertFalse(sks.retainAll(sks));
		TestContext.assertFalse(s.retainAllKeys(suks));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue(map.removeAllKeys(ks));
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertFalse(map.removeAllKeys(ks));
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(ks.removeAll(ks));
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(map.removeAllKeys(uks));
		TestContext.assertTrue(map.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(sks));
		TestContext.assertTrue(s.isEmpty());
		TestContext.assertFalse(s.removeAllKeys(sks));
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(sks.removeAll(sks));
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(suks));
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		int ksRej = 0;
		try { ks.add(k3); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.shared(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		TestContext.assertEquals(6, ksRej);
		int sksRej = 0;
		try { sks.add(k3); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.shared(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		TestContext.assertEquals(6, sksRej);
		int uksRej = 0;
		try { uks.add(k3); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.remove(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(new long[] { k1 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.clear(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.reset(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.shared(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		final FastLongIterator uksIt = (FastLongIterator) uks.iterator();
		uksIt.next();
		try { uksIt.remove(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		TestContext.assertEquals(14, uksRej);
		int suksRej = 0;
		try { suks.add(k3); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.remove(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(new long[] { k1 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.clear(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.reset(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.shared(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		final FastLongIterator suksIt = (FastLongIterator) suks.iterator();
		suksIt.next();
		try { suksIt.remove(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		TestContext.assertEquals(14, suksRej);
		TestContext.assertEquals(2, map.size());
		try {
			final FastLongCharMap clonedMap = (FastLongCharMap) map.clone();
			TestContext.assertTrue(clonedMap.keySet() != ks);
			final FastLongSet clonedKs = (FastLongSet) ks.clone();
			final FastLongSet clonedUks = (FastLongSet) uks.clone();
			TestContext.assertTrue(clonedKs.equals(ks));
			TestContext.assertTrue(clonedUks.equals(uks));
			TestContext.assertTrue(clonedKs.add(kAbsent));
			TestContext.assertTrue(clonedUks.add(kAbsent));
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkLongDoubleMapKeySet() {
		final long k1 = Long.MIN_VALUE;
		final long k2 = 0L;
		final long k3 = 0x100000001L;
		final long k4 = Long.MAX_VALUE;
		final long kAbsent = 9999999999L;
		final double v1 = 1.25d;
		final double v2 = -2.5d;
		final double v3 = 0.0d;
		final double v4 = 9.75d;
		final FastLongDoubleMap sPre = (FastLongDoubleMap) new FastLongDoubleMap().shared();
		sPre.put(k1, v1);
		sPre.put(k2, v2);
		TestContext.assertFalse(sPre.removeAllKeys((FastLongSet) null));
		TestContext.assertFalse(sPre.retainAllKeys((FastLongSet) null));
		TestContext.assertEquals(2, sPre.size());
		final FastLongDoubleMap empty = new FastLongDoubleMap();
		final FastLongSet emptyKs = empty.keySet();
		TestContext.assertTrue(emptyKs == empty.keySet());
		TestContext.assertTrue(emptyKs.isEmpty());
		TestContext.assertEquals(0, emptyKs.size());
		TestContext.assertFalse(emptyKs.contains(k1));
		TestContext.assertEquals(0, emptyKs.toArray().length);
		TestContext.assertFalse(emptyKs.iterator().hasNext());
		TestContext.assertEquals(0, emptyKs.hashCode());
		TestContext.assertEquals("[]", emptyKs.toString());
		TestContext.assertTrue(emptyKs.containsAll((long[]) null));
		TestContext.assertTrue(emptyKs.containsAll(new long[0]));
		TestContext.assertTrue(emptyKs.containsAll((FastLongSet) null));
		TestContext.assertTrue(emptyKs.containsAll(new FastLongSet()));
		TestContext.assertFalse(emptyKs.containsAll(new long[] { k1 }));
		TestContext.assertFalse(emptyKs.containsAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertTrue(emptyKs.equals(new FastLongSet()));
		TestContext.assertFalse(emptyKs.remove(k1));
		TestContext.assertFalse(emptyKs.removeElement(k1));
		TestContext.assertFalse(emptyKs.removeAll(new long[] { k1 }));
		TestContext.assertFalse(emptyKs.removeAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertFalse(emptyKs.retainAll(new FastLongSet(new long[] { k1 })));
		final FastLongDoubleMap map = new FastLongDoubleMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastLongSet ks = map.keySet();
		final FastLongDoubleMap u = (FastLongDoubleMap) map.unmodifiable();
		final FastLongDoubleMap s = (FastLongDoubleMap) map.shared();
		final FastLongDoubleMap su = (FastLongDoubleMap) s.unmodifiable();
		final FastLongSet uks = u.keySet();
		final FastLongSet sks = s.keySet();
		final FastLongSet suks = su.keySet();
		TestContext.assertTrue(ks == map.keySet());
		TestContext.assertTrue(uks == u.keySet());
		TestContext.assertTrue(uks == (FastLongSet) ks.unmodifiable());
		TestContext.assertTrue(sks == s.keySet());
		TestContext.assertTrue(suks == su.keySet());
		TestContext.assertTrue(suks == (FastLongSet) sks.unmodifiable());
		map.put(k4, v4);
		TestContext.assertEquals(4, ks.size());
		TestContext.assertEquals(4, uks.size());
		TestContext.assertEquals(4, sks.size());
		TestContext.assertEquals(4, suks.size());
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(uks.contains(k4));
		TestContext.assertTrue(sks.contains(k4));
		TestContext.assertTrue(suks.contains(k4));
		TestContext.assertFalse(ks.contains(kAbsent));
		TestContext.assertTrue(ks.containsAll(new long[] { k1, k2, k3, k4 }));
		TestContext.assertFalse(ks.containsAll(new long[] { k1, kAbsent }));
		TestContext.assertTrue(ks.containsAll(ks));
		TestContext.assertTrue(ks.containsAll(uks));
		TestContext.assertFalse(ks.containsAll(new FastLongSet(new long[] { k1, kAbsent })));
		TestContext.assertEquals(4, ks.toArray().length);
		final FastLongSet detached = new FastLongSet(ks);
		TestContext.assertEquals(4, detached.size());
		TestContext.assertTrue(ks.equals(ks));
		TestContext.assertFalse(ks.equals(null));
		TestContext.assertFalse(ks.equals("x"));
		TestContext.assertFalse(ks.equals(new FastLongSet(new long[] { k1 })));
		TestContext.assertTrue(ks.equals(detached));
		TestContext.assertTrue(detached.equals(ks));
		TestContext.assertTrue(uks.equals(detached));
		TestContext.assertTrue(detached.equals(uks));
		TestContext.assertTrue(sks.equals(detached));
		TestContext.assertTrue(detached.equals(sks));
		TestContext.assertTrue(suks.equals(detached));
		TestContext.assertTrue(detached.equals(suks));
		TestContext.assertEquals(detached.hashCode(), ks.hashCode());
		TestContext.assertEquals(detached.hashCode(), uks.hashCode());
		TestContext.assertEquals(detached.hashCode(), sks.hashCode());
		TestContext.assertEquals(detached.hashCode(), suks.hashCode());
		TestContext.assertTrue(ks.toString().indexOf('[') == 0);
		TestContext.assertEquals(ks.toString(), uks.toString());
		TestContext.assertEquals(ks.toString(), sks.toString());
		TestContext.assertEquals(ks.toString(), suks.toString());
		final FastLongSet interop = new FastLongSet();
		TestContext.assertTrue(interop.addAll(ks));
		TestContext.assertEquals(4, interop.size());
		TestContext.assertTrue(interop.containsAll(ks));
		interop.add(kAbsent);
		TestContext.assertTrue(interop.retainAll(ks));
		TestContext.assertFalse(interop.contains(kAbsent));
		TestContext.assertTrue(interop.removeAll(ks));
		TestContext.assertTrue(interop.isEmpty());
		TestContext.assertTrue(ks.remove(k4));
		TestContext.assertFalse(ks.remove(k4));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertEquals(3, uks.size());
		TestContext.assertTrue(ks.removeElement(k3));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertEquals(2, sks.size());
		map.put(k3, v3);
		map.put(k4, v4);
		final FastLongIterator ksIt = (FastLongIterator) ks.iterator();
		TestContext.assertTrue(ksIt.hasNext());
		final long itRemKey = ksIt.next();
		ksIt.remove();
		TestContext.assertFalse(map.containsKey(itRemKey));
		TestContext.assertEquals(3, map.size());
		boolean ksDoubleRem = false;
		try { ksIt.remove(); } catch(final IllegalStateException ex) { ksDoubleRem = true; }
		TestContext.assertTrue(ksDoubleRem);
		map.put(itRemKey, v1);
		TestContext.assertTrue(ks.removeAll(new long[] { k4 }));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertTrue(ks.removeAll(new FastLongSet(new long[] { k3 })));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertTrue(ks.retainAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		ks.clear();
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue(uks.isEmpty());
		map.put(k1, v1);
		ks.reset();
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		TestContext.assertTrue(sks.remove(k3));
		TestContext.assertFalse(s.containsKey(k3));
		TestContext.assertTrue(sks.removeElement(k2));
		TestContext.assertFalse(s.containsKey(k2));
		s.put(k2, v2);
		s.put(k3, v3);
		final FastLongIterator sksIt = (FastLongIterator) sks.iterator();
		final long sItRemKey = sksIt.next();
		sksIt.remove();
		TestContext.assertFalse(s.containsKey(sItRemKey));
		TestContext.assertEquals(2, s.size());
		s.put(sItRemKey, v1);
		TestContext.assertTrue(sks.removeAll(new long[] { k3 }));
		TestContext.assertTrue(sks.removeAll(new FastLongSet(new long[] { k2 })));
		s.put(k2, v2);
		TestContext.assertTrue(sks.retainAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertEquals(1, s.size());
		sks.clear();
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		sks.reset();
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertFalse(map.retainAllKeys(ks));
		TestContext.assertFalse(ks.retainAll(ks));
		TestContext.assertFalse(map.retainAllKeys(uks));
		TestContext.assertFalse(s.retainAllKeys(sks));
		TestContext.assertFalse(sks.retainAll(sks));
		TestContext.assertFalse(s.retainAllKeys(suks));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue(map.removeAllKeys(ks));
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertFalse(map.removeAllKeys(ks));
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(ks.removeAll(ks));
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(map.removeAllKeys(uks));
		TestContext.assertTrue(map.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(sks));
		TestContext.assertTrue(s.isEmpty());
		TestContext.assertFalse(s.removeAllKeys(sks));
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(sks.removeAll(sks));
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(suks));
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		int ksRej = 0;
		try { ks.add(k3); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.shared(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		TestContext.assertEquals(6, ksRej);
		int sksRej = 0;
		try { sks.add(k3); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.shared(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		TestContext.assertEquals(6, sksRej);
		int uksRej = 0;
		try { uks.add(k3); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.remove(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(new long[] { k1 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.clear(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.reset(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.shared(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		final FastLongIterator uksIt = (FastLongIterator) uks.iterator();
		uksIt.next();
		try { uksIt.remove(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		TestContext.assertEquals(14, uksRej);
		int suksRej = 0;
		try { suks.add(k3); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.remove(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(new long[] { k1 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.clear(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.reset(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.shared(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		final FastLongIterator suksIt = (FastLongIterator) suks.iterator();
		suksIt.next();
		try { suksIt.remove(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		TestContext.assertEquals(14, suksRej);
		TestContext.assertEquals(2, map.size());
		try {
			final FastLongDoubleMap clonedMap = (FastLongDoubleMap) map.clone();
			TestContext.assertTrue(clonedMap.keySet() != ks);
			final FastLongSet clonedKs = (FastLongSet) ks.clone();
			final FastLongSet clonedUks = (FastLongSet) uks.clone();
			TestContext.assertTrue(clonedKs.equals(ks));
			TestContext.assertTrue(clonedUks.equals(uks));
			TestContext.assertTrue(clonedKs.add(kAbsent));
			TestContext.assertTrue(clonedUks.add(kAbsent));
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkLongFloatMapKeySet() {
		final long k1 = Long.MIN_VALUE;
		final long k2 = 0L;
		final long k3 = 0x100000001L;
		final long k4 = Long.MAX_VALUE;
		final long kAbsent = 9999999999L;
		final float v1 = 1.5f;
		final float v2 = -3.25f;
		final float v3 = 0.0f;
		final float v4 = 8.5f;
		final FastLongFloatMap sPre = (FastLongFloatMap) new FastLongFloatMap().shared();
		sPre.put(k1, v1);
		sPre.put(k2, v2);
		TestContext.assertFalse(sPre.removeAllKeys((FastLongSet) null));
		TestContext.assertFalse(sPre.retainAllKeys((FastLongSet) null));
		TestContext.assertEquals(2, sPre.size());
		final FastLongFloatMap empty = new FastLongFloatMap();
		final FastLongSet emptyKs = empty.keySet();
		TestContext.assertTrue(emptyKs == empty.keySet());
		TestContext.assertTrue(emptyKs.isEmpty());
		TestContext.assertEquals(0, emptyKs.size());
		TestContext.assertFalse(emptyKs.contains(k1));
		TestContext.assertEquals(0, emptyKs.toArray().length);
		TestContext.assertFalse(emptyKs.iterator().hasNext());
		TestContext.assertEquals(0, emptyKs.hashCode());
		TestContext.assertEquals("[]", emptyKs.toString());
		TestContext.assertTrue(emptyKs.containsAll((long[]) null));
		TestContext.assertTrue(emptyKs.containsAll(new long[0]));
		TestContext.assertTrue(emptyKs.containsAll((FastLongSet) null));
		TestContext.assertTrue(emptyKs.containsAll(new FastLongSet()));
		TestContext.assertFalse(emptyKs.containsAll(new long[] { k1 }));
		TestContext.assertFalse(emptyKs.containsAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertTrue(emptyKs.equals(new FastLongSet()));
		TestContext.assertFalse(emptyKs.remove(k1));
		TestContext.assertFalse(emptyKs.removeElement(k1));
		TestContext.assertFalse(emptyKs.removeAll(new long[] { k1 }));
		TestContext.assertFalse(emptyKs.removeAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertFalse(emptyKs.retainAll(new FastLongSet(new long[] { k1 })));
		final FastLongFloatMap map = new FastLongFloatMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastLongSet ks = map.keySet();
		final FastLongFloatMap u = (FastLongFloatMap) map.unmodifiable();
		final FastLongFloatMap s = (FastLongFloatMap) map.shared();
		final FastLongFloatMap su = (FastLongFloatMap) s.unmodifiable();
		final FastLongSet uks = u.keySet();
		final FastLongSet sks = s.keySet();
		final FastLongSet suks = su.keySet();
		TestContext.assertTrue(ks == map.keySet());
		TestContext.assertTrue(uks == u.keySet());
		TestContext.assertTrue(uks == (FastLongSet) ks.unmodifiable());
		TestContext.assertTrue(sks == s.keySet());
		TestContext.assertTrue(suks == su.keySet());
		TestContext.assertTrue(suks == (FastLongSet) sks.unmodifiable());
		map.put(k4, v4);
		TestContext.assertEquals(4, ks.size());
		TestContext.assertEquals(4, uks.size());
		TestContext.assertEquals(4, sks.size());
		TestContext.assertEquals(4, suks.size());
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(uks.contains(k4));
		TestContext.assertTrue(sks.contains(k4));
		TestContext.assertTrue(suks.contains(k4));
		TestContext.assertFalse(ks.contains(kAbsent));
		TestContext.assertTrue(ks.containsAll(new long[] { k1, k2, k3, k4 }));
		TestContext.assertFalse(ks.containsAll(new long[] { k1, kAbsent }));
		TestContext.assertTrue(ks.containsAll(ks));
		TestContext.assertTrue(ks.containsAll(uks));
		TestContext.assertFalse(ks.containsAll(new FastLongSet(new long[] { k1, kAbsent })));
		TestContext.assertEquals(4, ks.toArray().length);
		final FastLongSet detached = new FastLongSet(ks);
		TestContext.assertEquals(4, detached.size());
		TestContext.assertTrue(ks.equals(ks));
		TestContext.assertFalse(ks.equals(null));
		TestContext.assertFalse(ks.equals("x"));
		TestContext.assertFalse(ks.equals(new FastLongSet(new long[] { k1 })));
		TestContext.assertTrue(ks.equals(detached));
		TestContext.assertTrue(detached.equals(ks));
		TestContext.assertTrue(uks.equals(detached));
		TestContext.assertTrue(detached.equals(uks));
		TestContext.assertTrue(sks.equals(detached));
		TestContext.assertTrue(detached.equals(sks));
		TestContext.assertTrue(suks.equals(detached));
		TestContext.assertTrue(detached.equals(suks));
		TestContext.assertEquals(detached.hashCode(), ks.hashCode());
		TestContext.assertEquals(detached.hashCode(), uks.hashCode());
		TestContext.assertEquals(detached.hashCode(), sks.hashCode());
		TestContext.assertEquals(detached.hashCode(), suks.hashCode());
		TestContext.assertTrue(ks.toString().indexOf('[') == 0);
		TestContext.assertEquals(ks.toString(), uks.toString());
		TestContext.assertEquals(ks.toString(), sks.toString());
		TestContext.assertEquals(ks.toString(), suks.toString());
		final FastLongSet interop = new FastLongSet();
		TestContext.assertTrue(interop.addAll(ks));
		TestContext.assertEquals(4, interop.size());
		TestContext.assertTrue(interop.containsAll(ks));
		interop.add(kAbsent);
		TestContext.assertTrue(interop.retainAll(ks));
		TestContext.assertFalse(interop.contains(kAbsent));
		TestContext.assertTrue(interop.removeAll(ks));
		TestContext.assertTrue(interop.isEmpty());
		TestContext.assertTrue(ks.remove(k4));
		TestContext.assertFalse(ks.remove(k4));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertEquals(3, uks.size());
		TestContext.assertTrue(ks.removeElement(k3));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertEquals(2, sks.size());
		map.put(k3, v3);
		map.put(k4, v4);
		final FastLongIterator ksIt = (FastLongIterator) ks.iterator();
		TestContext.assertTrue(ksIt.hasNext());
		final long itRemKey = ksIt.next();
		ksIt.remove();
		TestContext.assertFalse(map.containsKey(itRemKey));
		TestContext.assertEquals(3, map.size());
		boolean ksDoubleRem = false;
		try { ksIt.remove(); } catch(final IllegalStateException ex) { ksDoubleRem = true; }
		TestContext.assertTrue(ksDoubleRem);
		map.put(itRemKey, v1);
		TestContext.assertTrue(ks.removeAll(new long[] { k4 }));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertTrue(ks.removeAll(new FastLongSet(new long[] { k3 })));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertTrue(ks.retainAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		ks.clear();
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue(uks.isEmpty());
		map.put(k1, v1);
		ks.reset();
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		TestContext.assertTrue(sks.remove(k3));
		TestContext.assertFalse(s.containsKey(k3));
		TestContext.assertTrue(sks.removeElement(k2));
		TestContext.assertFalse(s.containsKey(k2));
		s.put(k2, v2);
		s.put(k3, v3);
		final FastLongIterator sksIt = (FastLongIterator) sks.iterator();
		final long sItRemKey = sksIt.next();
		sksIt.remove();
		TestContext.assertFalse(s.containsKey(sItRemKey));
		TestContext.assertEquals(2, s.size());
		s.put(sItRemKey, v1);
		TestContext.assertTrue(sks.removeAll(new long[] { k3 }));
		TestContext.assertTrue(sks.removeAll(new FastLongSet(new long[] { k2 })));
		s.put(k2, v2);
		TestContext.assertTrue(sks.retainAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertEquals(1, s.size());
		sks.clear();
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		sks.reset();
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertFalse(map.retainAllKeys(ks));
		TestContext.assertFalse(ks.retainAll(ks));
		TestContext.assertFalse(map.retainAllKeys(uks));
		TestContext.assertFalse(s.retainAllKeys(sks));
		TestContext.assertFalse(sks.retainAll(sks));
		TestContext.assertFalse(s.retainAllKeys(suks));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue(map.removeAllKeys(ks));
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertFalse(map.removeAllKeys(ks));
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(ks.removeAll(ks));
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(map.removeAllKeys(uks));
		TestContext.assertTrue(map.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(sks));
		TestContext.assertTrue(s.isEmpty());
		TestContext.assertFalse(s.removeAllKeys(sks));
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(sks.removeAll(sks));
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(suks));
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		int ksRej = 0;
		try { ks.add(k3); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.shared(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		TestContext.assertEquals(6, ksRej);
		int sksRej = 0;
		try { sks.add(k3); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.shared(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		TestContext.assertEquals(6, sksRej);
		int uksRej = 0;
		try { uks.add(k3); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.remove(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(new long[] { k1 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.clear(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.reset(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.shared(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		final FastLongIterator uksIt = (FastLongIterator) uks.iterator();
		uksIt.next();
		try { uksIt.remove(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		TestContext.assertEquals(14, uksRej);
		int suksRej = 0;
		try { suks.add(k3); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.remove(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(new long[] { k1 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.clear(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.reset(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.shared(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		final FastLongIterator suksIt = (FastLongIterator) suks.iterator();
		suksIt.next();
		try { suksIt.remove(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		TestContext.assertEquals(14, suksRej);
		TestContext.assertEquals(2, map.size());
		try {
			final FastLongFloatMap clonedMap = (FastLongFloatMap) map.clone();
			TestContext.assertTrue(clonedMap.keySet() != ks);
			final FastLongSet clonedKs = (FastLongSet) ks.clone();
			final FastLongSet clonedUks = (FastLongSet) uks.clone();
			TestContext.assertTrue(clonedKs.equals(ks));
			TestContext.assertTrue(clonedUks.equals(uks));
			TestContext.assertTrue(clonedKs.add(kAbsent));
			TestContext.assertTrue(clonedUks.add(kAbsent));
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkLongIntMapKeySet() {
		final long k1 = Long.MIN_VALUE;
		final long k2 = 0L;
		final long k3 = 0x100000001L;
		final long k4 = Long.MAX_VALUE;
		final long kAbsent = 9999999999L;
		final int v1 = Integer.MIN_VALUE;
		final int v2 = 0;
		final int v3 = 7;
		final int v4 = Integer.MAX_VALUE;
		final FastLongIntMap sPre = (FastLongIntMap) new FastLongIntMap().shared();
		sPre.put(k1, v1);
		sPre.put(k2, v2);
		TestContext.assertFalse(sPre.removeAllKeys((FastLongSet) null));
		TestContext.assertFalse(sPre.retainAllKeys((FastLongSet) null));
		TestContext.assertEquals(2, sPre.size());
		final FastLongIntMap empty = new FastLongIntMap();
		final FastLongSet emptyKs = empty.keySet();
		TestContext.assertTrue(emptyKs == empty.keySet());
		TestContext.assertTrue(emptyKs.isEmpty());
		TestContext.assertEquals(0, emptyKs.size());
		TestContext.assertFalse(emptyKs.contains(k1));
		TestContext.assertEquals(0, emptyKs.toArray().length);
		TestContext.assertFalse(emptyKs.iterator().hasNext());
		TestContext.assertEquals(0, emptyKs.hashCode());
		TestContext.assertEquals("[]", emptyKs.toString());
		TestContext.assertTrue(emptyKs.containsAll((long[]) null));
		TestContext.assertTrue(emptyKs.containsAll(new long[0]));
		TestContext.assertTrue(emptyKs.containsAll((FastLongSet) null));
		TestContext.assertTrue(emptyKs.containsAll(new FastLongSet()));
		TestContext.assertFalse(emptyKs.containsAll(new long[] { k1 }));
		TestContext.assertFalse(emptyKs.containsAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertTrue(emptyKs.equals(new FastLongSet()));
		TestContext.assertFalse(emptyKs.remove(k1));
		TestContext.assertFalse(emptyKs.removeElement(k1));
		TestContext.assertFalse(emptyKs.removeAll(new long[] { k1 }));
		TestContext.assertFalse(emptyKs.removeAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertFalse(emptyKs.retainAll(new FastLongSet(new long[] { k1 })));
		final FastLongIntMap map = new FastLongIntMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastLongSet ks = map.keySet();
		final FastLongIntMap u = (FastLongIntMap) map.unmodifiable();
		final FastLongIntMap s = (FastLongIntMap) map.shared();
		final FastLongIntMap su = (FastLongIntMap) s.unmodifiable();
		final FastLongSet uks = u.keySet();
		final FastLongSet sks = s.keySet();
		final FastLongSet suks = su.keySet();
		TestContext.assertTrue(ks == map.keySet());
		TestContext.assertTrue(uks == u.keySet());
		TestContext.assertTrue(uks == (FastLongSet) ks.unmodifiable());
		TestContext.assertTrue(sks == s.keySet());
		TestContext.assertTrue(suks == su.keySet());
		TestContext.assertTrue(suks == (FastLongSet) sks.unmodifiable());
		map.put(k4, v4);
		TestContext.assertEquals(4, ks.size());
		TestContext.assertEquals(4, uks.size());
		TestContext.assertEquals(4, sks.size());
		TestContext.assertEquals(4, suks.size());
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(uks.contains(k4));
		TestContext.assertTrue(sks.contains(k4));
		TestContext.assertTrue(suks.contains(k4));
		TestContext.assertFalse(ks.contains(kAbsent));
		TestContext.assertTrue(ks.containsAll(new long[] { k1, k2, k3, k4 }));
		TestContext.assertFalse(ks.containsAll(new long[] { k1, kAbsent }));
		TestContext.assertTrue(ks.containsAll(ks));
		TestContext.assertTrue(ks.containsAll(uks));
		TestContext.assertFalse(ks.containsAll(new FastLongSet(new long[] { k1, kAbsent })));
		TestContext.assertEquals(4, ks.toArray().length);
		final FastLongSet detached = new FastLongSet(ks);
		TestContext.assertEquals(4, detached.size());
		TestContext.assertTrue(ks.equals(ks));
		TestContext.assertFalse(ks.equals(null));
		TestContext.assertFalse(ks.equals("x"));
		TestContext.assertFalse(ks.equals(new FastLongSet(new long[] { k1 })));
		TestContext.assertTrue(ks.equals(detached));
		TestContext.assertTrue(detached.equals(ks));
		TestContext.assertTrue(uks.equals(detached));
		TestContext.assertTrue(detached.equals(uks));
		TestContext.assertTrue(sks.equals(detached));
		TestContext.assertTrue(detached.equals(sks));
		TestContext.assertTrue(suks.equals(detached));
		TestContext.assertTrue(detached.equals(suks));
		TestContext.assertEquals(detached.hashCode(), ks.hashCode());
		TestContext.assertEquals(detached.hashCode(), uks.hashCode());
		TestContext.assertEquals(detached.hashCode(), sks.hashCode());
		TestContext.assertEquals(detached.hashCode(), suks.hashCode());
		TestContext.assertTrue(ks.toString().indexOf('[') == 0);
		TestContext.assertEquals(ks.toString(), uks.toString());
		TestContext.assertEquals(ks.toString(), sks.toString());
		TestContext.assertEquals(ks.toString(), suks.toString());
		final FastLongSet interop = new FastLongSet();
		TestContext.assertTrue(interop.addAll(ks));
		TestContext.assertEquals(4, interop.size());
		TestContext.assertTrue(interop.containsAll(ks));
		interop.add(kAbsent);
		TestContext.assertTrue(interop.retainAll(ks));
		TestContext.assertFalse(interop.contains(kAbsent));
		TestContext.assertTrue(interop.removeAll(ks));
		TestContext.assertTrue(interop.isEmpty());
		TestContext.assertTrue(ks.remove(k4));
		TestContext.assertFalse(ks.remove(k4));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertEquals(3, uks.size());
		TestContext.assertTrue(ks.removeElement(k3));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertEquals(2, sks.size());
		map.put(k3, v3);
		map.put(k4, v4);
		final FastLongIterator ksIt = (FastLongIterator) ks.iterator();
		TestContext.assertTrue(ksIt.hasNext());
		final long itRemKey = ksIt.next();
		ksIt.remove();
		TestContext.assertFalse(map.containsKey(itRemKey));
		TestContext.assertEquals(3, map.size());
		boolean ksDoubleRem = false;
		try { ksIt.remove(); } catch(final IllegalStateException ex) { ksDoubleRem = true; }
		TestContext.assertTrue(ksDoubleRem);
		map.put(itRemKey, v1);
		TestContext.assertTrue(ks.removeAll(new long[] { k4 }));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertTrue(ks.removeAll(new FastLongSet(new long[] { k3 })));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertTrue(ks.retainAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		ks.clear();
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue(uks.isEmpty());
		map.put(k1, v1);
		ks.reset();
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		TestContext.assertTrue(sks.remove(k3));
		TestContext.assertFalse(s.containsKey(k3));
		TestContext.assertTrue(sks.removeElement(k2));
		TestContext.assertFalse(s.containsKey(k2));
		s.put(k2, v2);
		s.put(k3, v3);
		final FastLongIterator sksIt = (FastLongIterator) sks.iterator();
		final long sItRemKey = sksIt.next();
		sksIt.remove();
		TestContext.assertFalse(s.containsKey(sItRemKey));
		TestContext.assertEquals(2, s.size());
		s.put(sItRemKey, v1);
		TestContext.assertTrue(sks.removeAll(new long[] { k3 }));
		TestContext.assertTrue(sks.removeAll(new FastLongSet(new long[] { k2 })));
		s.put(k2, v2);
		TestContext.assertTrue(sks.retainAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertEquals(1, s.size());
		sks.clear();
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		sks.reset();
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertFalse(map.retainAllKeys(ks));
		TestContext.assertFalse(ks.retainAll(ks));
		TestContext.assertFalse(map.retainAllKeys(uks));
		TestContext.assertFalse(s.retainAllKeys(sks));
		TestContext.assertFalse(sks.retainAll(sks));
		TestContext.assertFalse(s.retainAllKeys(suks));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue(map.removeAllKeys(ks));
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertFalse(map.removeAllKeys(ks));
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(ks.removeAll(ks));
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(map.removeAllKeys(uks));
		TestContext.assertTrue(map.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(sks));
		TestContext.assertTrue(s.isEmpty());
		TestContext.assertFalse(s.removeAllKeys(sks));
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(sks.removeAll(sks));
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(suks));
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		int ksRej = 0;
		try { ks.add(k3); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.shared(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		TestContext.assertEquals(6, ksRej);
		int sksRej = 0;
		try { sks.add(k3); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.shared(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		TestContext.assertEquals(6, sksRej);
		int uksRej = 0;
		try { uks.add(k3); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.remove(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(new long[] { k1 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.clear(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.reset(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.shared(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		final FastLongIterator uksIt = (FastLongIterator) uks.iterator();
		uksIt.next();
		try { uksIt.remove(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		TestContext.assertEquals(14, uksRej);
		int suksRej = 0;
		try { suks.add(k3); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.remove(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(new long[] { k1 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.clear(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.reset(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.shared(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		final FastLongIterator suksIt = (FastLongIterator) suks.iterator();
		suksIt.next();
		try { suksIt.remove(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		TestContext.assertEquals(14, suksRej);
		TestContext.assertEquals(2, map.size());
		try {
			final FastLongIntMap clonedMap = (FastLongIntMap) map.clone();
			TestContext.assertTrue(clonedMap.keySet() != ks);
			final FastLongSet clonedKs = (FastLongSet) ks.clone();
			final FastLongSet clonedUks = (FastLongSet) uks.clone();
			TestContext.assertTrue(clonedKs.equals(ks));
			TestContext.assertTrue(clonedUks.equals(uks));
			TestContext.assertTrue(clonedKs.add(kAbsent));
			TestContext.assertTrue(clonedUks.add(kAbsent));
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkLongLongMapKeySet() {
		final long k1 = Long.MIN_VALUE;
		final long k2 = 0L;
		final long k3 = 0x100000001L;
		final long k4 = Long.MAX_VALUE;
		final long kAbsent = 9999999999L;
		final long v1 = Long.MIN_VALUE;
		final long v2 = 0L;
		final long v3 = 123L;
		final long v4 = Long.MAX_VALUE;
		final FastLongLongMap sPre = (FastLongLongMap) new FastLongLongMap().shared();
		sPre.put(k1, v1);
		sPre.put(k2, v2);
		TestContext.assertFalse(sPre.removeAllKeys((FastLongSet) null));
		TestContext.assertFalse(sPre.retainAllKeys((FastLongSet) null));
		TestContext.assertEquals(2, sPre.size());
		final FastLongLongMap empty = new FastLongLongMap();
		final FastLongSet emptyKs = empty.keySet();
		TestContext.assertTrue(emptyKs == empty.keySet());
		TestContext.assertTrue(emptyKs.isEmpty());
		TestContext.assertEquals(0, emptyKs.size());
		TestContext.assertFalse(emptyKs.contains(k1));
		TestContext.assertEquals(0, emptyKs.toArray().length);
		TestContext.assertFalse(emptyKs.iterator().hasNext());
		TestContext.assertEquals(0, emptyKs.hashCode());
		TestContext.assertEquals("[]", emptyKs.toString());
		TestContext.assertTrue(emptyKs.containsAll((long[]) null));
		TestContext.assertTrue(emptyKs.containsAll(new long[0]));
		TestContext.assertTrue(emptyKs.containsAll((FastLongSet) null));
		TestContext.assertTrue(emptyKs.containsAll(new FastLongSet()));
		TestContext.assertFalse(emptyKs.containsAll(new long[] { k1 }));
		TestContext.assertFalse(emptyKs.containsAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertTrue(emptyKs.equals(new FastLongSet()));
		TestContext.assertFalse(emptyKs.remove(k1));
		TestContext.assertFalse(emptyKs.removeElement(k1));
		TestContext.assertFalse(emptyKs.removeAll(new long[] { k1 }));
		TestContext.assertFalse(emptyKs.removeAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertFalse(emptyKs.retainAll(new FastLongSet(new long[] { k1 })));
		final FastLongLongMap map = new FastLongLongMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastLongSet ks = map.keySet();
		final FastLongLongMap u = (FastLongLongMap) map.unmodifiable();
		final FastLongLongMap s = (FastLongLongMap) map.shared();
		final FastLongLongMap su = (FastLongLongMap) s.unmodifiable();
		final FastLongSet uks = u.keySet();
		final FastLongSet sks = s.keySet();
		final FastLongSet suks = su.keySet();
		TestContext.assertTrue(ks == map.keySet());
		TestContext.assertTrue(uks == u.keySet());
		TestContext.assertTrue(uks == (FastLongSet) ks.unmodifiable());
		TestContext.assertTrue(sks == s.keySet());
		TestContext.assertTrue(suks == su.keySet());
		TestContext.assertTrue(suks == (FastLongSet) sks.unmodifiable());
		map.put(k4, v4);
		TestContext.assertEquals(4, ks.size());
		TestContext.assertEquals(4, uks.size());
		TestContext.assertEquals(4, sks.size());
		TestContext.assertEquals(4, suks.size());
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(uks.contains(k4));
		TestContext.assertTrue(sks.contains(k4));
		TestContext.assertTrue(suks.contains(k4));
		TestContext.assertFalse(ks.contains(kAbsent));
		TestContext.assertTrue(ks.containsAll(new long[] { k1, k2, k3, k4 }));
		TestContext.assertFalse(ks.containsAll(new long[] { k1, kAbsent }));
		TestContext.assertTrue(ks.containsAll(ks));
		TestContext.assertTrue(ks.containsAll(uks));
		TestContext.assertFalse(ks.containsAll(new FastLongSet(new long[] { k1, kAbsent })));
		TestContext.assertEquals(4, ks.toArray().length);
		final FastLongSet detached = new FastLongSet(ks);
		TestContext.assertEquals(4, detached.size());
		TestContext.assertTrue(ks.equals(ks));
		TestContext.assertFalse(ks.equals(null));
		TestContext.assertFalse(ks.equals("x"));
		TestContext.assertFalse(ks.equals(new FastLongSet(new long[] { k1 })));
		TestContext.assertTrue(ks.equals(detached));
		TestContext.assertTrue(detached.equals(ks));
		TestContext.assertTrue(uks.equals(detached));
		TestContext.assertTrue(detached.equals(uks));
		TestContext.assertTrue(sks.equals(detached));
		TestContext.assertTrue(detached.equals(sks));
		TestContext.assertTrue(suks.equals(detached));
		TestContext.assertTrue(detached.equals(suks));
		TestContext.assertEquals(detached.hashCode(), ks.hashCode());
		TestContext.assertEquals(detached.hashCode(), uks.hashCode());
		TestContext.assertEquals(detached.hashCode(), sks.hashCode());
		TestContext.assertEquals(detached.hashCode(), suks.hashCode());
		TestContext.assertTrue(ks.toString().indexOf('[') == 0);
		TestContext.assertEquals(ks.toString(), uks.toString());
		TestContext.assertEquals(ks.toString(), sks.toString());
		TestContext.assertEquals(ks.toString(), suks.toString());
		final FastLongSet interop = new FastLongSet();
		TestContext.assertTrue(interop.addAll(ks));
		TestContext.assertEquals(4, interop.size());
		TestContext.assertTrue(interop.containsAll(ks));
		interop.add(kAbsent);
		TestContext.assertTrue(interop.retainAll(ks));
		TestContext.assertFalse(interop.contains(kAbsent));
		TestContext.assertTrue(interop.removeAll(ks));
		TestContext.assertTrue(interop.isEmpty());
		TestContext.assertTrue(ks.remove(k4));
		TestContext.assertFalse(ks.remove(k4));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertEquals(3, uks.size());
		TestContext.assertTrue(ks.removeElement(k3));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertEquals(2, sks.size());
		map.put(k3, v3);
		map.put(k4, v4);
		final FastLongIterator ksIt = (FastLongIterator) ks.iterator();
		TestContext.assertTrue(ksIt.hasNext());
		final long itRemKey = ksIt.next();
		ksIt.remove();
		TestContext.assertFalse(map.containsKey(itRemKey));
		TestContext.assertEquals(3, map.size());
		boolean ksDoubleRem = false;
		try { ksIt.remove(); } catch(final IllegalStateException ex) { ksDoubleRem = true; }
		TestContext.assertTrue(ksDoubleRem);
		map.put(itRemKey, v1);
		TestContext.assertTrue(ks.removeAll(new long[] { k4 }));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertTrue(ks.removeAll(new FastLongSet(new long[] { k3 })));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertTrue(ks.retainAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		ks.clear();
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue(uks.isEmpty());
		map.put(k1, v1);
		ks.reset();
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		TestContext.assertTrue(sks.remove(k3));
		TestContext.assertFalse(s.containsKey(k3));
		TestContext.assertTrue(sks.removeElement(k2));
		TestContext.assertFalse(s.containsKey(k2));
		s.put(k2, v2);
		s.put(k3, v3);
		final FastLongIterator sksIt = (FastLongIterator) sks.iterator();
		final long sItRemKey = sksIt.next();
		sksIt.remove();
		TestContext.assertFalse(s.containsKey(sItRemKey));
		TestContext.assertEquals(2, s.size());
		s.put(sItRemKey, v1);
		TestContext.assertTrue(sks.removeAll(new long[] { k3 }));
		TestContext.assertTrue(sks.removeAll(new FastLongSet(new long[] { k2 })));
		s.put(k2, v2);
		TestContext.assertTrue(sks.retainAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertEquals(1, s.size());
		sks.clear();
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		sks.reset();
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertFalse(map.retainAllKeys(ks));
		TestContext.assertFalse(ks.retainAll(ks));
		TestContext.assertFalse(map.retainAllKeys(uks));
		TestContext.assertFalse(s.retainAllKeys(sks));
		TestContext.assertFalse(sks.retainAll(sks));
		TestContext.assertFalse(s.retainAllKeys(suks));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue(map.removeAllKeys(ks));
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertFalse(map.removeAllKeys(ks));
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(ks.removeAll(ks));
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(map.removeAllKeys(uks));
		TestContext.assertTrue(map.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(sks));
		TestContext.assertTrue(s.isEmpty());
		TestContext.assertFalse(s.removeAllKeys(sks));
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(sks.removeAll(sks));
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(suks));
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		int ksRej = 0;
		try { ks.add(k3); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.shared(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		TestContext.assertEquals(6, ksRej);
		int sksRej = 0;
		try { sks.add(k3); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.shared(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		TestContext.assertEquals(6, sksRej);
		int uksRej = 0;
		try { uks.add(k3); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.remove(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(new long[] { k1 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.clear(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.reset(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.shared(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		final FastLongIterator uksIt = (FastLongIterator) uks.iterator();
		uksIt.next();
		try { uksIt.remove(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		TestContext.assertEquals(14, uksRej);
		int suksRej = 0;
		try { suks.add(k3); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.remove(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(new long[] { k1 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.clear(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.reset(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.shared(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		final FastLongIterator suksIt = (FastLongIterator) suks.iterator();
		suksIt.next();
		try { suksIt.remove(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		TestContext.assertEquals(14, suksRej);
		TestContext.assertEquals(2, map.size());
		try {
			final FastLongLongMap clonedMap = (FastLongLongMap) map.clone();
			TestContext.assertTrue(clonedMap.keySet() != ks);
			final FastLongSet clonedKs = (FastLongSet) ks.clone();
			final FastLongSet clonedUks = (FastLongSet) uks.clone();
			TestContext.assertTrue(clonedKs.equals(ks));
			TestContext.assertTrue(clonedUks.equals(uks));
			TestContext.assertTrue(clonedKs.add(kAbsent));
			TestContext.assertTrue(clonedUks.add(kAbsent));
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkLongObjectMapKeySet() {
		final long k1 = Long.MIN_VALUE;
		final long k2 = 0L;
		final long k3 = 0x100000001L;
		final long k4 = Long.MAX_VALUE;
		final long kAbsent = 9999999999L;
		final Object v1 = "v1";
		final Object v2 = null;
		final Object v3 = "v3";
		final Object v4 = "v4";
		final FastLongObjectMap sPre = (FastLongObjectMap) new FastLongObjectMap().shared();
		sPre.put(k1, v1);
		sPre.put(k2, v2);
		TestContext.assertFalse(sPre.removeAllKeys((FastLongSet) null));
		TestContext.assertFalse(sPre.retainAllKeys((FastLongSet) null));
		TestContext.assertEquals(2, sPre.size());
		final FastLongObjectMap empty = new FastLongObjectMap();
		final FastLongSet emptyKs = empty.keySet();
		TestContext.assertTrue(emptyKs == empty.keySet());
		TestContext.assertTrue(emptyKs.isEmpty());
		TestContext.assertEquals(0, emptyKs.size());
		TestContext.assertFalse(emptyKs.contains(k1));
		TestContext.assertEquals(0, emptyKs.toArray().length);
		TestContext.assertFalse(emptyKs.iterator().hasNext());
		TestContext.assertEquals(0, emptyKs.hashCode());
		TestContext.assertEquals("[]", emptyKs.toString());
		TestContext.assertTrue(emptyKs.containsAll((long[]) null));
		TestContext.assertTrue(emptyKs.containsAll(new long[0]));
		TestContext.assertTrue(emptyKs.containsAll((FastLongSet) null));
		TestContext.assertTrue(emptyKs.containsAll(new FastLongSet()));
		TestContext.assertFalse(emptyKs.containsAll(new long[] { k1 }));
		TestContext.assertFalse(emptyKs.containsAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertTrue(emptyKs.equals(new FastLongSet()));
		TestContext.assertFalse(emptyKs.remove(k1));
		TestContext.assertFalse(emptyKs.removeElement(k1));
		TestContext.assertFalse(emptyKs.removeAll(new long[] { k1 }));
		TestContext.assertFalse(emptyKs.removeAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertFalse(emptyKs.retainAll(new FastLongSet(new long[] { k1 })));
		final FastLongObjectMap map = new FastLongObjectMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastLongSet ks = map.keySet();
		final FastLongObjectMap u = (FastLongObjectMap) map.unmodifiable();
		final FastLongObjectMap s = (FastLongObjectMap) map.shared();
		final FastLongObjectMap su = (FastLongObjectMap) s.unmodifiable();
		final FastLongSet uks = u.keySet();
		final FastLongSet sks = s.keySet();
		final FastLongSet suks = su.keySet();
		TestContext.assertTrue(ks == map.keySet());
		TestContext.assertTrue(uks == u.keySet());
		TestContext.assertTrue(uks == (FastLongSet) ks.unmodifiable());
		TestContext.assertTrue(sks == s.keySet());
		TestContext.assertTrue(suks == su.keySet());
		TestContext.assertTrue(suks == (FastLongSet) sks.unmodifiable());
		map.put(k4, v4);
		TestContext.assertEquals(4, ks.size());
		TestContext.assertEquals(4, uks.size());
		TestContext.assertEquals(4, sks.size());
		TestContext.assertEquals(4, suks.size());
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(uks.contains(k4));
		TestContext.assertTrue(sks.contains(k4));
		TestContext.assertTrue(suks.contains(k4));
		TestContext.assertFalse(ks.contains(kAbsent));
		TestContext.assertTrue(ks.containsAll(new long[] { k1, k2, k3, k4 }));
		TestContext.assertFalse(ks.containsAll(new long[] { k1, kAbsent }));
		TestContext.assertTrue(ks.containsAll(ks));
		TestContext.assertTrue(ks.containsAll(uks));
		TestContext.assertFalse(ks.containsAll(new FastLongSet(new long[] { k1, kAbsent })));
		TestContext.assertEquals(4, ks.toArray().length);
		final FastLongSet detached = new FastLongSet(ks);
		TestContext.assertEquals(4, detached.size());
		TestContext.assertTrue(ks.equals(ks));
		TestContext.assertFalse(ks.equals(null));
		TestContext.assertFalse(ks.equals("x"));
		TestContext.assertFalse(ks.equals(new FastLongSet(new long[] { k1 })));
		TestContext.assertTrue(ks.equals(detached));
		TestContext.assertTrue(detached.equals(ks));
		TestContext.assertTrue(uks.equals(detached));
		TestContext.assertTrue(detached.equals(uks));
		TestContext.assertTrue(sks.equals(detached));
		TestContext.assertTrue(detached.equals(sks));
		TestContext.assertTrue(suks.equals(detached));
		TestContext.assertTrue(detached.equals(suks));
		TestContext.assertEquals(detached.hashCode(), ks.hashCode());
		TestContext.assertEquals(detached.hashCode(), uks.hashCode());
		TestContext.assertEquals(detached.hashCode(), sks.hashCode());
		TestContext.assertEquals(detached.hashCode(), suks.hashCode());
		TestContext.assertTrue(ks.toString().indexOf('[') == 0);
		TestContext.assertEquals(ks.toString(), uks.toString());
		TestContext.assertEquals(ks.toString(), sks.toString());
		TestContext.assertEquals(ks.toString(), suks.toString());
		final FastLongSet interop = new FastLongSet();
		TestContext.assertTrue(interop.addAll(ks));
		TestContext.assertEquals(4, interop.size());
		TestContext.assertTrue(interop.containsAll(ks));
		interop.add(kAbsent);
		TestContext.assertTrue(interop.retainAll(ks));
		TestContext.assertFalse(interop.contains(kAbsent));
		TestContext.assertTrue(interop.removeAll(ks));
		TestContext.assertTrue(interop.isEmpty());
		TestContext.assertTrue(ks.remove(k4));
		TestContext.assertFalse(ks.remove(k4));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertEquals(3, uks.size());
		TestContext.assertTrue(ks.removeElement(k3));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertEquals(2, sks.size());
		map.put(k3, v3);
		map.put(k4, v4);
		final FastLongIterator ksIt = (FastLongIterator) ks.iterator();
		TestContext.assertTrue(ksIt.hasNext());
		final long itRemKey = ksIt.next();
		ksIt.remove();
		TestContext.assertFalse(map.containsKey(itRemKey));
		TestContext.assertEquals(3, map.size());
		boolean ksDoubleRem = false;
		try { ksIt.remove(); } catch(final IllegalStateException ex) { ksDoubleRem = true; }
		TestContext.assertTrue(ksDoubleRem);
		map.put(itRemKey, v1);
		TestContext.assertTrue(ks.removeAll(new long[] { k4 }));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertTrue(ks.removeAll(new FastLongSet(new long[] { k3 })));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertTrue(ks.retainAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		ks.clear();
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue(uks.isEmpty());
		map.put(k1, v1);
		ks.reset();
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		TestContext.assertTrue(sks.remove(k3));
		TestContext.assertFalse(s.containsKey(k3));
		TestContext.assertTrue(sks.removeElement(k2));
		TestContext.assertFalse(s.containsKey(k2));
		s.put(k2, v2);
		s.put(k3, v3);
		final FastLongIterator sksIt = (FastLongIterator) sks.iterator();
		final long sItRemKey = sksIt.next();
		sksIt.remove();
		TestContext.assertFalse(s.containsKey(sItRemKey));
		TestContext.assertEquals(2, s.size());
		s.put(sItRemKey, v1);
		TestContext.assertTrue(sks.removeAll(new long[] { k3 }));
		TestContext.assertTrue(sks.removeAll(new FastLongSet(new long[] { k2 })));
		s.put(k2, v2);
		TestContext.assertTrue(sks.retainAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertEquals(1, s.size());
		sks.clear();
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		sks.reset();
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertFalse(map.retainAllKeys(ks));
		TestContext.assertFalse(ks.retainAll(ks));
		TestContext.assertFalse(map.retainAllKeys(uks));
		TestContext.assertFalse(s.retainAllKeys(sks));
		TestContext.assertFalse(sks.retainAll(sks));
		TestContext.assertFalse(s.retainAllKeys(suks));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue(map.removeAllKeys(ks));
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertFalse(map.removeAllKeys(ks));
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(ks.removeAll(ks));
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(map.removeAllKeys(uks));
		TestContext.assertTrue(map.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(sks));
		TestContext.assertTrue(s.isEmpty());
		TestContext.assertFalse(s.removeAllKeys(sks));
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(sks.removeAll(sks));
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(suks));
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		int ksRej = 0;
		try { ks.add(k3); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.shared(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		TestContext.assertEquals(6, ksRej);
		int sksRej = 0;
		try { sks.add(k3); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.shared(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		TestContext.assertEquals(6, sksRej);
		int uksRej = 0;
		try { uks.add(k3); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.remove(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(new long[] { k1 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.clear(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.reset(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.shared(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		final FastLongIterator uksIt = (FastLongIterator) uks.iterator();
		uksIt.next();
		try { uksIt.remove(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		TestContext.assertEquals(14, uksRej);
		int suksRej = 0;
		try { suks.add(k3); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.remove(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(new long[] { k1 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.clear(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.reset(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.shared(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		final FastLongIterator suksIt = (FastLongIterator) suks.iterator();
		suksIt.next();
		try { suksIt.remove(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		TestContext.assertEquals(14, suksRej);
		TestContext.assertEquals(2, map.size());
		try {
			final FastLongObjectMap clonedMap = (FastLongObjectMap) map.clone();
			TestContext.assertTrue(clonedMap.keySet() != ks);
			final FastLongSet clonedKs = (FastLongSet) ks.clone();
			final FastLongSet clonedUks = (FastLongSet) uks.clone();
			TestContext.assertTrue(clonedKs.equals(ks));
			TestContext.assertTrue(clonedUks.equals(uks));
			TestContext.assertTrue(clonedKs.add(kAbsent));
			TestContext.assertTrue(clonedUks.add(kAbsent));
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private void checkLongShortMapKeySet() {
		final long k1 = Long.MIN_VALUE;
		final long k2 = 0L;
		final long k3 = 0x100000001L;
		final long k4 = Long.MAX_VALUE;
		final long kAbsent = 9999999999L;
		final short v1 = (short) -1;
		final short v2 = (short) 0;
		final short v3 = (short) 42;
		final short v4 = Short.MAX_VALUE;
		final FastLongShortMap sPre = (FastLongShortMap) new FastLongShortMap().shared();
		sPre.put(k1, v1);
		sPre.put(k2, v2);
		TestContext.assertFalse(sPre.removeAllKeys((FastLongSet) null));
		TestContext.assertFalse(sPre.retainAllKeys((FastLongSet) null));
		TestContext.assertEquals(2, sPre.size());
		final FastLongShortMap empty = new FastLongShortMap();
		final FastLongSet emptyKs = empty.keySet();
		TestContext.assertTrue(emptyKs == empty.keySet());
		TestContext.assertTrue(emptyKs.isEmpty());
		TestContext.assertEquals(0, emptyKs.size());
		TestContext.assertFalse(emptyKs.contains(k1));
		TestContext.assertEquals(0, emptyKs.toArray().length);
		TestContext.assertFalse(emptyKs.iterator().hasNext());
		TestContext.assertEquals(0, emptyKs.hashCode());
		TestContext.assertEquals("[]", emptyKs.toString());
		TestContext.assertTrue(emptyKs.containsAll((long[]) null));
		TestContext.assertTrue(emptyKs.containsAll(new long[0]));
		TestContext.assertTrue(emptyKs.containsAll((FastLongSet) null));
		TestContext.assertTrue(emptyKs.containsAll(new FastLongSet()));
		TestContext.assertFalse(emptyKs.containsAll(new long[] { k1 }));
		TestContext.assertFalse(emptyKs.containsAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertTrue(emptyKs.equals(new FastLongSet()));
		TestContext.assertFalse(emptyKs.remove(k1));
		TestContext.assertFalse(emptyKs.removeElement(k1));
		TestContext.assertFalse(emptyKs.removeAll(new long[] { k1 }));
		TestContext.assertFalse(emptyKs.removeAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertFalse(emptyKs.retainAll(new FastLongSet(new long[] { k1 })));
		final FastLongShortMap map = new FastLongShortMap();
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		final FastLongSet ks = map.keySet();
		final FastLongShortMap u = (FastLongShortMap) map.unmodifiable();
		final FastLongShortMap s = (FastLongShortMap) map.shared();
		final FastLongShortMap su = (FastLongShortMap) s.unmodifiable();
		final FastLongSet uks = u.keySet();
		final FastLongSet sks = s.keySet();
		final FastLongSet suks = su.keySet();
		TestContext.assertTrue(ks == map.keySet());
		TestContext.assertTrue(uks == u.keySet());
		TestContext.assertTrue(uks == (FastLongSet) ks.unmodifiable());
		TestContext.assertTrue(sks == s.keySet());
		TestContext.assertTrue(suks == su.keySet());
		TestContext.assertTrue(suks == (FastLongSet) sks.unmodifiable());
		map.put(k4, v4);
		TestContext.assertEquals(4, ks.size());
		TestContext.assertEquals(4, uks.size());
		TestContext.assertEquals(4, sks.size());
		TestContext.assertEquals(4, suks.size());
		TestContext.assertTrue(ks.contains(k4));
		TestContext.assertTrue(uks.contains(k4));
		TestContext.assertTrue(sks.contains(k4));
		TestContext.assertTrue(suks.contains(k4));
		TestContext.assertFalse(ks.contains(kAbsent));
		TestContext.assertTrue(ks.containsAll(new long[] { k1, k2, k3, k4 }));
		TestContext.assertFalse(ks.containsAll(new long[] { k1, kAbsent }));
		TestContext.assertTrue(ks.containsAll(ks));
		TestContext.assertTrue(ks.containsAll(uks));
		TestContext.assertFalse(ks.containsAll(new FastLongSet(new long[] { k1, kAbsent })));
		TestContext.assertEquals(4, ks.toArray().length);
		final FastLongSet detached = new FastLongSet(ks);
		TestContext.assertEquals(4, detached.size());
		TestContext.assertTrue(ks.equals(ks));
		TestContext.assertFalse(ks.equals(null));
		TestContext.assertFalse(ks.equals("x"));
		TestContext.assertFalse(ks.equals(new FastLongSet(new long[] { k1 })));
		TestContext.assertTrue(ks.equals(detached));
		TestContext.assertTrue(detached.equals(ks));
		TestContext.assertTrue(uks.equals(detached));
		TestContext.assertTrue(detached.equals(uks));
		TestContext.assertTrue(sks.equals(detached));
		TestContext.assertTrue(detached.equals(sks));
		TestContext.assertTrue(suks.equals(detached));
		TestContext.assertTrue(detached.equals(suks));
		TestContext.assertEquals(detached.hashCode(), ks.hashCode());
		TestContext.assertEquals(detached.hashCode(), uks.hashCode());
		TestContext.assertEquals(detached.hashCode(), sks.hashCode());
		TestContext.assertEquals(detached.hashCode(), suks.hashCode());
		TestContext.assertTrue(ks.toString().indexOf('[') == 0);
		TestContext.assertEquals(ks.toString(), uks.toString());
		TestContext.assertEquals(ks.toString(), sks.toString());
		TestContext.assertEquals(ks.toString(), suks.toString());
		final FastLongSet interop = new FastLongSet();
		TestContext.assertTrue(interop.addAll(ks));
		TestContext.assertEquals(4, interop.size());
		TestContext.assertTrue(interop.containsAll(ks));
		interop.add(kAbsent);
		TestContext.assertTrue(interop.retainAll(ks));
		TestContext.assertFalse(interop.contains(kAbsent));
		TestContext.assertTrue(interop.removeAll(ks));
		TestContext.assertTrue(interop.isEmpty());
		TestContext.assertTrue(ks.remove(k4));
		TestContext.assertFalse(ks.remove(k4));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertEquals(3, uks.size());
		TestContext.assertTrue(ks.removeElement(k3));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertEquals(2, sks.size());
		map.put(k3, v3);
		map.put(k4, v4);
		final FastLongIterator ksIt = (FastLongIterator) ks.iterator();
		TestContext.assertTrue(ksIt.hasNext());
		final long itRemKey = ksIt.next();
		ksIt.remove();
		TestContext.assertFalse(map.containsKey(itRemKey));
		TestContext.assertEquals(3, map.size());
		boolean ksDoubleRem = false;
		try { ksIt.remove(); } catch(final IllegalStateException ex) { ksDoubleRem = true; }
		TestContext.assertTrue(ksDoubleRem);
		map.put(itRemKey, v1);
		TestContext.assertTrue(ks.removeAll(new long[] { k4 }));
		TestContext.assertFalse(map.containsKey(k4));
		TestContext.assertTrue(ks.removeAll(new FastLongSet(new long[] { k3 })));
		TestContext.assertFalse(map.containsKey(k3));
		TestContext.assertTrue(ks.retainAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertEquals(1, map.size());
		TestContext.assertTrue(map.containsKey(k1));
		ks.clear();
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertTrue(uks.isEmpty());
		map.put(k1, v1);
		ks.reset();
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		map.put(k3, v3);
		TestContext.assertTrue(sks.remove(k3));
		TestContext.assertFalse(s.containsKey(k3));
		TestContext.assertTrue(sks.removeElement(k2));
		TestContext.assertFalse(s.containsKey(k2));
		s.put(k2, v2);
		s.put(k3, v3);
		final FastLongIterator sksIt = (FastLongIterator) sks.iterator();
		final long sItRemKey = sksIt.next();
		sksIt.remove();
		TestContext.assertFalse(s.containsKey(sItRemKey));
		TestContext.assertEquals(2, s.size());
		s.put(sItRemKey, v1);
		TestContext.assertTrue(sks.removeAll(new long[] { k3 }));
		TestContext.assertTrue(sks.removeAll(new FastLongSet(new long[] { k2 })));
		s.put(k2, v2);
		TestContext.assertTrue(sks.retainAll(new FastLongSet(new long[] { k1 })));
		TestContext.assertEquals(1, s.size());
		sks.clear();
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		sks.reset();
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertFalse(map.retainAllKeys(ks));
		TestContext.assertFalse(ks.retainAll(ks));
		TestContext.assertFalse(map.retainAllKeys(uks));
		TestContext.assertFalse(s.retainAllKeys(sks));
		TestContext.assertFalse(sks.retainAll(sks));
		TestContext.assertFalse(s.retainAllKeys(suks));
		TestContext.assertEquals(2, map.size());
		TestContext.assertTrue(map.removeAllKeys(ks));
		TestContext.assertTrue(map.isEmpty());
		TestContext.assertFalse(map.removeAllKeys(ks));
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(ks.removeAll(ks));
		TestContext.assertTrue(map.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		TestContext.assertTrue(map.removeAllKeys(uks));
		TestContext.assertTrue(map.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(sks));
		TestContext.assertTrue(s.isEmpty());
		TestContext.assertFalse(s.removeAllKeys(sks));
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(sks.removeAll(sks));
		TestContext.assertTrue(s.isEmpty());
		s.put(k1, v1);
		s.put(k2, v2);
		TestContext.assertTrue(s.removeAllKeys(suks));
		TestContext.assertTrue(s.isEmpty());
		map.put(k1, v1);
		map.put(k2, v2);
		int ksRej = 0;
		try { ks.add(k3); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		try { ks.shared(); } catch(final UnsupportedOperationException ex) { ++ksRej; }
		TestContext.assertEquals(6, ksRej);
		int sksRej = 0;
		try { sks.add(k3); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		try { sks.shared(); } catch(final UnsupportedOperationException ex) { ++sksRej; }
		TestContext.assertEquals(6, sksRej);
		int uksRej = 0;
		try { uks.add(k3); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.remove(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(new long[] { k1 }); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.clear(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.reset(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		try { uks.shared(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		final FastLongIterator uksIt = (FastLongIterator) uks.iterator();
		uksIt.next();
		try { uksIt.remove(); } catch(final UnsupportedOperationException ex) { ++uksRej; }
		TestContext.assertEquals(14, uksRej);
		int suksRej = 0;
		try { suks.add(k3); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(new long[] { k3 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.addAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.remove(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeElement(k1); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(new long[] { k1 }); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.removeAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.retainAll(detached); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.clear(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.reset(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.trimToSize(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.ensureCapacity(64); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		try { suks.shared(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		final FastLongIterator suksIt = (FastLongIterator) suks.iterator();
		suksIt.next();
		try { suksIt.remove(); } catch(final UnsupportedOperationException ex) { ++suksRej; }
		TestContext.assertEquals(14, suksRej);
		TestContext.assertEquals(2, map.size());
		try {
			final FastLongShortMap clonedMap = (FastLongShortMap) map.clone();
			TestContext.assertTrue(clonedMap.keySet() != ks);
			final FastLongSet clonedKs = (FastLongSet) ks.clone();
			final FastLongSet clonedUks = (FastLongSet) uks.clone();
			TestContext.assertTrue(clonedKs.equals(ks));
			TestContext.assertTrue(clonedUks.equals(uks));
			TestContext.assertTrue(clonedKs.add(kAbsent));
			TestContext.assertTrue(clonedUks.add(kAbsent));
			TestContext.assertFalse(map.containsKey(kAbsent));
		}
		catch(final UnsupportedOperationException j2meExpected) {}
		catch(final CloneNotSupportedException exClone) {
			TestContext.assertTrue(false);
		}
	}
	private final class SharedConcurrencyAndEntryObjectMethods
			extends TestCase {
		public String getName() {
			return "Primitive sets & maps: shared iterator lock safety, advance() stale-slot guards, and Entry object methods";
		}
		public void execute() {}
		public void validate() throws Exception {
			checkConcurrentIntSetSharedRehashIteration();
			checkSharedIntSetAndBooleanSetLiveClear();
			checkSharedMapLiveClearIterators();
			checkSharedAndUnmodifiableEntryObjectMethods();
		}
	}
	private void checkConcurrentIntSetSharedRehashIteration()
			throws InterruptedException {
		final FastIntSet backing = new FastIntSet();
		backing.add(0);
		final FastIntSet shared = (FastIntSet) backing.shared();
		final Throwable[] failure = new Throwable[1];
		final Thread writer = new Thread(new Runnable() {
			public void run() {
				try {
					for(int i = 1; i <= 512; ++i) {
						shared.add(i);
						if((i & 3) == 0) {
							shared.remove(i - 1);
						}
					}
				}
				catch(final Throwable t) {
					failure[0] = t;
				}
			}
		});
		final Thread reader = new Thread(new Runnable() {
			public void run() {
				try {
					for(int pass = 0; pass < 200; ++pass) {
						final FastIntIterator it = (FastIntIterator) shared
								.iterator();
						int seen = 0;
						while(it.hasNext()) {
							it.next();
							++seen;
						}
						TestContext.assertTrue(seen >= 1);
					}
				}
				catch(final Throwable t) {
					failure[0] = t;
				}
			}
		});
		writer.start();
		reader.start();
		writer.join();
		reader.join();
		TestContext.assertNull(failure[0]);
	}
	private void checkSharedIntSetAndBooleanSetLiveClear() {
		final FastIntSet intSet = (FastIntSet) new FastIntSet().shared();
		intSet.add(10);
		intSet.add(20);
		final FastIntIterator intIt = (FastIntIterator) intSet.iterator();
		TestContext.assertTrue(intIt.hasNext());
		intIt.next();
		intSet.clear();
		TestContext.assertFalse(intIt.hasNext());
		boolean intNextThrew = false;
		try {
			intIt.next();
		}
		catch(final NoSuchElementException expected) {
			intNextThrew = true;
		}
		TestContext.assertTrue(intNextThrew);
		final FastBooleanSet boolSet = (FastBooleanSet) new FastBooleanSet()
				.shared();
		boolSet.add(false);
		boolSet.add(true);
		final FastBooleanIterator boolIt = (FastBooleanIterator) boolSet
				.iterator();
		TestContext.assertTrue(boolSet.remove(false));
		TestContext.assertTrue(boolIt.hasNext());
		TestContext.assertTrue(boolIt.next());
		TestContext.assertFalse(boolIt.hasNext());
		boolSet.clear();
		boolSet.add(false);
		final FastBooleanIterator growIt = (FastBooleanIterator) boolSet
				.iterator();
		TestContext.assertFalse(growIt.next());
		boolSet.add(true);
		TestContext.assertTrue(growIt.hasNext());
		TestContext.assertTrue(growIt.next());
		TestContext.assertFalse(growIt.hasNext());
	}
	private void checkSharedMapLiveClearIterators() {
		final FastIntIntMap shared = (FastIntIntMap) new FastIntIntMap()
				.shared();
		shared.put(1, 10);
		shared.put(2, 20);
		final FastIntIterator kIt = (FastIntIterator) shared.keyIterator();
		final FastIntIterator vIt = (FastIntIterator) shared.valueIterator();
		final FastIntIntMap.EntryIterator eIt = shared.entryIterator();
		final FastIntIntMap.EntryIterator ueIt = ((FastIntIntMap) shared
				.unmodifiable()).entryIterator();
		kIt.next();
		vIt.next();
		eIt.next();
		ueIt.next();
		shared.clear();
		TestContext.assertFalse(kIt.hasNext());
		TestContext.assertFalse(vIt.hasNext());
		TestContext.assertFalse(eIt.hasNext());
		TestContext.assertFalse(ueIt.hasNext());
		int threw = 0;
		try { kIt.next(); } catch(final NoSuchElementException ex) { ++threw; }
		try { vIt.next(); } catch(final NoSuchElementException ex) { ++threw; }
		try { eIt.next(); } catch(final NoSuchElementException ex) { ++threw; }
		try { ueIt.next(); } catch(final NoSuchElementException ex) { ++threw; }
		TestContext.assertEquals(4, threw);
	}
	private void checkSharedAndUnmodifiableEntryObjectMethods() {
		final FastIntIntMap backing = new FastIntIntMap();
		backing.put(7, 42);
		final FastIntIntMap shared = (FastIntIntMap) backing.shared();
		final FastIntIntMap sharedUnmod = (FastIntIntMap) shared.unmodifiable();
		final FastIntIntMap.EntryIterator sit = shared.entryIterator();
		final FastIntIntMap.EntryIterator suit = sharedUnmod.entryIterator();
		final FastIntIntMap.Entry sPre = (FastIntIntMap.Entry) sit;
		final FastIntIntMap.Entry suPre = (FastIntIntMap.Entry) suit;
		TestContext.assertTrue(sPre.equals(sPre));
		TestContext.assertFalse(sPre.equals(suPre));
		TestContext.assertTrue(suPre.equals(suPre));
		TestContext.assertFalse(suPre.equals(sPre));
		sPre.hashCode();
		sPre.toString();
		suPre.hashCode();
		suPre.toString();
		final FastIntIntMap.Entry sEntry = sit.next();
		final FastIntIntMap.Entry suEntry = suit.next();
		TestContext.assertTrue(sEntry.equals(suEntry));
		TestContext.assertTrue(suEntry.equals(sEntry));
		TestContext.assertEquals(7 ^ 42, sEntry.hashCode());
		TestContext.assertEquals(sEntry.hashCode(), suEntry.hashCode());
		TestContext.assertEquals("7=42", sEntry.toString());
		TestContext.assertEquals("7=42", suEntry.toString());
		final FastIntObjectMap objShared = (FastIntObjectMap) new FastIntObjectMap()
				.shared();
		objShared.put(1, objShared);
		final FastIntObjectMap objSharedUnmod = (FastIntObjectMap) objShared
				.unmodifiable();
		final FastIntObjectMap.Entry oEntry = objShared.entryIterator().next();
		final FastIntObjectMap.Entry ouEntry = objSharedUnmod.entryIterator()
				.next();
		TestContext.assertEquals(1, oEntry.hashCode());
		TestContext.assertEquals(1, ouEntry.hashCode());
		TestContext.assertEquals("1=(this Map)", oEntry.toString());
		TestContext.assertEquals("1=(this Map)", ouEntry.toString());
	}
}