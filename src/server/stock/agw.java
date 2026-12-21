// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.SwingUtilities;
import javax.swing.tree.TreePath;

class agw
extends MouseAdapter {
    final /* synthetic */ cpx avn;

    agw(cpx cpx2) {
        this.avn = cpx2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        TreePath treePath = cpx.a(this.avn).getPathForLocation(mouseEvent.getX(), mouseEvent.getY());
        if (treePath != null) {
            cpx.a(this.avn).setSelectionPath(treePath);
            if (SwingUtilities.isRightMouseButton(mouseEvent)) {
                cpx.a(this.avn, mouseEvent);
            }
        }
    }
}

