// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class nxl
implements ActionListener {
    final /* synthetic */ nxb bweu;

    nxl(nxb nxb2) {
        this.bweu = nxb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int n = this.bweu.bwei.getSelectedIndex();
        if (n != -1) {
            this.bweu.bwej.bwbl.remove(n);
        }
        this.bweu.bwei.updateUI();
    }
}

