// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.tree.DefaultMutableTreeNode;

class gvc
extends MouseAdapter {
    final /* synthetic */ lif gRy;

    gvc(lif lif2) {
        this.gRy = lif2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        DefaultMutableTreeNode defaultMutableTreeNode;
        int[] nArray;
        if (mouseEvent.getButton() == 1 && mouseEvent.getClickCount() == 2 && (nArray = lif.c(this.gRy).getSelectionRows()) != null && (defaultMutableTreeNode = (DefaultMutableTreeNode)lif.c(this.gRy).getLastSelectedPathComponent()).isLeaf()) {
            String string = defaultMutableTreeNode.toString();
            lif.a(this.gRy, string, 1, 100);
        }
    }
}

