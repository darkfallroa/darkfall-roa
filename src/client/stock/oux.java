// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;

class oux
implements hgd {
    final /* synthetic */ ouh byuc;

    oux(ouh ouh2) {
        this.byuc = ouh2;
    }

    @Override
    public void aaa(SFResponseBase sFResponseBase, Object object) {
        mtu mtu2 = (mtu)sFResponseBase;
        this.byuc.bmqc = (int[])mtu2.bmqc.clone();
        this.byuc.byth.updateUI();
        this.byuc.byth.repaint();
        this.byuc.byth.setSelectedIndex(0);
    }
}

