// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.tree.DefaultMutableTreeNode;

class pfm
implements ActionListener {
    final /* synthetic */ pev bzxo;

    pfm(pev pev2) {
        this.bzxo = pev2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        DefaultMutableTreeNode defaultMutableTreeNode;
        int[] nArray = this.bzxo.bzwq.getSelectionRows();
        if (nArray != null && (defaultMutableTreeNode = (DefaultMutableTreeNode)this.bzxo.bzwq.getLastSelectedPathComponent()).isLeaf()) {
            if (this.bzxo.bzwt != null) {
                String string = defaultMutableTreeNode.toString();
                this.bzxo.bzvf.setText(string);
            } else {
                JOptionPane.showInternalMessageDialog(this.bzxo.bzma, "Select A Missile Info Item First");
            }
        }
    }
}

