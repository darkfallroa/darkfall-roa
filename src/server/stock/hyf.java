// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

class hyf
implements ListSelectionListener {
    final /* synthetic */ hjg iFA;

    hyf(hjg hjg2) {
        this.iFA = hjg2;
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        hjg.a(this.iFA, listSelectionEvent);
    }
}

