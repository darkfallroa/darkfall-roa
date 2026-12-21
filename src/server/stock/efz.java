// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

class efz
implements ListSelectionListener {
    final /* synthetic */ bkt fiJ;

    efz(bkt bkt2) {
        this.fiJ = bkt2;
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        bkt.a(this.fiJ, listSelectionEvent);
    }
}

