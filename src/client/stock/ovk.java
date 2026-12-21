// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

class ovk
implements ListSelectionListener {
    final /* synthetic */ ovg bywe;

    ovk(ovg ovg2) {
        this.bywe = ovg2;
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        int n = this.bywe.byvf.getSelectedIndex();
        if (n == -1) {
            return;
        }
        if (n >= this.bywe.byvv.size()) {
            return;
        }
        Integer[] integerArray = new Integer[this.bywe.byvv.size()];
        integerArray = this.bywe.byvv.toArray(integerArray);
        this.bywe.edf(integerArray[n]);
    }
}

