// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.tree.DefaultMutableTreeNode;

class pvr
extends MouseAdapter {
    final /* synthetic */ pvq cbqr;

    pvr(pvq pvq2) {
        this.cbqr = pvq2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        if (mouseEvent.getModifiers() == 4 && this.cbqr.cbql == null) {
            this.cbqr.cbqk.show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
            Component component = (Component)mouseEvent.getSource();
            if (component == this.cbqr.cbqm) {
                this.cbqr.cbqo = this.cbqr.cbqm.getPathForLocation(mouseEvent.getX(), mouseEvent.getY());
                if (this.cbqr.cbqo != null) {
                    DefaultMutableTreeNode defaultMutableTreeNode;
                    this.cbqr.cbqn = defaultMutableTreeNode = (DefaultMutableTreeNode)this.cbqr.cbqo.getLastPathComponent();
                }
            } else {
                nhv.brk("SFObjectList: Selected popup area is not over a JTree. Comp is: " + String.valueOf(mouseEvent.getSource()));
            }
        }
    }
}

