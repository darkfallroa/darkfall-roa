// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.equipmentfilters.component.SFComponentAutoEquipConfigFilterByWeaponTypes;
import spenefett.gui.darkfall.equipmentfilters.component.SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig;

public class jde
implements ndk {
    final /* synthetic */ jcw atkv;
    final /* synthetic */ SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig atkw;
    final /* synthetic */ SFComponentAutoEquipConfigFilterByWeaponTypes atkx;

    public jde(SFComponentAutoEquipConfigFilterByWeaponTypes sFComponentAutoEquipConfigFilterByWeaponTypes, jcw jcw2, SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig weaponTypeSpriteConfig) {
        this.atkx = sFComponentAutoEquipConfigFilterByWeaponTypes;
        this.atkv = jcw2;
        this.atkw = weaponTypeSpriteConfig;
    }

    @Override
    public void observeEvent() {
        this.atkv.ntg().add(this.atkw.WeaponType);
        this.atkx.atkr.abe(this.atkx.aad(this.atkw.WeaponType));
    }
}

