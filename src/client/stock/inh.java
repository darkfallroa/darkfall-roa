// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentInventoryEnchantingNew;

public class inh
implements ndk {
    final /* synthetic */ SFComponentInventoryEnchantingNew arem;

    public inh(SFComponentInventoryEnchantingNew sFComponentInventoryEnchantingNew) {
        this.arem = sFComponentInventoryEnchantingNew;
    }

    @Override
    public final void observeEvent() {
        String string = this.arem.arcq != null ? this.arem.arcq.pvj().mvl() : "";
        this.arem.bba(string);
        if (this.arem.arcm != null) {
            this.arem.arcm.nqs();
        }
    }
}

