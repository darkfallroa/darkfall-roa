// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentInventory;

public class imu
implements ndk {
    final /* synthetic */ SFComponentInventory arag;

    public imu(SFComponentInventory sFComponentInventory) {
        this.arag = sFComponentInventory;
    }

    @Override
    public void observeEvent() {
        this.arag.bcd(false);
    }
}

