// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.equipmentfilters.SFItemListSortAndFilterFactory;
import spenefett.gui.darkfall.equipmentfilters.SFItemListSortAndFilterFactory$ItemListOperationType;
import spenefett.util.IPersistable;
import spenefett.util.IPersistor;
import spenefett.util.SFPersistence;

public class jcx
implements IPersistor {
    private static final String atkc = "Type";
    private static final String atkd = "ILO";

    public SFItemListSortAndFilterFactory aaa(SFPersistence sFPersistence, SFItemListSortAndFilterFactory sFItemListSortAndFilterFactory) {
        if (!(sFPersistence.isReading() || sFItemListSortAndFilterFactory != null && sFItemListSortAndFilterFactory.nth() != null)) {
            return null;
        }
        jcu jcu2 = sFPersistence.isReading() ? null : sFItemListSortAndFilterFactory.nth();
        SFItemListSortAndFilterFactory$ItemListOperationType sFItemListSortAndFilterFactory$ItemListOperationType = sFPersistence.isReading() ? SFItemListSortAndFilterFactory$ItemListOperationType.ABSTRACT : jcu2.nte();
        sFItemListSortAndFilterFactory$ItemListOperationType = (SFItemListSortAndFilterFactory$ItemListOperationType)sFPersistence.persist(atkc, sFItemListSortAndFilterFactory$ItemListOperationType);
        if (sFPersistence.isReading()) {
            jcu2 = SFItemListSortAndFilterFactory.aaa(sFItemListSortAndFilterFactory$ItemListOperationType);
            sFPersistence.persist(atkd, jcu2);
        } else {
            SFPersistence sFPersistence2 = sFPersistence.newScope(atkd);
            jcu2.persistentPersist(sFPersistence2);
        }
        return new SFItemListSortAndFilterFactory(jcu2);
    }

    @Override
    public /* synthetic */ IPersistable persist(SFPersistence sFPersistence, IPersistable iPersistable) {
        return this.aaa(sFPersistence, (SFItemListSortAndFilterFactory)iPersistable);
    }
}

