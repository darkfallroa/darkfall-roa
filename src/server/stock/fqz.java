// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.tree.DefaultMutableTreeNode;

class fqz
implements ActionListener {
    final /* synthetic */ kzz eoQ;

    fqz(kzz kzz2) {
        this.eoQ = kzz2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        DefaultMutableTreeNode defaultMutableTreeNode;
        int[] nArray = kzz.n(this.eoQ).getSelectionRows();
        if (nArray != null && (defaultMutableTreeNode = (DefaultMutableTreeNode)kzz.n(this.eoQ).getLastSelectedPathComponent()).isLeaf()) {
            String string = defaultMutableTreeNode.toString();
            if (kzz.i(this.eoQ).isVisible()) {
                if (!kzz.o(this.eoQ).contains(string)) {
                    kzz.a(this.eoQ, string);
                }
            } else {
                kzz.b(this.eoQ, string);
            }
        }
    }
}

