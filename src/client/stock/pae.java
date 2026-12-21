// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;
import javax.swing.JList;

class pae
implements ActionListener {
    final /* synthetic */ JList bzhe;
    final /* synthetic */ JDialog bzhf;
    final /* synthetic */ ozk bzhg;

    pae(ozk ozk2, JList jList, JDialog jDialog) {
        this.bzhg = ozk2;
        this.bzhe = jList;
        this.bzhf = jDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzhg.bzgg = (String)this.bzhe.getSelectedValue();
        this.bzhf.dispose();
    }
}

