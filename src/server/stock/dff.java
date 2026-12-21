// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class dff
implements ActionListener {
    final /* synthetic */ lbx epG;

    dff(lbx lbx2) {
        this.epG = lbx2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        lbx.a(this.epG, null);
        this.epG.setVisible(false);
    }
}

