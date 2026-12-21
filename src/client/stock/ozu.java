// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

class ozu
implements ListSelectionListener {
    final /* synthetic */ ozk bzgt;

    ozu(ozk ozk2) {
        this.bzgt = ozk2;
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        int n = this.bzgt.bzgc.getSelectedIndex();
        if (n == -1) {
            return;
        }
        int n2 = (Integer)this.bzgt.bzgb.get(n);
        this.bzgt.aba(n2);
        this.bzgt.bzfh.clearSelection();
    }
}

