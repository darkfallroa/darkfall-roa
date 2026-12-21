// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.tree.DefaultMutableTreeNode;

class php
extends MouseAdapter {
    final /* synthetic */ phh caej;

    php(phh phh2) {
        this.caej = phh2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        DefaultMutableTreeNode defaultMutableTreeNode;
        int[] nArray;
        if (mouseEvent.getButton() == 1 && mouseEvent.getClickCount() == 2 && (nArray = this.caej.cadh.getSelectionRows()) != null && (defaultMutableTreeNode = (DefaultMutableTreeNode)this.caej.cadh.getLastSelectedPathComponent()).isLeaf()) {
            String string = defaultMutableTreeNode.toString();
            this.caej.aaq(string, 1, 100);
        }
    }
}

