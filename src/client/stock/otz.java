// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.tree.MutableTreeNode;
import javax.swing.tree.TreePath;

class otz
extends MouseAdapter {
    final /* synthetic */ otw bysj;

    otz(otw otw2) {
        this.bysj = otw2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        MutableTreeNode mutableTreeNode;
        TreePath treePath;
        if (mouseEvent.getButton() == 1 && mouseEvent.getClickCount() == 2 && (treePath = this.bysj.bysa.getSelectionPath()) != null && (mutableTreeNode = (MutableTreeNode)treePath.getLastPathComponent()) != null) {
            this.bysj.bwq(mutableTreeNode.toString());
        }
    }
}

