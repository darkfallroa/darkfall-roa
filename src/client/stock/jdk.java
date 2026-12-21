// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import spenefett.gui.darkfall.equipmentfilters.SFItemListSortAndFilterFactory$ItemListOperationType;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;

public class jdk
extends jcu {
    private int ggx = 0;

    public jdk() {
    }

    public jdk(int n) {
        this.ggx = n;
    }

    @Override
    public SFItemListSortAndFilterFactory$ItemListOperationType nte() {
        return SFItemListSortAndFilterFactory$ItemListOperationType.FILTER_BY_RESOURCE_TYPE;
    }

    @Override
    public List adv(List list) {
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            hsc hsc2 = (hsc)iterator.next();
            if (SFGamelogicInfo.sby().adz(this.aba(hsc2), this.ggx)) continue;
            iterator.remove();
        }
        return list;
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        this.ggx = sFPersistence.persist("Type", this.ggx);
        return sFPersistence.isReading();
    }

    @Override
    public jdb aaa(SFPoint sFPoint, jdf jdf2) {
        return jdf2.aaa(sFPoint, this);
    }
}

