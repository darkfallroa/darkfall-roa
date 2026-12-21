// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.tree.MutableTreeNode;
import javax.swing.tree.TreePath;

class fgt
extends MouseAdapter {
    final /* synthetic */ kom gbY;

    fgt(kom kom2) {
        this.gbY = kom2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        MutableTreeNode mutableTreeNode;
        TreePath treePath;
        if (mouseEvent.getButton() == 1 && mouseEvent.getClickCount() == 2 && (treePath = this.gbY.alN.getSelectionPath()) != null && (mutableTreeNode = (MutableTreeNode)treePath.getLastPathComponent()) != null) {
            kom.a(this.gbY, mutableTreeNode.toString());
        }
    }
}

