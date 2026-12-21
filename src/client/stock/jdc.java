// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.equipmentfilters.component.SFComponentAutoEquipConfigFilterByWeaponTypes;

public class jdc
implements ndq {
    final /* synthetic */ SFComponentAutoEquipConfigFilterByWeaponTypes atkt;

    public jdc(SFComponentAutoEquipConfigFilterByWeaponTypes sFComponentAutoEquipConfigFilterByWeaponTypes) {
        this.atkt = sFComponentAutoEquipConfigFilterByWeaponTypes;
    }

    public void aay(Integer n) {
        List list = ((jcw)this.atkt.atkq).ntg();
        if (list.size() > 0) {
            ((jcw)this.atkt.atkq).ntg().remove(n);
        }
    }
}

