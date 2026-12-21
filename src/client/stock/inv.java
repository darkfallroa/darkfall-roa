// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentInventoryEnchantingNew;

public class inv
implements ndk {
    final /* synthetic */ SFComponentInventoryEnchantingNew arfa;

    public inv(SFComponentInventoryEnchantingNew sFComponentInventoryEnchantingNew) {
        this.arfa = sFComponentInventoryEnchantingNew;
    }

    @Override
    public final void observeEvent() {
        boolean bl = this.arfa.ardv = !this.arfa.ardv;
        if (this.arfa.ardw != null) {
            this.arfa.ardw.setText((this.arfa.ardv ? nfb.brhz : nfb.brhy).fjh());
        }
        if (this.arfa.arcu != null) {
            this.arfa.aah(this.arfa.arcu);
        }
    }
}

