// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

class dik
implements ListSelectionListener {
    final /* synthetic */ apt erX;

    dik(apt apt2) {
        this.erX = apt2;
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        int n2 = apt.a(this.erX).getSelectedIndex();
        if (n2 != -1) {
            this.erX.aOg.setCurrentDirectory(new File((String)krn.g(this.erX.aOg).get(n2)));
        }
    }
}

