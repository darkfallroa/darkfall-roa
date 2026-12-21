// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

class axr
implements ListSelectionListener {
    final /* synthetic */ iav bok;

    axr(iav iav2) {
        this.bok = iav2;
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        int n2 = iav.g(this.bok).getSelectedIndex();
        if (n2 < 0 || n2 >= iav.c(this.bok).cjg().size()) {
            return;
        }
        iav.h(this.bok).dD(((fir)iav.c(this.bok).cjg().get(n2)).getGUID());
    }
}

