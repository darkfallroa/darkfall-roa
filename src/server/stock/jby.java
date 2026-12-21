// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.tree.DefaultMutableTreeNode;

class jby
extends MouseAdapter {
    final /* synthetic */ dee juA;

    jby(dee dee2) {
        this.juA = dee2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        DefaultMutableTreeNode defaultMutableTreeNode;
        int[] nArray;
        if (mouseEvent.getButton() == 1 && mouseEvent.getClickCount() == 2 && (nArray = dee.c(this.juA).getSelectionRows()) != null && (defaultMutableTreeNode = (DefaultMutableTreeNode)dee.c(this.juA).getLastSelectedPathComponent()).isLeaf()) {
            String string = defaultMutableTreeNode.toString();
            this.juA.addItem(string);
        }
    }
}

