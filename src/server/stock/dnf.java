// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

class dnf
implements ListSelectionListener {
    final /* synthetic */ hff ewR;

    dnf(hff hff2) {
        this.ewR = hff2;
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        hff.a(this.ewR, listSelectionEvent);
    }
}

