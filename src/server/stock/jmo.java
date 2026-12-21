// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

class jmo
implements ListSelectionListener {
    final /* synthetic */ bnn aCG;

    jmo(bnn bnn2) {
        this.aCG = bnn2;
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        bnn.i(this.aCG);
    }
}

