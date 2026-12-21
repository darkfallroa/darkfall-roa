// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

class ctz
implements ActionListener {
    final /* synthetic */ JTextField dZT;
    final /* synthetic */ JTextField dZU;
    final /* synthetic */ JTextField dZV;
    final /* synthetic */ JDialog boj;
    final /* synthetic */ fva dZW;

    ctz(fva fva2, JTextField jTextField, JTextField jTextField2, JTextField jTextField3, JDialog jDialog) {
        this.dZW = fva2;
        this.dZT = jTextField;
        this.dZU = jTextField2;
        this.dZV = jTextField3;
        this.boj = jDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        Double d2 = Double.valueOf(this.dZT.getText());
        Double d3 = Double.valueOf(this.dZU.getText());
        if (this.dZV.getText().length() == 0) {
            JOptionPane.showMessageDialog(jah.w(this.dZW.dB), "invalid field name specified");
            return;
        }
        jah.v(this.dZW.dB).add(new bnc(this.dZW.dB, this.dZV.getText(), d2, d3));
        this.boj.dispose();
        this.dZW.gUS.updateUI();
        jah.x(this.dZW.dB);
    }
}

