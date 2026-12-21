// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

class ovj
implements ListSelectionListener {
    final /* synthetic */ ovg bywd;

    ovj(ovg ovg2) {
        this.bywd = ovg2;
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        this.bywd.tse();
    }
}

