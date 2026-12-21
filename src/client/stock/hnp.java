// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.equipmentfilters.SFAutoEquipConfigFactory$Presets;

class hnp
implements ndk {
    final /* synthetic */ hnl ambz;

    hnp(hnl hnl2) {
        this.ambz = hnl2;
    }

    @Override
    public void observeEvent() {
        int n = this.ambz.amba.bbks.pca();
        if (n == -1) {
            return;
        }
        String string = this.ambz.amba.bbll.diy(n);
        SFAutoEquipConfigFactory$Presets sFAutoEquipConfigFactory$Presets = SFAutoEquipConfigFactory$Presets.fromLabel(string);
        if (sFAutoEquipConfigFactory$Presets == null) {
            return;
        }
        this.ambz.ambc = this.ambz.amai.aaa("This will overwrite your current configuration. Continue?", null, new kuw[]{hnl.ambs, hnl.ambt}, new hoa(sFAutoEquipConfigFactory$Presets), hnl.ambs, hnl.ambt, this.ambz.ambu);
    }
}

