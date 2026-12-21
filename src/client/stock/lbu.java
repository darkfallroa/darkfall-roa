// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

class lbu
implements ndk {
    final /* synthetic */ int bbfz;
    final /* synthetic */ lbl bbga;

    lbu(lbl lbl2, int n) {
        this.bbga = lbl2;
        this.bbfz = n;
    }

    @Override
    public void observeEvent() {
        if (this.bbga.bbfj[this.bbfz] != null) {
            ((SFGuiDarkfall)this.bbga.axfv).mfz().aofz.bkk(this.bbga.bbfj[this.bbfz]);
        }
    }
}

