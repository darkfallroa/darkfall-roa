// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JPanel;
import javax.swing.JTextField;

class phq
implements ActionListener {
    final /* synthetic */ String caek;
    final /* synthetic */ JPanel cael;
    final /* synthetic */ phh caem;

    phq(phh phh2, String string, JPanel jPanel) {
        this.caem = phh2;
        this.caek = string;
        this.cael = jPanel;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.caem.cadm.remove(this.caek);
        this.caem.cadl.remove((Component)this.cael);
        this.caem.cadl.revalidate();
        for (int i = 0; i < this.caem.cadc.size(); ++i) {
            nlc nlc2 = (nlc)this.caem.cadc.get(i);
            JTextField jTextField = (JTextField)nlc2.getFirst();
            String string = jTextField.getText();
            if (!string.toLowerCase().equals(this.caek.toLowerCase())) continue;
            this.caem.cadc.remove(i);
            break;
        }
    }
}

