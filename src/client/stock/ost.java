// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

class ost
implements ListSelectionListener {
    final /* synthetic */ osn byqc;

    ost(osn osn2) {
        this.byqc = osn2;
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        int n = this.byqc.bypp.getSelectedIndex();
        if (n < 0 || n >= this.byqc.bypq.jzc().size()) {
            return;
        }
        this.byqc.bwdk.bdu(((dws)this.byqc.bypq.jzc().get(n)).getGUID());
    }
}

