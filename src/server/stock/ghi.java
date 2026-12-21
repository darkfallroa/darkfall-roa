// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

class ghi
implements ListSelectionListener {
    final /* synthetic */ bnn aCG;

    ghi(bnn bnn2) {
        this.aCG = bnn2;
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        int n2 = bnn.j(this.aCG).getSelectedIndex();
        if (n2 == -1) {
            return;
        }
        if (n2 >= bnn.f(this.aCG).size()) {
            return;
        }
        Integer[] integerArray = new Integer[bnn.f(this.aCG).size()];
        integerArray = bnn.f(this.aCG).toArray(integerArray);
        this.aCG.iH(integerArray[n2]);
    }
}

