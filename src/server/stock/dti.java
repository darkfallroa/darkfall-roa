// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.tree.DefaultMutableTreeNode;

class dti
implements ActionListener {
    final /* synthetic */ egm eoF;

    dti(egm egm2) {
        this.eoF = egm2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        DefaultMutableTreeNode defaultMutableTreeNode;
        int[] nArray = egm.f(this.eoF).getSelectionRows();
        if (nArray != null && (defaultMutableTreeNode = (DefaultMutableTreeNode)egm.f(this.eoF).getLastSelectedPathComponent()).isLeaf()) {
            String string = defaultMutableTreeNode.toString();
            egm.g(this.eoF).setText(string);
            egm.a(this.eoF, string);
        }
    }
}

