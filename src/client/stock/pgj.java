// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.tree.DefaultMutableTreeNode;

class pgj
implements ActionListener {
    final /* synthetic */ pfv caal;

    pgj(pfv pfv2) {
        this.caal = pfv2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        DefaultMutableTreeNode defaultMutableTreeNode;
        int[] nArray = this.caal.bysa.getSelectionRows();
        if (nArray != null && (defaultMutableTreeNode = (DefaultMutableTreeNode)this.caal.bysa.getLastSelectedPathComponent()).isLeaf()) {
            String string = defaultMutableTreeNode.toString();
            if (this.caal.bzyu.isVisible()) {
                if (!this.caal.bzyx.contains(string)) {
                    this.caal.bwz(string);
                }
            } else {
                this.caal.bxa(string);
            }
        }
    }
}

