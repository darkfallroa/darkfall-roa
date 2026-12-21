// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gui.darkfall.equipmentfilters.SFItemListSortAndFilterFactory$ItemListOperationType;
import spenefett.util.SFPoint;

public class jdn
extends jcw {
    public jdn() {
    }

    public jdn(List list) {
        super(list);
    }

    @Override
    public SFItemListSortAndFilterFactory$ItemListOperationType nte() {
        return SFItemListSortAndFilterFactory$ItemListOperationType.FILTER_BY_WEAPON_TYPES;
    }

    @Override
    public List adv(List list) {
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            hsc hsc2 = (hsc)iterator.next();
            SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = SFInventoryConstants$WeaponTypes.getWeaponType(hsc2.mkj().getResourceType());
            if (this.atjz.contains(sFInventoryConstants$WeaponTypes)) continue;
            iterator.remove();
        }
        return list;
    }

    @Override
    public jdb aaa(SFPoint sFPoint, jdf jdf2) {
        return jdf2.aaa(sFPoint, this);
    }
}

