// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;

class sap
implements ndk {
    final /* synthetic */ int cttm;
    final /* synthetic */ irh cttn;

    sap(irh irh2, int n) {
        this.cttn = irh2;
        this.cttm = n;
    }

    @Override
    public final void observeEvent() {
        this.cttn.aaa(this.cttn.ctrg[this.cttm], (SFComponent)this.cttn.ctre[this.cttm]);
    }
}

