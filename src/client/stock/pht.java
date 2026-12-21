// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

class pht
implements ActionListener {
    final /* synthetic */ phh caer;

    pht(phh phh2) {
        this.caer = phh2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.caer.adk(JOptionPane.showInputDialog(this.caer.cade, (Object)"SFFile Name"), "SFLootInventory");
    }
}

