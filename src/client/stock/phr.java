// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.tree.DefaultMutableTreeNode;

class phr
extends MouseAdapter {
    final /* synthetic */ phh caen;

    phr(phh phh2) {
        this.caen = phh2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        DefaultMutableTreeNode defaultMutableTreeNode;
        int[] nArray;
        if (mouseEvent.getButton() == 1 && mouseEvent.getClickCount() == 2 && (nArray = this.caen.cads.getSelectionRows()) != null && (defaultMutableTreeNode = (DefaultMutableTreeNode)this.caen.cads.getLastSelectedPathComponent()).isLeaf()) {
            String string = defaultMutableTreeNode.toString();
            this.caen.aar(string, 1, 100);
        }
    }
}

