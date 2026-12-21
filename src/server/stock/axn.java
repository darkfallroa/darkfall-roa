// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;
import javax.swing.JList;

class axn
implements ActionListener {
    final /* synthetic */ JList bon;
    final /* synthetic */ JDialog boj;
    final /* synthetic */ iav bok;

    axn(iav iav2, JList jList, JDialog jDialog) {
        this.bok = iav2;
        this.bon = jList;
        this.boj = jDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        iav.a(this.bok, (String)this.bon.getSelectedValue());
        this.boj.dispose();
    }
}

