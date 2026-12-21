// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.tree.DefaultMutableTreeNode;

class pvb
extends MouseAdapter {
    final /* synthetic */ puw cbpm;

    pvb(puw puw2) {
        this.cbpm = puw2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        DefaultMutableTreeNode defaultMutableTreeNode;
        int[] nArray;
        if (mouseEvent.getButton() == 1 && mouseEvent.getClickCount() == 2 && (nArray = this.cbpm.bzqv.getSelectionRows()) != null && (defaultMutableTreeNode = (DefaultMutableTreeNode)this.cbpm.bzqv.getLastSelectedPathComponent()).isLeaf()) {
            String string = defaultMutableTreeNode.toString();
            this.cbpm.byh(string);
        }
    }
}

