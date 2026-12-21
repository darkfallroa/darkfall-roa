// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.tree.DefaultMutableTreeNode;

class lsc
implements ActionListener {
    final /* synthetic */ gdq fWn;

    lsc(gdq gdq2) {
        this.fWn = gdq2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int[] nArray;
        if (!gdq.g(this.fWn).isSelectionEmpty() && (nArray = gdq.g(this.fWn).getSelectionRows()) != null) {
            DefaultMutableTreeNode defaultMutableTreeNode = (DefaultMutableTreeNode)gdq.g(this.fWn).getLastSelectedPathComponent();
            System.out.println("Selected Node :" + defaultMutableTreeNode.getUserObject());
            gdq.b(this.fWn, defaultMutableTreeNode.getUserObject().toString());
        }
    }
}

