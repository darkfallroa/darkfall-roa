// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

class nxi
implements ListSelectionListener {
    final /* synthetic */ nxb bwes;

    nxi(nxb nxb2) {
        this.bwes = nxb2;
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        int n = this.bwes.bwei.getSelectedIndex();
        if (n != -1) {
            this.bwes.bwej.setCurrentDirectory(new File((String)this.bwes.bwej.bwbl.get(n)));
        }
    }
}

