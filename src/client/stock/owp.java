// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

class owp
implements ListSelectionListener {
    final /* synthetic */ ovg byxj;

    owp(ovg ovg2) {
        this.byxj = ovg2;
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        int n = this.byxj.byvd.getSelectedIndex();
        if (n == -1) {
            this.byxj.edf(1);
        } else {
            this.byxj.edf(((dvg)this.byxj.byvw.get((int)n)).zor);
        }
    }
}

