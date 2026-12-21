// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;
import javax.swing.JList;

class eqg
implements ActionListener {
    final /* synthetic */ JList bon;
    final /* synthetic */ JDialog boj;
    final /* synthetic */ fup JZ;

    eqg(fup fup2, JList jList, JDialog jDialog) {
        this.JZ = fup2;
        this.bon = jList;
        this.boj = jDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.JZ.cGQ = this.bon.getSelectedIndex();
        this.boj.dispose();
    }
}

