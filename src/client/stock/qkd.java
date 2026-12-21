// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentInventory;

class qkd
implements ndk {
    final /* synthetic */ SFComponentInventory cfkv;
    final /* synthetic */ ndk cfkw;

    qkd(SFComponentInventory sFComponentInventory, ndk ndk2) {
        this.cfkv = sFComponentInventory;
        this.cfkw = ndk2;
    }

    @Override
    public void observeEvent() {
        if (!this.cfkv.uzs()) {
            this.cfkv.uzt();
        }
        this.cfkw.observeEvent();
    }
}

