// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;
import javax.swing.JList;

class fru
implements ActionListener {
    final /* synthetic */ JList bon;
    final /* synthetic */ JDialog boj;
    final /* synthetic */ jah dB;

    fru(jah jah2, JList jList, JDialog jDialog) {
        this.dB = jah2;
        this.bon = jList;
        this.boj = jDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.dB.jsM = (String)this.bon.getSelectedValue();
        this.boj.dispose();
    }
}

