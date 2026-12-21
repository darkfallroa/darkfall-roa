// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

class paq
implements ActionListener {
    final /* synthetic */ JTextField bzht;
    final /* synthetic */ JTextField bzhu;
    final /* synthetic */ JTextField bzhv;
    final /* synthetic */ JDialog bzhw;
    final /* synthetic */ pap bzhx;

    paq(pap pap2, JTextField jTextField, JTextField jTextField2, JTextField jTextField3, JDialog jDialog) {
        this.bzhx = pap2;
        this.bzht = jTextField;
        this.bzhu = jTextField2;
        this.bzhv = jTextField3;
        this.bzhw = jDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        Double d = Double.valueOf(this.bzht.getText());
        Double d2 = Double.valueOf(this.bzhu.getText());
        if (this.bzhv.getText().length() == 0) {
            JOptionPane.showMessageDialog(this.bzhx.bzhs.bwdk, "invalid field name specified");
            return;
        }
        this.bzhx.bzhs.bzfw.add(new pbk(this.bzhx.bzhs, this.bzhv.getText(), d, d2));
        this.bzhw.dispose();
        this.bzhx.bzhr.updateUI();
        this.bzhx.bzhs.tvt();
    }
}

