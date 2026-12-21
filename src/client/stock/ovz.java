// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ovz
implements ChangeListener {
    final /* synthetic */ ovg bywt;

    ovz(ovg ovg2) {
        this.bywt = ovg2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        if (this.bywt.byvn.getSelectedIndex() == 0) {
            this.bywt.byup.setSelected(true);
            this.bywt.byuq.setEnabled(true);
            this.bywt.byur.setEnabled(true);
        } else if (this.bywt.byvn.getSelectedIndex() == 1) {
            this.bywt.byus.setSelected(true);
            this.bywt.byuq.setEnabled(false);
            this.bywt.byur.setEnabled(false);
        } else if (this.bywt.byvn.getSelectedIndex() == 2) {
            this.bywt.byus.setSelected(true);
            this.bywt.byuq.setEnabled(false);
            this.bywt.byur.setEnabled(false);
        }
        this.bywt.tse();
        if (this.bywt.byvn.getSelectedIndex() == 2) {
            this.bywt.brl(true);
            this.bywt.tsr();
        } else {
            this.bywt.brl(false);
        }
    }
}

