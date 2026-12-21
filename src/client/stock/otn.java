// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.tree.DefaultMutableTreeNode;

class otn
extends MouseAdapter {
    final /* synthetic */ otl byqz;

    otn(otl otl2) {
        this.byqz = otl2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getModifiers() != 16 || mouseEvent.getClickCount() != 1) {
            DefaultMutableTreeNode defaultMutableTreeNode;
            if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 2 && ((defaultMutableTreeNode = (DefaultMutableTreeNode)this.byqz.byqw.getLastSelectedPathComponent()).isLeaf() || this.byqz.byor)) {
                String string = defaultMutableTreeNode.toString();
                nhv.aav(0, this.getClass().getSimpleName(), "mouseClicked() : Setting node = " + string);
                this.byqz.byqu.bwp(string);
                this.byqz.dispose();
            }
        }
    }
}

