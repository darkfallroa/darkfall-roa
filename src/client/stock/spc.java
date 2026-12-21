// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;
import javax.swing.JList;

class spc
implements ActionListener {
    final /* synthetic */ JList cyst;
    final /* synthetic */ JDialog cysu;
    final /* synthetic */ ovg cysv;

    spc(ovg ovg2, JList jList, JDialog jDialog) {
        this.cysv = ovg2;
        this.cyst = jList;
        this.cysu = jDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cysv.bytk = this.cyst.getSelectedIndex();
        this.cysu.dispose();
    }
}

