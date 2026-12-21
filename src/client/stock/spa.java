// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;

class spa
implements hgd {
    final /* synthetic */ ovg cysr;

    spa(ovg ovg2) {
        this.cysr = ovg2;
    }

    @Override
    public void aaa(SFResponseBase sFResponseBase, Object object) {
        mtu mtu2 = (mtu)sFResponseBase;
        this.cysr.bmqc = (int[])mtu2.bmqc.clone();
        this.cysr.byve.updateUI();
        this.cysr.byve.repaint();
        this.cysr.byve.setSelectedIndex(0);
    }
}

