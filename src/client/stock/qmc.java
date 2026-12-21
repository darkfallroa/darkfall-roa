// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentInventory;

class qmc
implements ndk {
    final /* synthetic */ kvt cfsm;

    qmc(jvg jvg2, kvt kvt2) {
        this.cfsm = kvt2;
    }

    @Override
    public void observeEvent() {
        SFComponentInventory sFComponentInventory = this.cfsm.vdx();
        if (sFComponentInventory != null && !sFComponentInventory.uzs()) {
            sFComponentInventory.uzt();
        }
    }
}

