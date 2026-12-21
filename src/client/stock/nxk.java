// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class nxk
implements ActionListener {
    final /* synthetic */ nxb bwet;

    nxk(nxb nxb2) {
        this.bwet = nxb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        lqo lqo2 = this.bwet.bwej.tfb();
        this.bwet.bwej.bwbl.add(lqo2.getAbsolutePath());
        this.bwet.bwei.updateUI();
    }
}

