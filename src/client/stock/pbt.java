// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

class pbt
implements ListSelectionListener {
    final /* synthetic */ pbs bzkr;

    pbt(pbs pbs2) {
        this.bzkr = pbs2;
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        this.bzkr.aab(listSelectionEvent);
    }
}

