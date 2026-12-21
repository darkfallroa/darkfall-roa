// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentInventoryEnchantingNew;

public class inx
implements ndk {
    final /* synthetic */ SFComponentInventoryEnchantingNew arfc;

    public inx(SFComponentInventoryEnchantingNew sFComponentInventoryEnchantingNew) {
        this.arfc = sFComponentInventoryEnchantingNew;
    }

    @Override
    public final void observeEvent() {
        int n = this.arfc.arbb != null ? this.arfc.arbb.aobs.Type : 0;
        int n2 = this.arfc.neu();
        this.arfc.ardm = this.arfc.ndw();
        this.arfc.ndf().aofv.aaa(this.arfc.arcd, n2, n);
    }
}

