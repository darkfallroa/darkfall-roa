// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

class fsq
implements ListSelectionListener {
    final /* synthetic */ jah dB;

    fsq(jah jah2) {
        this.dB = jah2;
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        int n2 = jah.m(this.dB).getSelectedIndex();
        if (n2 == -1) {
            return;
        }
        int n3 = (Integer)jah.j(this.dB).get(n2);
        jah.a(this.dB, n3);
        jah.q(this.dB).clearSelection();
    }
}

