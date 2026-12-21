// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.tree.DefaultMutableTreeNode;

class anf
implements ActionListener {
    final /* synthetic */ JButton aJy;
    final /* synthetic */ JDialog YA;
    final /* synthetic */ adr aJb;

    anf(adr adr2, JButton jButton, JDialog jDialog) {
        this.aJb = adr2;
        this.aJy = jButton;
        this.YA = jDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        DefaultMutableTreeNode defaultMutableTreeNode;
        int[] nArray = adr.x(this.aJb).getSelectionRows();
        if (nArray != null && (defaultMutableTreeNode = (DefaultMutableTreeNode)adr.x(this.aJb).getLastSelectedPathComponent()).isLeaf()) {
            String string = defaultMutableTreeNode.toString();
            if (this.aJy == adr.f(this.aJb)) {
                adr.y(this.aJb).setText(string);
            } else {
                adr.z(this.aJb).setText(string);
            }
            if (adr.A(this.aJb) != null) {
                adr.A(this.aJb).mz(hsj.bvG().getType(string));
            }
            this.YA.dispose();
        }
    }
}

