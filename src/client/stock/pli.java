// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.tree.DefaultMutableTreeNode;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorTrainerDialog;

public class pli
implements ActionListener {
    final /* synthetic */ SFVendorTrainerDialog canz;

    public pli(SFVendorTrainerDialog sFVendorTrainerDialog) {
        this.canz = sFVendorTrainerDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        DefaultMutableTreeNode defaultMutableTreeNode;
        int[] nArray = this.canz.bysa.getSelectionRows();
        if (nArray != null && (defaultMutableTreeNode = (DefaultMutableTreeNode)this.canz.bysa.getLastSelectedPathComponent()).isLeaf()) {
            String string = defaultMutableTreeNode.toString();
            this.canz.boig.setText(string);
            this.canz.bxh(string);
        }
    }
}

