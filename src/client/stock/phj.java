// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

class phj
implements ActionListener {
    final /* synthetic */ phh caed;

    phj(phh phh2) {
        this.caed = phh2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int n;
        String string = this.caed.cade.tfa().getName();
        if (this.caed.cade.tfa().exists() && (n = JOptionPane.showConfirmDialog(this.caed.cade, "Overriding SFFile ? " + string)) == 0 && this.caed.cade.tfa() != null) {
            this.caed.adk(string, "SFLootInventory");
        }
    }
}

