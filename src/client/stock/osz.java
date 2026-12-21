// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JTextField;

class osz
implements ActionListener {
    final /* synthetic */ osn byqk;

    osz(osn osn2) {
        this.byqk = osn2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        JTextField jTextField = (JTextField)actionEvent.getSource();
        this.byqk.bypq.aso(jTextField.getText());
    }
}

