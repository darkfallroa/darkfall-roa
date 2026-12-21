// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.tree.DefaultMutableTreeNode;

class ciq
implements ActionListener {
    final /* synthetic */ bnt aAT;

    ciq(bnt bnt2) {
        this.aAT = bnt2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        DefaultMutableTreeNode defaultMutableTreeNode;
        int[] nArray = bnt.f(this.aAT).getSelectionRows();
        if (nArray != null && (defaultMutableTreeNode = (DefaultMutableTreeNode)bnt.f(this.aAT).getLastSelectedPathComponent()).isLeaf()) {
            String string = defaultMutableTreeNode.toString();
            if (!bnt.d(this.aAT).containsKey(string)) {
                int n2 = hsj.bvJ().getType(string);
                fmy fmy2 = new fmy(n2, 0.0f, 0.0f, 0.0f);
                bnt.d(this.aAT).put(string, fmy2);
                hir hir2 = bnt.a(this.aAT, string, fmy2);
                bnt.g(this.aAT).put(fmy2, hir2);
            }
        }
    }
}

