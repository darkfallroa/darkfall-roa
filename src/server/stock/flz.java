// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

class flz
implements ListSelectionListener {
    final /* synthetic */ hvs dYV;

    flz(hvs hvs2) {
        this.dYV = hvs2;
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        hvs.a(this.dYV, listSelectionEvent);
    }
}

