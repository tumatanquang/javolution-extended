// SPDX-License-Identifier: AGPL-3.0-or-later
package javolution;
import _templates.java.lang.IllegalStateException;
import _templates.java.lang.UnsupportedOperationException;
import _templates.java.util.ArrayList;
import _templates.java.util.Collection;
import _templates.java.util.HashMap;
import _templates.java.util.HashSet;
import _templates.java.util.Iterator;
import _templates.java.util.List;
import _templates.java.util.ListIterator;
import _templates.java.util.Map;
import _templates.java.util.NoSuchElementException;
import _templates.java.util.RandomAccess;
import _templates.java.util.Set;
import _templates.java.util.logging.Logger;
import _templates.javolution.context.StackContext;
import _templates.javolution.lang.Realtime;
import _templates.javolution.testing.TestCase;
import _templates.javolution.testing.TestContext;
import _templates.javolution.testing.TestSuite;
import _templates.javolution.text.Text;
import _templates.javolution.util.FastBitSet;
import _templates.javolution.util.FastCollection;
import _templates.javolution.util.FastComparator;
import _templates.javolution.util.FastList;
import _templates.javolution.util.FastMap;
import _templates.javolution.util.FastSet;
import _templates.javolution.util.FastTable;
import _templates.javolution.util.Index;
import _templates.javolution.util.LocalMap;
import _templates.javolution.util.StandardLog;
/**
 * Regression tests for JDK-aligned live {@code unmodifiable()} and
 * {@code shared().unmodifiable()} views across core collections and maps.
 */
public final class UnmodifiableViewTestSuite extends TestSuite {
	public UnmodifiableViewTestSuite() {
		addTest(new ViewCaching());
		addTest(new MapUnmodifiableViews());
		addTest(new SetAndBitSetUnmodifiableViews());
		addTest(new ListUnmodifiableViews());
		addTest(new SharedCollectionAndBitSetLiveViews());
		addTest(new ConcurrentSharedUnmodifiableViews());
		addTest(new ExtensibilitySubclassing());
	}
	private final class ViewCaching extends TestCase {
		public String getName() {
			return "Core collections and maps: cached _unmodifiable identity";
		}
		public void execute() {}
		public void validate() {
			final FastMap map = new FastMap();
			TestContext.assertTrue(map.unmodifiable() == map.unmodifiable());
			final FastMap sharedMap = new FastMap().shared();
			TestContext.assertTrue(sharedMap.unmodifiable() == sharedMap.unmodifiable());
			final FastSet set = new FastSet();
			TestContext.assertTrue(set.unmodifiable() == set.unmodifiable());
			final FastCollection sharedSet = new FastSet().shared();
			TestContext.assertTrue(sharedSet.unmodifiable() == sharedSet.unmodifiable());
			final FastBitSet bitSet = new FastBitSet();
			TestContext.assertTrue(bitSet.unmodifiable() == bitSet.unmodifiable());
			final FastCollection sharedBitSet = bitSet.shared();
			TestContext.assertTrue(sharedBitSet.unmodifiable() == sharedBitSet.unmodifiable());
			final FastList list = new FastList();
			TestContext.assertTrue(list.unmodifiable() == list.unmodifiable());
			final FastCollection sharedList = list.shared();
			TestContext.assertTrue(sharedList.unmodifiable() == sharedList.unmodifiable());
			final FastTable table = new FastTable();
			TestContext.assertTrue(table.unmodifiable() == table.unmodifiable());
			final FastCollection sharedTable = table.shared();
			TestContext.assertTrue(sharedTable.unmodifiable() == sharedTable.unmodifiable());
		}
	}
	private final class MapUnmodifiableViews extends TestCase {
		public String getName() {
			return "FastMap: unmodifiable() and shared().unmodifiable() live JDK views";
		}
		public void execute() {}
		public void validate() {
			checkFastMapUnmodifiable(false);
			checkFastMapUnmodifiable(true);
		}
	}
	private final class SetAndBitSetUnmodifiableViews extends TestCase {
		public String getName() {
			return "FastSet & FastBitSet: unmodifiable() Set semantics and immutability";
		}
		public void execute() {}
		public void validate() {
			checkFastSetUnmodifiable(false);
			checkFastSetUnmodifiable(true);
			checkFastBitSetUnmodifiable(false);
			checkFastBitSetUnmodifiable(true);
		}
	}
	private final class ListUnmodifiableViews extends TestCase {
		public String getName() {
			return "FastList & FastTable: unmodifiable() ListIterator and SubList views";
		}
		public void execute() {}
		public void validate() {
			checkListViews(false, false);
			checkListViews(false, true);
			checkListViews(true, false);
			checkListViews(true, true);
		}
	}
	private final class SharedCollectionAndBitSetLiveViews extends TestCase {
		public String getName() {
			return "FastCollection.Shared & FastBitSet: live synchronized iterators and null removal";
		}
		public void execute() {}
		public void validate() {
			final FastBitSet bits = new FastBitSet();
			bits.set(1);
			bits.set(64);
			final FastCollection sharedBits = bits.shared();
			TestContext.assertTrue(sharedBits.equals(sharedBits));
			final FastCollection unmodSharedBits = sharedBits.unmodifiable();
			final Iterator sit = sharedBits.iterator();
			final Iterator uit = unmodSharedBits.iterator();
			TestContext.assertEquals(1, ((Index) sit.next()).intValue());
			TestContext.assertEquals(1, ((Index) uit.next()).intValue());
			sharedBits.add(Index.valueOf(128));
			TestContext.assertTrue(sit.hasNext());
			TestContext.assertEquals(64, ((Index) sit.next()).intValue());
			TestContext.assertEquals(128, ((Index) sit.next()).intValue());
			TestContext.assertFalse(sit.hasNext());
			TestContext.assertTrue(uit.hasNext());
			TestContext.assertEquals(64, ((Index) uit.next()).intValue());
			TestContext.assertEquals(128, ((Index) uit.next()).intValue());
			TestContext.assertFalse(uit.hasNext());
			final Iterator rmIt = sharedBits.iterator();
			boolean preRemoveThrew = false;
			try { rmIt.remove(); } catch(final IllegalStateException e) { preRemoveThrew = true; }
			TestContext.assertTrue(preRemoveThrew);
			TestContext.assertEquals(1, ((Index) rmIt.next()).intValue());
			rmIt.remove();
			TestContext.assertFalse(bits.get(1));
			boolean doubleRemoveThrew = false;
			try { rmIt.remove(); } catch(final IllegalStateException e) { doubleRemoveThrew = true; }
			TestContext.assertTrue(doubleRemoveThrew);
			final Iterator uRmIt = unmodSharedBits.iterator();
			TestContext.assertEquals(64, ((Index) uRmIt.next()).intValue());
			boolean unmodRemoveThrew = false;
			try { uRmIt.remove(); } catch(final UnsupportedOperationException e) { unmodRemoveThrew = true; }
			TestContext.assertTrue(unmodRemoveThrew);
			final Iterator clearIt = sharedBits.iterator();
			TestContext.assertEquals(64, ((Index) clearIt.next()).intValue());
			sharedBits.clear();
			TestContext.assertFalse(clearIt.hasNext());
			boolean clearNextThrew = false;
			try { clearIt.next(); } catch(final NoSuchElementException e) { clearNextThrew = true; }
			TestContext.assertTrue(clearNextThrew);
			final FastList list = new FastList();
			list.add("a");
			list.add(null);
			list.add("b");
			final List sub = list.subList(0, 3);
			final FastCollection subShared = ((FastCollection) sub).shared();
			final Iterator listIt = subShared.iterator();
			boolean listPreRemoveThrew = false;
			try { listIt.remove(); } catch(final IllegalStateException e) { listPreRemoveThrew = true; }
			TestContext.assertTrue(listPreRemoveThrew);
			TestContext.assertEquals("a", listIt.next());
			TestContext.assertNull(listIt.next());
			listIt.remove();
			TestContext.assertEquals(2, list.size());
			TestContext.assertEquals("a", list.get(0));
			TestContext.assertEquals("b", list.get(1));
			boolean listDoubleRemoveThrew = false;
			try { listIt.remove(); } catch(final IllegalStateException e) { listDoubleRemoveThrew = true; }
			TestContext.assertTrue(listDoubleRemoveThrew);
			sub.add(sub.size(), "c");
			TestContext.assertTrue(listIt.hasNext());
			TestContext.assertEquals("b", listIt.next());
			TestContext.assertTrue(listIt.hasNext());
			TestContext.assertEquals("c", listIt.next());
			TestContext.assertFalse(listIt.hasNext());
			boolean listPastEndThrew = false;
			try { listIt.next(); } catch(final NoSuchElementException e) { listPastEndThrew = true; }
			TestContext.assertTrue(listPastEndThrew);
		}
	}
	private final class ConcurrentSharedUnmodifiableViews extends TestCase {
		public String getName() {
			return "FastList, FastTable & FastBitSet: concurrent shared().unmodifiable() readers";
		}
		public void execute() {}
		public void validate() throws Exception {
			checkConcurrentSharedListUnmodifiable(false);
			checkConcurrentSharedListUnmodifiable(true);
			checkConcurrentSharedBitSetUnmodifiable();
		}
	}
	private void checkFastMapUnmodifiable(boolean useShared) {
		final FastMap map = useShared ? new FastMap().shared() : new FastMap();
		map.put("k1", "v1");
		map.put("k2", "v2");
		final Map u = map.unmodifiable();
		TestContext.assertTrue(u == map.unmodifiable());
		TestContext.assertEquals(map.toString(), u.toString());
		TestContext.assertTrue(Text.valueOf(u).equals(map.toText()));
		final Set es = u.entrySet();
		TestContext.assertTrue(es == u.entrySet());
		TestContext.assertEquals(2, es.size());
		TestContext.assertFalse(es.isEmpty());
		final Map.Entry sampleEntry = (Map.Entry) map.entrySet().iterator().next();
		TestContext.assertTrue(es.contains(sampleEntry));
		TestContext.assertFalse(es.contains("not-an-entry"));
		TestContext.assertFalse(es.contains(null));
		final FastTable fcEntries = new FastTable();
		final HashSet jdkEntries = new HashSet();
		final Iterator backingIt = map.entrySet().iterator();
		while(backingIt.hasNext()) {
			final Object e = backingIt.next();
			fcEntries.add(e);
			jdkEntries.add(e);
		}
		TestContext.assertTrue(es.containsAll(fcEntries));
		TestContext.assertTrue(es.containsAll(jdkEntries));
		final ArrayList extra = new ArrayList(jdkEntries);
		extra.add("extra");
		TestContext.assertFalse(es.containsAll(extra));
		final Object[] rawArr = es.toArray();
		TestContext.assertEquals(2, rawArr.length);
		final Object[] exactArr = es.toArray(new Object[2]);
		TestContext.assertEquals(2, exactArr.length);
		final Map.Entry[] typedArr = (Map.Entry[]) es.toArray(new Map.Entry[2]);
		TestContext.assertEquals("v1", ((FastMap) map).get(typedArr[0].getKey()));
		final Object[] paddedArr = es.toArray(new Object[4]);
		paddedArr[2] = "sentinel";
		es.toArray(paddedArr);
		TestContext.assertNull(paddedArr[2]);
		boolean threwSmallArr = false;
		try {
			es.toArray(new Object[1]);
		}
		catch(final UnsupportedOperationException expected) {
			threwSmallArr = true;
		}
		TestContext.assertTrue(threwSmallArr);
		final HashMap jdk = new HashMap();
		jdk.putAll(map);
		final Map u2 = new FastMap(map).unmodifiable();
		TestContext.assertTrue(map.equals(u));
		TestContext.assertTrue(u.equals(map));
		TestContext.assertTrue(u.equals(u2));
		TestContext.assertTrue(u.equals(jdk));
		TestContext.assertTrue(jdk.equals(u));
		TestContext.assertTrue(es.equals(jdk.entrySet()));
		TestContext.assertTrue(es.equals(map.entrySet()));
		TestContext.assertTrue(map.entrySet().equals(es));
		TestContext.assertEquals(map.hashCode(), u.hashCode());
		TestContext.assertEquals(map.hashCode(), es.hashCode());
		TestContext.assertEquals(jdk.entrySet().hashCode(), es.hashCode());
		TestContext.assertEquals(map.toString(), es.toString());
		TestContext.assertTrue(((Realtime) u).toText().equals(((Realtime) es).toText()));
		final FastMap target = new FastMap();
		target.putAll(u);
		TestContext.assertTrue(target.equals(map));
		map.put("k3", "v3");
		TestContext.assertEquals(3, u.size());
		TestContext.assertEquals("v3", u.get("k3"));
		TestContext.assertEquals(3, es.size());
		TestContext.assertTrue(u.containsKey("k3"));
		TestContext.assertTrue(u.containsValue("v3"));
		TestContext.assertTrue(u.keySet().contains("k3"));
		TestContext.assertTrue(u.values().contains("v3"));
		StackContext.enter();
		try {
			int seen = 0;
			final Iterator sit = es.iterator();
			while(sit.hasNext()) {
				final Map.Entry entry = (Map.Entry) sit.next();
				TestContext.assertEquals(map.get(entry.getKey()), entry.getValue());
				TestContext.assertTrue(es.contains(entry));
				boolean threwSetVal = false;
				try {
					entry.setValue("mutated");
				}
				catch(final UnsupportedOperationException expected) {
					threwSetVal = true;
				}
				TestContext.assertTrue(threwSetVal);
				boolean threwItRemove = false;
				try {
					sit.remove();
				}
				catch(final UnsupportedOperationException expected) {
					threwItRemove = true;
				}
				TestContext.assertTrue(threwItRemove);
				++seen;
			}
			TestContext.assertEquals(3, seen);
		}
		finally {
			StackContext.exit();
		}
		TestContext.assertTrue(u.keySet() instanceof Set);
		TestContext.assertFalse(u.keySet() instanceof List);
		TestContext.assertTrue(((FastCollection) map.keySet()).unmodifiable() == u.keySet());
		TestContext.assertFalse(u.values() instanceof List);
		TestContext.assertFalse(u.values() instanceof Set);
		TestContext.assertTrue(((FastCollection) map.values()).unmodifiable() == u.values());
		jdk.put("k3", "v3");
		TestContext.assertTrue(u.keySet().equals(jdk.keySet()));
		TestContext.assertTrue(jdk.keySet().equals(u.keySet()));
		TestContext.assertEquals(jdk.keySet().hashCode(), u.keySet().hashCode());
		assertMapMutatorsThrow(u, es, jdk);
		final FastMap empty = new FastMap();
		final Map emptyUnmod = empty.unmodifiable();
		assertCollectionMutatorsThrow((Collection) emptyUnmod.keySet(), jdk.keySet());
		assertCollectionMutatorsThrow(emptyUnmod.values(), jdk.values());
		assertCollectionMutatorsThrow(emptyUnmod.entrySet(), jdk.entrySet());
		TestContext.assertTrue(map.keySet() == map.keySet());
		TestContext.assertTrue(map.entrySet() == map.entrySet());
		TestContext.assertTrue(map.values() == map.values());
		final FastMap lexMap = (useShared ? new FastMap().shared() : new FastMap())
				.setKeyComparator(FastComparator.LEXICAL)
				.setValueComparator(FastComparator.LEXICAL);
		lexMap.put("k1", Text.valueOf("v1"));
		lexMap.put("k2", "v2");
		final Map lexUnmod = lexMap.unmodifiable();
		TestContext.assertTrue(lexMap.keySet().contains(Text.valueOf("k1")));
		TestContext.assertTrue(lexUnmod.keySet().contains(Text.valueOf("k1")));
		TestContext.assertTrue(lexMap.values().contains("v1"));
		TestContext.assertTrue(lexUnmod.values().contains("v1"));
		final FastMap lexOther = new FastMap()
				.setKeyComparator(FastComparator.LEXICAL)
				.setValueComparator(FastComparator.LEXICAL);
		lexOther.put(Text.valueOf("k1"), "v1");
		lexOther.put(Text.valueOf("k2"), Text.valueOf("v2"));
		TestContext.assertTrue(lexMap.entrySet().equals(lexOther.entrySet()));
		TestContext.assertTrue(lexUnmod.entrySet().equals(lexOther.entrySet()));
		TestContext.assertEquals(lexOther.entrySet().hashCode(), lexMap.entrySet().hashCode());
		final Map.Entry lexEntry = (Map.Entry) lexOther.entrySet().iterator().next();
		TestContext.assertTrue(lexMap.entrySet().contains(lexEntry));
		TestContext.assertTrue(lexUnmod.entrySet().contains(lexEntry));
		final FastComparator entryCmp = ((FastCollection) lexMap.entrySet()).getValueComparator();
		final Map.Entry lexSelfEntry = (Map.Entry) lexMap.entrySet().iterator().next();
		final Map.Entry lexOtherMatch = (Map.Entry) lexOther.entrySet().iterator().next();
		if(!lexSelfEntry.getKey().toString().equals(lexOtherMatch.getKey().toString())) {
			final Iterator oi = lexOther.entrySet().iterator();
			oi.next();
			TestContext.assertTrue(entryCmp.areEqual(lexSelfEntry, oi.next()));
		}
		else {
			TestContext.assertTrue(entryCmp.areEqual(lexSelfEntry, lexOtherMatch));
		}
		TestContext.assertTrue(entryCmp.compare("k1", Text.valueOf("k2")) < 0);
	}
	private void assertMapMutatorsThrow(Map u, Set es, Map sample) {
		int throwsCount = 0;
		try { u.put("x", "y"); } catch(final UnsupportedOperationException e) { ++throwsCount; }
		try { u.remove("k1"); } catch(final UnsupportedOperationException e) { ++throwsCount; }
		try { u.putAll(sample); } catch(final UnsupportedOperationException e) { ++throwsCount; }
		try { u.clear(); } catch(final UnsupportedOperationException e) { ++throwsCount; }
		TestContext.assertEquals(4, throwsCount);
		assertCollectionMutatorsThrow(es, sample.entrySet());
	}
	private void assertCollectionMutatorsThrow(Collection c, Collection sample) {
		int throwsCount = 0;
		try { c.add("x"); } catch(final UnsupportedOperationException e) { ++throwsCount; }
		try { c.addAll(sample); } catch(final UnsupportedOperationException e) { ++throwsCount; }
		try { c.remove("x"); } catch(final UnsupportedOperationException e) { ++throwsCount; }
		try { c.removeAll(sample); } catch(final UnsupportedOperationException e) { ++throwsCount; }
		try { c.retainAll(sample); } catch(final UnsupportedOperationException e) { ++throwsCount; }
		try { c.clear(); } catch(final UnsupportedOperationException e) { ++throwsCount; }
		TestContext.assertEquals(6, throwsCount);
		final Iterator it = c.iterator();
		boolean itRemoveThrew = false;
		try {
			it.remove();
		}
		catch(final UnsupportedOperationException e) {
			itRemoveThrew = true;
		}
		TestContext.assertTrue(itRemoveThrew);
	}
	private void checkFastSetUnmodifiable(boolean useShared) {
		final FastSet backing = new FastSet();
		final FastCollection source = useShared ? backing.shared() : backing;
		source.add("a");
		source.add("b");
		final FastCollection uCol = source.unmodifiable();
		final FastSet uSet = (FastSet) uCol;
		TestContext.assertTrue(uSet == source.unmodifiable());
		TestContext.assertTrue(uSet instanceof Set);
		TestContext.assertFalse(uSet instanceof List);
		TestContext.assertTrue(source.equals(uSet));
		TestContext.assertTrue(uSet.equals(source));
		TestContext.assertEquals(source.hashCode(), uSet.hashCode());
		TestContext.assertEquals(source.toString(), uSet.toString());
		TestContext.assertTrue(source.toText().equals(uSet.toText()));
		source.add("c");
		TestContext.assertEquals(3, uSet.size());
		TestContext.assertTrue(uSet.contains("c"));
		StackContext.enter();
		try {
			int count = 0;
			final Iterator it = uSet.iterator();
			while(it.hasNext()) {
				TestContext.assertTrue(uSet.contains(it.next()));
				++count;
			}
			TestContext.assertEquals(3, count);
		}
		finally {
			StackContext.exit();
		}
		final HashSet sample = new HashSet();
		sample.add("a");
		final FastSet emptyBacking = new FastSet();
		final FastCollection emptySource = useShared ? emptyBacking.shared() : emptyBacking;
		final FastSet emptyUnmod = (FastSet) emptySource.unmodifiable();
		assertCollectionMutatorsThrow(emptyUnmod, sample);
		int extraThrew = 0;
		try { emptyUnmod.shared(); } catch(final UnsupportedOperationException e) { ++extraThrew; }
		try { emptyUnmod.reset(); } catch(final UnsupportedOperationException e) { ++extraThrew; }
		try { emptyUnmod.setValueComparator(backing.getValueComparator()); } catch(final UnsupportedOperationException e) { ++extraThrew; }
		TestContext.assertEquals(3, extraThrew);
	}
	private void checkFastBitSetUnmodifiable(boolean useShared) {
		final FastBitSet backing = new FastBitSet();
		final FastCollection source = useShared ? backing.shared() : backing;
		source.add(Index.valueOf(1));
		source.add(Index.valueOf(5));
		final FastCollection u = source.unmodifiable();
		TestContext.assertTrue(u == source.unmodifiable());
		TestContext.assertTrue(u instanceof Set);
		TestContext.assertFalse(u instanceof List);
		TestContext.assertTrue(source.equals(u));
		TestContext.assertTrue(u.equals(source));
		TestContext.assertEquals(source.hashCode(), u.hashCode());
		final HashSet sample = new HashSet();
		sample.add(Index.valueOf(1));
		final FastBitSet emptyBacking = new FastBitSet();
		final FastCollection emptySource = useShared ? emptyBacking.shared() : emptyBacking;
		final FastCollection emptyUnmod = emptySource.unmodifiable();
		assertCollectionMutatorsThrow(emptyUnmod, sample);
		boolean sharedThrew = false;
		try { emptyUnmod.shared(); } catch(final UnsupportedOperationException e) { sharedThrew = true; }
		TestContext.assertTrue(sharedThrew);
	}
	private void checkListViews(boolean isTable, boolean useShared) {
		final FastCollection backing = isTable ? (FastCollection) new FastTable() : new FastList();
		final FastCollection source = useShared ? backing.shared() : backing;
		source.add("a");
		source.add("b");
		source.add("c");
		source.add("d");
		final FastCollection u = source.unmodifiable();
		final List uList = (List) u;
		TestContext.assertTrue(u == source.unmodifiable());
		TestContext.assertEquals(isTable, u instanceof RandomAccess);
		TestContext.assertTrue(source.equals(u));
		TestContext.assertTrue(u.equals(source));
		TestContext.assertEquals(source.hashCode(), u.hashCode());
		TestContext.assertEquals(source.toString(), u.toString());
		TestContext.assertTrue(source.toText().equals(u.toText()));
		checkListIteratorBehavior(uList, false);
		StackContext.enter();
		try {
			checkListIteratorBehavior(uList, true);
		}
		finally {
			StackContext.exit();
		}
		final List sub = uList.subList(1, 3);
		TestContext.assertEquals(isTable, sub instanceof RandomAccess);
		TestContext.assertEquals(2, sub.size());
		TestContext.assertEquals("b", sub.get(0));
		TestContext.assertEquals("c", sub.get(1));
		final List backingSub = ((List) source).subList(1, 3);
		TestContext.assertTrue(sub.equals(backingSub));
		TestContext.assertTrue(backingSub.equals(sub));
		TestContext.assertEquals(backingSub.hashCode(), sub.hashCode());
		final List nested = sub.subList(1, 2);
		TestContext.assertEquals(isTable, nested instanceof RandomAccess);
		TestContext.assertEquals(1, nested.size());
		TestContext.assertEquals("c", nested.get(0));
		checkListIteratorBehavior(sub, false);
		final ArrayList sample = new ArrayList();
		sample.add("x");
		assertListMutatorsThrow(sub, sample);
		((List) backing).set(2, "C");
		TestContext.assertEquals("C", sub.get(1));
		TestContext.assertEquals("C", nested.get(0));
		((List) backing).set(2, "c");
		if(isTable) {
			boolean rmRangeThrew = false;
			try {
				((FastTable) u).removeRange(0, 1);
			}
			catch(final UnsupportedOperationException e) {
				rmRangeThrew = true;
			}
			TestContext.assertTrue(rmRangeThrew);
			if(useShared) {
				final FastTable sharedRm = (FastTable) new FastTable().shared();
				sharedRm.add("x");
				sharedRm.add("y");
				sharedRm.add("z");
				sharedRm.removeRange(1, 2);
				TestContext.assertEquals(2, sharedRm.size());
				TestContext.assertEquals("x", sharedRm.get(0));
				TestContext.assertEquals("z", sharedRm.get(1));
			}
		}
		final FastCollection emptySource = useShared
				? (isTable ? new FastTable().shared() : new FastList().shared())
				: (isTable ? (FastCollection) new FastTable() : new FastList());
		assertListMutatorsThrow((List) emptySource.unmodifiable(), sample);
	}
	private void checkListIteratorBehavior(List list, boolean checkBounds) {
		final ListIterator lit = list.listIterator();
		TestContext.assertFalse(lit.hasPrevious());
		TestContext.assertEquals(0, lit.nextIndex());
		TestContext.assertEquals(-1, lit.previousIndex());
		int i = 0;
		while(lit.hasNext()) {
			TestContext.assertEquals(list.get(i), lit.next());
			++i;
		}
		TestContext.assertEquals(list.size(), i);
		while(lit.hasPrevious()) {
			--i;
			TestContext.assertEquals(list.get(i), lit.previous());
		}
		TestContext.assertEquals(0, i);
		final ListIterator mid = list.listIterator(1);
		TestContext.assertTrue(mid.hasPrevious());
		TestContext.assertEquals(1, mid.nextIndex());
		TestContext.assertEquals(0, mid.previousIndex());
		TestContext.assertEquals(list.get(1), mid.next());
		int throwsCount = 0;
		try { mid.set("z"); } catch(final UnsupportedOperationException e) { ++throwsCount; }
		try { mid.add("z"); } catch(final UnsupportedOperationException e) { ++throwsCount; }
		try { mid.remove(); } catch(final UnsupportedOperationException e) { ++throwsCount; }
		TestContext.assertEquals(3, throwsCount);
		if(checkBounds) {
			boolean badNeg = false;
			try { list.listIterator(-1); } catch(final IndexOutOfBoundsException e) { badNeg = true; }
			TestContext.assertTrue(badNeg);
			boolean badHigh = false;
			try { list.listIterator(list.size() + 1); } catch(final IndexOutOfBoundsException e) { badHigh = true; }
			TestContext.assertTrue(badHigh);
			boolean noMore = false;
			try { lit.previous(); } catch(final NoSuchElementException e) { noMore = true; }
			TestContext.assertTrue(noMore);
		}
	}
	private void assertListMutatorsThrow(List l, Collection sample) {
		assertCollectionMutatorsThrow(l, sample);
		int throwsCount = 0;
		try { l.add(0, "x"); } catch(final UnsupportedOperationException e) { ++throwsCount; }
		try { l.addAll(0, sample); } catch(final UnsupportedOperationException e) { ++throwsCount; }
		try { l.set(0, "x"); } catch(final UnsupportedOperationException e) { ++throwsCount; }
		try { l.remove(0); } catch(final UnsupportedOperationException e) { ++throwsCount; }
		TestContext.assertEquals(4, throwsCount);
	}
	private void checkConcurrentSharedListUnmodifiable(boolean isTable)
			throws InterruptedException {
		final FastCollection shared = isTable ? new FastTable().shared() : new FastList().shared();
		shared.add(new Integer(0));
		final List sharedList = (List) shared;
		final FastCollection unmod = shared.unmodifiable();
		final List unmodList = (List) unmod;
		TestContext.assertTrue(unmod == shared.unmodifiable());
		final Throwable[] failure = new Throwable[1];
		final Thread writer = new Thread(new Runnable() {
			public void run() {
				try {
					for(int i = 1; i <= 250; ++i) {
						final Integer val = new Integer(i);
						sharedList.set(0, val);
						shared.add(val);
						if((i & 1) == 0 && shared.size() > 2) {
							sharedList.remove(1);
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
					for(int i = 0; i < 250; ++i) {
						TestContext.assertTrue(unmod.size() >= 1);
						TestContext.assertNotNull(unmodList.get(0));
						unmod.hashCode();
						unmod.toString();
						unmod.toText();
						TestContext.assertTrue(unmod.equals(unmod));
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
	private void checkConcurrentSharedBitSetUnmodifiable()
			throws InterruptedException {
		final FastBitSet backing = new FastBitSet();
		backing.set(0);
		final FastCollection shared = backing.shared();
		final FastCollection unmod = shared.unmodifiable();
		final Throwable[] failure = new Throwable[1];
		final Thread writer = new Thread(new Runnable() {
			public void run() {
				try {
					for(int i = 1; i <= 250; ++i) {
						final int bit = (i & 127) + 1;
						shared.add(Index.valueOf(bit));
						if((i & 1) == 0) {
							shared.remove(Index.valueOf(bit));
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
					for(int i = 0; i < 250; ++i) {
						TestContext.assertTrue(unmod.size() >= 1);
						TestContext.assertTrue(unmod.contains(Index.valueOf(0)));
						final Iterator it = unmod.iterator();
						while(it.hasNext()) {
							TestContext.assertNotNull(it.next());
						}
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
	private static final class ExtFastList extends FastList {
		protected final FastList.Node newNode() {
			return new ExtNode();
		}
		private static final class ExtNode extends FastList.Node {
			private ExtNode() {
				super();
			}
			public final Object getValue() {
				return super.getValue();
			}
		}
	}
	private static final class ExtFastMap extends FastMap {
		protected final FastMap.Entry newEntry() {
			return new ExtEntry();
		}
		private static final class ExtEntry extends FastMap.Entry {
			private ExtEntry() {
				super();
			}
			public final Object getKey() {
				return super.getKey();
			}
			public final Object getValue() {
				return super.getValue();
			}
			public final Object setValue(Object value) {
				return super.setValue(value);
			}
		}
	}
	private static final class ExtLocalMap extends LocalMap {}
	private static final class ExtStandardLog extends StandardLog {
		public final Logger getLogger() {
			return super.getLogger();
		}
	}
	private final class ExtensibilitySubclassing extends TestCase {
		public String getName() {
			return "FastList.Node, FastMap.Entry, LocalMap & StandardLog extensibility";
		}
		public void execute() {}
		public void validate() {
			final ExtFastList list = new ExtFastList();
			list.add("v1");
			final FastList.Node headNext = (FastList.Node) list.head().getNext();
			TestContext.assertEquals("v1", headNext.getValue());
			TestContext.assertTrue(headNext.getNext() == list.tail());
			TestContext.assertTrue(headNext.getPrevious() == list.head());
			final ExtFastMap map = new ExtFastMap();
			final FastMap.Entry entry = map.putEntry("k1", "v1");
			TestContext.assertEquals("k1", entry.getKey());
			TestContext.assertEquals("v1", entry.getValue());
			TestContext.assertEquals("v1", entry.setValue("v2"));
			TestContext.assertEquals("v2", entry.getValue());
			final ExtLocalMap localMap = new ExtLocalMap();
			localMap.put("lk", "lv");
			TestContext.assertEquals("lv", localMap.get("lk"));
			final ExtStandardLog log = new ExtStandardLog();
			TestContext.assertNotNull(log.getLogger());
		}
	}
}