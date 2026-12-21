// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class out
implements ActionListener {
    final /* synthetic */ ouh bytw;

    out(ouh ouh2) {
        this.bytw = ouh2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int n = this.bytw.byth.getSelectedIndex();
        if (n == -1) {
            return;
        }
        this.bytw.bytk = -1;
        this.bytw.tsd();
        if (this.bytw.bytk != -1) {
            this.bytw.bmqc[n] = this.bytw.bytk;
            mop mop2 = (mop)this.bytw.bwdk.atj(4104);
            mop2.bmqc = (int[])this.bytw.bmqc.clone();
            this.bytw.bwdk.aaa(mop2, null, null);
            this.bytw.byth.updateUI();
            this.bytw.byth.repaint();
        }
    }
}

