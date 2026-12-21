// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JPanel;
import javax.swing.JTextField;

class phs
implements ActionListener {
    final /* synthetic */ String caeo;
    final /* synthetic */ JPanel caep;
    final /* synthetic */ phh caeq;

    phs(phh phh2, String string, JPanel jPanel) {
        this.caeq = phh2;
        this.caeo = string;
        this.caep = jPanel;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.caeq.cadx.remove(this.caeo);
        this.caeq.cadw.remove((Component)this.caep);
        this.caeq.cadw.revalidate();
        for (int i = 0; i < this.caeq.cadn.size(); ++i) {
            nlc nlc2 = (nlc)this.caeq.cadn.get(i);
            JTextField jTextField = (JTextField)nlc2.getFirst();
            String string = jTextField.getText();
            if (!string.toLowerCase().equals(this.caeo.toLowerCase())) continue;
            this.caeq.cadn.remove(i);
            break;
        }
    }
}

