// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentInventory;

public class imv
implements ndk {
    final /* synthetic */ SFComponentInventory arah;

    public imv(SFComponentInventory sFComponentInventory) {
        this.arah = sFComponentInventory;
    }

    @Override
    public final void observeEvent() {
        if (!this.arah.Initialized) {
            return;
        }
        if (this.arah.nde().anuw.otu()) {
            this.arah.axfv.axkj.aag(this.arah.aqzx);
            return;
        }
        this.arah.ndd();
    }
}

