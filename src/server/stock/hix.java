// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.tree.DefaultMutableTreeNode;

class hix
extends MouseAdapter {
    final /* synthetic */ boe ilG;

    hix(boe boe2) {
        this.ilG = boe2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getModifiers() != 16 || mouseEvent.getClickCount() != 1) {
            DefaultMutableTreeNode defaultMutableTreeNode;
            if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 2 && ((defaultMutableTreeNode = (DefaultMutableTreeNode)boe.a(this.ilG).getLastSelectedPathComponent()).isLeaf() || boe.b(this.ilG))) {
                String string = defaultMutableTreeNode.toString();
                dkh.c(0, this.getClass().getSimpleName(), "mouseClicked() : Setting node = " + string);
                boe.c(this.ilG).aU(string);
                this.ilG.dispose();
            }
        }
    }
}

