// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.List;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gui.darkfall.equipmentfilters.SFItemListSortAndFilterFactory$ItemListOperationType;
import spenefett.util.SFPoint;

public class jdu
extends jcw {
    public jdu() {
    }

    public jdu(List list) {
        super(list);
    }

    @Override
    public SFItemListSortAndFilterFactory$ItemListOperationType nte() {
        return SFItemListSortAndFilterFactory$ItemListOperationType.SORT_BY_WEAPON_TYPES;
    }

    @Override
    public List adv(List list) {
        Collections.sort(list, new jdv(this));
        return list;
    }

    int abf(hsc hsc2) {
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.abc(hsc2);
        if (sFInventoryConstants$WeaponTypes == null) {
            return -1;
        }
        int n = this.abb(hsc2) ? this.atjz.size() : 0;
        return this.atjz.indexOf(sFInventoryConstants$WeaponTypes) + n;
    }

    @Override
    public jdb aaa(SFPoint sFPoint, jdf jdf2) {
        return jdf2.aaa(sFPoint, this);
    }
}

