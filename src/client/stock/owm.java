// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class owm
implements ActionListener {
    final /* synthetic */ ovg byxg;

    owm(ovg ovg2) {
        this.byxg = ovg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int n = this.byxg.byve.getSelectedIndex();
        if (n == -1) {
            return;
        }
        this.byxg.bytk = -1;
        this.byxg.tsd();
        if (this.byxg.bytk != -1) {
            Object object;
            if (n >= this.byxg.bmqc.length) {
                object = new int[n + 1];
                for (int i = 0; i < ((int[])object).length; ++i) {
                    object[i] = i < this.byxg.bmqc.length ? this.byxg.bmqc[i] : 0;
                }
                this.byxg.bmqc = object;
            }
            this.byxg.bmqc[n] = this.byxg.bytk;
            object = (mop)this.byxg.bwdk.atj(4104);
            object.bmqc = (int[])this.byxg.bmqc.clone();
            this.byxg.bwdk.aaa((mfr)object, null, null);
            this.byxg.byve.updateUI();
            this.byxg.byve.repaint();
        }
    }
}

