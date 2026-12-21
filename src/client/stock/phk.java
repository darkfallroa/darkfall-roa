// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

class phk
implements ActionListener {
    final /* synthetic */ phh caee;

    phk(phh phh2) {
        this.caee = phh2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.caee.adk(JOptionPane.showInputDialog(this.caee.cadp, (Object)"SFFile Name"), "SFSkinningInventory");
    }
}

