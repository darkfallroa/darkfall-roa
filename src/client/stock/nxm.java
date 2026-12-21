// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class nxm
implements ActionListener {
    final /* synthetic */ nxb bwev;

    nxm(nxb nxb2) {
        this.bwev = nxb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int n = this.bwev.bwei.getSelectedIndex();
        if (n != -1 && n > 0) {
            String string = (String)this.bwev.bwej.bwbl.remove(n);
            this.bwev.bwej.bwbl.add(n - 1, string);
            this.bwev.bwei.setSelectedIndex(n - 1);
        }
        this.bwev.bwei.updateUI();
    }
}

