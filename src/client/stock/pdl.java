// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.tree.DefaultMutableTreeNode;

class pdl
implements ActionListener {
    final /* synthetic */ pcr bzpp;

    pdl(pcr pcr2) {
        this.bzpp = pcr2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string;
        DefaultMutableTreeNode defaultMutableTreeNode;
        int[] nArray = this.bzpp.bysa.getSelectionRows();
        if (nArray != null && (defaultMutableTreeNode = (DefaultMutableTreeNode)this.bzpp.bysa.getLastSelectedPathComponent()).isLeaf() && !this.bzpp.bzmd.contains(string = defaultMutableTreeNode.toString())) {
            this.bzpp.bwy(string);
        }
    }
}

