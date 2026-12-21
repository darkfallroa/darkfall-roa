// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.tree.DefaultMutableTreeNode;

class edk
extends MouseAdapter {
    final /* synthetic */ ahg ffL;

    edk(ahg ahg2) {
        this.ffL = ahg2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        if (mouseEvent.getModifiers() == 4 && ahg.a(this.ffL) == null) {
            ahg.b(this.ffL).show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
            Component component = (Component)mouseEvent.getSource();
            if (component == ahg.c(this.ffL)) {
                ahg.a(this.ffL, ahg.c(this.ffL).getPathForLocation(mouseEvent.getX(), mouseEvent.getY()));
                if (ahg.d(this.ffL) != null) {
                    DefaultMutableTreeNode defaultMutableTreeNode = (DefaultMutableTreeNode)ahg.d(this.ffL).getLastPathComponent();
                    ahg.a(this.ffL, defaultMutableTreeNode);
                }
            } else {
                dkh.print("SFObjectList: Selected popup area is not over a JTree. Comp is: " + mouseEvent.getSource());
            }
        }
    }
}

