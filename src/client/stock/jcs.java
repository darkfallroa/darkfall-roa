// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.equipmentfilters.SFItemListSortAndFilterFactory;
import spenefett.util.IPersistable;
import spenefett.util.IPersistor;
import spenefett.util.SFPersistence;

class jcs
implements IPersistor {
    jcs() {
    }

    public jcr aaa(SFPersistence sFPersistence, jcr jcr2) {
        boolean bl = sFPersistence.persist("Enabled", jcr2.owh);
        int n = sFPersistence.persist("FiltersCount", jcr2.atjm.size());
        SFPersistence sFPersistence2 = sFPersistence.newScope("Filters");
        List<jcu> list = sFPersistence.isReading() ? new ArrayList() : jcr2.atjm;
        for (int i = 0; i < n; ++i) {
            SFItemListSortAndFilterFactory sFItemListSortAndFilterFactory;
            String string = String.format("Filter%d", i + 1);
            if (sFPersistence.isReading()) {
                sFItemListSortAndFilterFactory = (SFItemListSortAndFilterFactory)sFPersistence2.persist(string, null, SFItemListSortAndFilterFactory.atkb);
                list.add(sFItemListSortAndFilterFactory.nth());
                continue;
            }
            sFItemListSortAndFilterFactory = new SFItemListSortAndFilterFactory((jcu)jcr2.atjm.get(i));
            sFPersistence2.persist(string, sFItemListSortAndFilterFactory, SFItemListSortAndFilterFactory.atkb);
        }
        if (sFPersistence.isReading()) {
            return new jcr(bl, list);
        }
        return jcr2;
    }

    @Override
    public /* synthetic */ IPersistable persist(SFPersistence sFPersistence, IPersistable iPersistable) {
        return this.aaa(sFPersistence, (jcr)iPersistable);
    }
}

