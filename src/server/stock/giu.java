// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;

class giu
implements jlq {
    final /* synthetic */ bnn aCG;

    giu(bnn bnn2) {
        this.aCG = bnn2;
    }

    @Override
    public void a(SFResponseBase sFResponseBase, Object object) {
        ipm ipm2 = (ipm)sFResponseBase;
        bnn.a(this.aCG, (int[])ipm2.aHq.clone());
        bnn.a(this.aCG).updateUI();
        bnn.a(this.aCG).repaint();
        bnn.a(this.aCG).setSelectedIndex(0);
    }
}

