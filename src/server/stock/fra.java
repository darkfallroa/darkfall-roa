// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;

class fra
implements ActionListener {
    final /* synthetic */ JDialog YA;
    final /* synthetic */ kzz eoQ;

    fra(kzz kzz2, JDialog jDialog) {
        this.eoQ = kzz2;
        this.YA = jDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.YA.dispose();
    }
}

