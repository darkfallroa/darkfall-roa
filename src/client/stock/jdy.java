// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.List;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gui.darkfall.equipmentfilters.SFItemListSortAndFilterFactory;
import spenefett.gui.darkfall.equipmentfilters.SFItemListSortAndFilterFactory$ItemListOperationType;
import spenefett.util.SFPoint;

public class jdy
extends jcw {
    public jdy() {
    }

    public jdy(List list) {
        super(list);
    }

    @Override
    public SFItemListSortAndFilterFactory$ItemListOperationType nte() {
        return SFItemListSortAndFilterFactory$ItemListOperationType.SORT_AND_FILTER_BY_WEAPON_TYPES;
    }

    @Override
    public List adv(List list) {
        SFItemListSortAndFilterFactory.adw(this.atjz).adv(list);
        if (list.size() == 0) {
            return list;
        }
        SFItemListSortAndFilterFactory.adx(this.atjz).adv(list);
        if (list.size() == 0) {
            return list;
        }
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.abc((hsc)list.get(list.size() - 1));
        SFItemListSortAndFilterFactory.adw(Collections.singletonList(sFInventoryConstants$WeaponTypes)).adv(list);
        return list;
    }

    @Override
    public jdb aaa(SFPoint sFPoint, jdf jdf2) {
        return jdf2.aaa(sFPoint, this);
    }
}

