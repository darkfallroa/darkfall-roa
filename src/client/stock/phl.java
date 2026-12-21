// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

class phl
implements ActionListener {
    final /* synthetic */ phh caef;

    phl(phh phh2) {
        this.caef = phh2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int n;
        String string = this.caef.cadp.tfa().getName();
        if (this.caef.cadp.tfa().exists() && (n = JOptionPane.showConfirmDialog(this.caef.cadp, "Overriding SFFile ? " + this.caef.cadp.tfa().getName())) == 0 && this.caef.cadp.tfa() != null) {
            this.caef.adk(string, "SFSkinningInventory");
        }
    }
}

