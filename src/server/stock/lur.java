// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.tree.DefaultMutableTreeNode;

class lur
implements ActionListener {
    final /* synthetic */ hbz dSn;

    lur(hbz hbz2) {
        this.dSn = hbz2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int[] nArray = hbz.A(this.dSn).getSelectionRows();
        if (nArray != null) {
            DefaultMutableTreeNode defaultMutableTreeNode = (DefaultMutableTreeNode)hbz.A(this.dSn).getLastSelectedPathComponent();
            String string = defaultMutableTreeNode.toString();
            hbz.B(this.dSn).setText(string);
        }
    }
}

