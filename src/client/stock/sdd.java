// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

class sdd
implements ndk {
    final /* synthetic */ int cups;
    final /* synthetic */ qyy cupt;

    sdd(qyy qyy2, int n) {
        this.cupt = qyy2;
        this.cups = n;
    }

    @Override
    public final void observeEvent() {
        SFGuiManagerDarkfall sFGuiManagerDarkfall = this.cupt.ckbo.mfz();
        if (sFGuiManagerDarkfall != null && sFGuiManagerDarkfall.aogo != null) {
            sFGuiManagerDarkfall.aogo.dcy(this.cups);
        }
    }
}

