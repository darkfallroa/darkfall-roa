// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.List;
import spenefett.gui.darkfall.equipmentfilters.SFItemListSortAndFilterFactory$ItemListOperationType;
import spenefett.util.SFPoint;

public class jdq
extends jcu {
    @Override
    public SFItemListSortAndFilterFactory$ItemListOperationType nte() {
        return SFItemListSortAndFilterFactory$ItemListOperationType.SORT_BY_WEAPON_DAMAGE;
    }

    @Override
    public List adv(List list) {
        Collections.sort(list, new jdr(this));
        return list;
    }

    float abd(hsc hsc2) {
        return this.abb(hsc2) ? -1.0f : this.aay(hsc2);
    }

    @Override
    public jdb aaa(SFPoint sFPoint, jdf jdf2) {
        return jdf2.aaa(sFPoint, this);
    }
}

