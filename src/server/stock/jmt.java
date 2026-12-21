// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

class jmt
implements ListSelectionListener {
    final /* synthetic */ bnn aCG;

    jmt(bnn bnn2) {
        this.aCG = bnn2;
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        int n2 = bnn.g(this.aCG).getSelectedIndex();
        if (n2 == -1) {
            this.aCG.iH(1);
        } else {
            this.aCG.iH(((guf)bnn.e((bnn)this.aCG).get((int)n2)).hGh);
        }
    }
}

