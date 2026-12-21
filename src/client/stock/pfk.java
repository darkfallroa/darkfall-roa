// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.tree.DefaultMutableTreeNode;

class pfk
implements ActionListener {
    final /* synthetic */ pev bzxm;

    pfk(pev pev2) {
        this.bzxm = pev2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int[] nArray = this.bzxm.bysa.getSelectionRows();
        if (nArray != null) {
            DefaultMutableTreeNode defaultMutableTreeNode = (DefaultMutableTreeNode)this.bzxm.bysa.getLastSelectedPathComponent();
            String string = defaultMutableTreeNode.toString();
            this.bzxm.bzvb.setText(string);
        }
    }
}

