// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class nxn
implements ActionListener {
    final /* synthetic */ nxb bwew;

    nxn(nxb nxb2) {
        this.bwew = nxb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int n = this.bwew.bwei.getSelectedIndex();
        if (n != -1 && n < this.bwew.bwej.bwbl.size() - 1) {
            String string = (String)this.bwew.bwej.bwbl.remove(n);
            this.bwew.bwej.bwbl.add(n + 1, string);
            this.bwew.bwei.setSelectedIndex(n + 1);
        }
        this.bwew.bwei.updateUI();
    }
}

