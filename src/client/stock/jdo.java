// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.List;
import spenefett.gui.darkfall.equipmentfilters.SFItemListSortAndFilterFactory$ItemListOperationType;
import spenefett.util.SFPoint;

public class jdo
extends jcu {
    @Override
    public SFItemListSortAndFilterFactory$ItemListOperationType nte() {
        return SFItemListSortAndFilterFactory$ItemListOperationType.SORT_BY_ITEM_RANK;
    }

    @Override
    public List adv(List list) {
        Collections.sort(list, new jdp(this));
        return list;
    }

    @Override
    public jdb aaa(SFPoint sFPoint, jdf jdf2) {
        return jdf2.aaa(sFPoint, this);
    }

    static /* synthetic */ float aaa(jdo jdo2, hsc hsc2) {
        return jdo2.aaz(hsc2);
    }

    static /* synthetic */ float aab(jdo jdo2, hsc hsc2) {
        return jdo2.aaz(hsc2);
    }
}

