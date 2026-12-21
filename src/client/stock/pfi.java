// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JPanel;

class pfi
implements ActionListener {
    final /* synthetic */ JPanel bzxj;
    final /* synthetic */ pev bzxk;

    pfi(pev pev2, JPanel jPanel) {
        this.bzxk = pev2;
        this.bzxj = jPanel;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzxk.bzwn.remove((Component)this.bzxj);
        this.bzxk.bzwn.revalidate();
    }
}

