// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;

class kly
implements ActionListener {
    final /* synthetic */ JDialog kzZ;
    final /* synthetic */ apt erX;

    kly(apt apt2, JDialog jDialog) {
        this.erX = apt2;
        this.kzZ = jDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.kzZ.dispose();
    }
}

