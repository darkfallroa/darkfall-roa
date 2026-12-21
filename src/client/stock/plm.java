// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JTextField;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorTrainerDialog;

public class plm
extends KeyAdapter {
    JTextField caoe;

    public plm(SFVendorTrainerDialog sFVendorTrainerDialog, JTextField jTextField) {
        this.caoe = jTextField;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        String string = this.caoe.getText();
        this.aab(string, this.caoe);
    }

    public void aab(String string, JTextField jTextField) {
        block2: {
            try {
                Float.parseFloat(string);
            }
            catch (NumberFormatException numberFormatException) {
                if (string.length() <= 0) break block2;
                string = string.substring(0, string.length() - 1);
                jTextField.setText(string);
                this.aab(string, jTextField);
            }
        }
    }
}

