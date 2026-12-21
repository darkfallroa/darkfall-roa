// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.equipmentfilters.SFItemListSortAndFilterFactory;
import spenefett.gui.darkfall.equipmentfilters.SFItemListSortAndFilterFactory$ItemListOperationType;
import spenefett.util.SFPoint;

public class jdx
extends jcv {
    public jdx() {
    }

    public jdx(boolean bl) {
        super(bl);
    }

    @Override
    public SFItemListSortAndFilterFactory$ItemListOperationType nte() {
        return SFItemListSortAndFilterFactory$ItemListOperationType.SORT_AND_FILTER_BY_WEAPON_SPEED;
    }

    @Override
    public List adv(List list) {
        SFItemListSortAndFilterFactory.bdk(this.atjy).adv(list);
        if (list.size() == 0) {
            return list;
        }
        float f = this.aac((hsc)list.get(0), this.atjy);
        SFItemListSortAndFilterFactory.aaf(f, this.atjy).adv(list);
        return list;
    }

    @Override
    public jdb aaa(SFPoint sFPoint, jdf jdf2) {
        return jdf2.aaa(sFPoint, this);
    }
}

