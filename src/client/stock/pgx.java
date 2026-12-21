// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;

class pgx
implements ActionListener {
    final /* synthetic */ JDialog cacd;

    pgx(pgr pgr2, JDialog jDialog) {
        this.cacd = jDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cacd.dispose();
    }
}

