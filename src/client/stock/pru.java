// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import javax.swing.JOptionPane;

class pru
implements ActionListener {
    final /* synthetic */ prr cbfe;

    pru(prr prr2) {
        this.cbfe = prr2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = ".\\Program Files\\TextPad 4\\TextPad.exe ";
        String string2 = this.cbfe.cbfa.uci();
        try {
            Runtime.getRuntime().exec(string + string2);
        }
        catch (IOException iOException) {
            JOptionPane.showMessageDialog(this.cbfe.bwdk, "The document doesn't exist!", "Document not found!", 0);
            iOException.printStackTrace();
        }
    }
}

