// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JTextField;

class dda
extends KeyAdapter {
    JTextField eoE;
    final /* synthetic */ egm eoF;

    public dda(egm egm2, JTextField jTextField) {
        this.eoF = egm2;
        this.eoE = jTextField;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        String string = this.eoE.getText();
        this.a(string, this.eoE);
    }

    public void a(String string, JTextField jTextField) {
        block2: {
            try {
                Float.parseFloat(string);
            }
            catch (NumberFormatException numberFormatException) {
                if (string.length() <= 0) break block2;
                string = string.substring(0, string.length() - 1);
                jTextField.setText(string);
                this.a(string, jTextField);
            }
        }
    }
}

