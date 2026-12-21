// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.equipmentfilters.SFAutoEquipConfigFactory;
import spenefett.gui.darkfall.equipmentfilters.SFAutoEquipConfigFactory$Presets;

class hnr
implements ndk {
    final /* synthetic */ hnl amca;

    hnr(hnl hnl2) {
        this.amca = hnl2;
    }

    @Override
    public final void observeEvent() {
        kup kup2 = (kup)this.amca.ambc.pcu();
        hoa hoa2 = (hoa)kup2.pop();
        this.amca.ambc = null;
        kuw kuw2 = kup2.poq();
        SFAutoEquipConfigFactory$Presets sFAutoEquipConfigFactory$Presets = hoa2.amcj;
        if (kuw2 == hnl.ambs && sFAutoEquipConfigFactory$Presets != null) {
            jcr jcr2 = sFAutoEquipConfigFactory$Presets == SFAutoEquipConfigFactory$Presets.AUTO_GENERATE ? SFAutoEquipConfigFactory.aad(this.amca.amak) : SFAutoEquipConfigFactory.aaa(sFAutoEquipConfigFactory$Presets);
            this.amca.amak.aaa(jcr2);
            this.amca.mbg();
        }
    }
}

