// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;
import javax.swing.JList;

class ouu
implements ActionListener {
    final /* synthetic */ JList bytx;
    final /* synthetic */ JDialog byty;
    final /* synthetic */ ouh bytz;

    ouu(ouh ouh2, JList jList, JDialog jDialog) {
        this.bytz = ouh2;
        this.bytx = jList;
        this.byty = jDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bytz.bytk = this.bytx.getSelectedIndex();
        this.byty.dispose();
    }
}

