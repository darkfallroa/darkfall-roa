// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.SwingUtilities;
import javax.swing.tree.TreePath;

class plw
extends MouseAdapter {
    final /* synthetic */ plv caph;

    plw(plv plv2) {
        this.caph = plv2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        TreePath treePath = this.caph.bolh.getPathForLocation(mouseEvent.getX(), mouseEvent.getY());
        if (treePath != null) {
            this.caph.bolh.setSelectionPath(treePath);
            if (SwingUtilities.isRightMouseButton(mouseEvent)) {
                this.caph.aam(mouseEvent);
            }
        }
    }
}

