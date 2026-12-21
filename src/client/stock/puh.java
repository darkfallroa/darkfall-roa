// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

class puh
implements ListSelectionListener {
    final /* synthetic */ pug cbnw;

    puh(pug pug2) {
        this.cbnw = pug2;
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        this.cbnw.aaa(listSelectionEvent);
    }
}

