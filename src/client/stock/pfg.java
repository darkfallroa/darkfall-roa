// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

class pfg
implements ActionListener {
    final /* synthetic */ pev bzxh;

    pfg(pev pev2) {
        this.bzxh = pev2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string;
        int n;
        if (this.bzxh.bzwt != null && (n = JOptionPane.showInternalConfirmDialog(this.bzxh.bzma, "Do you Want To Remove Missile Info [" + (string = this.bzxh.bzwt.getName()) + "]")) == 0) {
            this.bzxh.bzws.remove(string);
            this.bzxh.bzuw.remove(string);
            this.bzxh.bzux.revalidate();
            this.bzxh.txx();
        }
    }
}

