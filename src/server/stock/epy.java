// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

class epy
implements ListSelectionListener {
    final /* synthetic */ fup JZ;

    epy(fup fup2) {
        this.JZ = fup2;
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        fup.b(this.JZ);
    }
}

