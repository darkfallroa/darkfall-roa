// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gui.darkfall.equipmentfilters.component.SFComponentAutoEquipConfigFilterByWeaponTypes;
import spenefett.util.SFPoint;

public class jdd
implements ndq {
    final /* synthetic */ SFComponentAutoEquipConfigFilterByWeaponTypes atku;

    public jdd(SFComponentAutoEquipConfigFilterByWeaponTypes sFComponentAutoEquipConfigFilterByWeaponTypes) {
        this.atku = sFComponentAutoEquipConfigFilterByWeaponTypes;
    }

    public void abc(SFPoint sFPoint) {
        List list = ((jcw)this.atku.atkq).ntg();
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = (SFInventoryConstants$WeaponTypes)list.get(sFPoint.X);
        list.set(sFPoint.X, (SFInventoryConstants$WeaponTypes)list.get(sFPoint.Y));
        list.set(sFPoint.Y, sFInventoryConstants$WeaponTypes);
    }

    @Override
    public /* synthetic */ void aay(Object object) {
        this.abc((SFPoint)object);
    }
}

