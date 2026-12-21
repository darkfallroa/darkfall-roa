// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;

class osy
implements ActionListener {
    final /* synthetic */ JDialog byqj;

    osy(osn osn2, JDialog jDialog) {
        this.byqj = jDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.byqj.dispose();
    }
}

