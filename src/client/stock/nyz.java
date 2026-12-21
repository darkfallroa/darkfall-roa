// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

class nyz
implements ListSelectionListener {
    final /* synthetic */ nyx bwhq;

    nyz(nyx nyx2) {
        this.bwhq = nyx2;
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        this.bwhq.aaa(listSelectionEvent);
    }
}

