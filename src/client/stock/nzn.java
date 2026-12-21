// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

class nzn
implements ListSelectionListener {
    final /* synthetic */ nzl bwiv;

    nzn(nzl nzl2) {
        this.bwiv = nzl2;
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        this.bwiv.aaa(listSelectionEvent);
    }
}

