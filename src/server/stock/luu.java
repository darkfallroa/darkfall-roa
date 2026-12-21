// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.tree.DefaultMutableTreeNode;

class luu
implements ActionListener {
    final /* synthetic */ hbz dSn;

    luu(hbz hbz2) {
        this.dSn = hbz2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        DefaultMutableTreeNode defaultMutableTreeNode;
        int[] nArray = hbz.C(this.dSn).getSelectionRows();
        if (nArray != null && (defaultMutableTreeNode = (DefaultMutableTreeNode)hbz.C(this.dSn).getLastSelectedPathComponent()).isLeaf()) {
            if (hbz.c(this.dSn) != null) {
                String string = defaultMutableTreeNode.toString();
                hbz.D(this.dSn).setText(string);
            } else {
                JOptionPane.showInternalMessageDialog(hbz.d(this.dSn), "Select A Missile Info Item First");
            }
        }
    }
}

