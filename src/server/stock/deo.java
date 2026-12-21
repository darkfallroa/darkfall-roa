// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class deo
implements ActionListener {
    final /* synthetic */ lbx epG;

    deo(lbx lbx2) {
        this.epG = lbx2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        lbx.a(this.epG);
    }
}

