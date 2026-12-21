// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;

class epj
implements jlq {
    final /* synthetic */ fup JZ;

    epj(fup fup2) {
        this.JZ = fup2;
    }

    @Override
    public void a(SFResponseBase sFResponseBase, Object object) {
        ipm ipm2 = (ipm)sFResponseBase;
        fup.a(this.JZ, (int[])ipm2.aHq.clone());
        fup.j(this.JZ).updateUI();
        fup.j(this.JZ).repaint();
        fup.j(this.JZ).setSelectedIndex(0);
    }
}

