// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JTree;
import javax.swing.tree.TreePath;

class dgg
extends MouseAdapter {
    private eob eqt;
    private JTree tree;
    private int X = 0;
    private int Y = 0;
    final /* synthetic */ eob equ;

    dgg(eob eob2, JTree jTree, eob eob3) {
        this.equ = eob2;
        this.eqt = eob3;
        this.tree = jTree;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 1) {
            cex cex2;
            og og2;
            TreePath treePath = this.tree.getPathForRow(this.tree.getRowForLocation(mouseEvent.getX(), mouseEvent.getY()));
            if (treePath != null && (og2 = (og)treePath.getLastPathComponent()) != null && og2.isLeaf() && (cex2 = (cex)og2.lj()) != null) {
                this.eqt.ftP.k(cex2.getName());
                this.eqt.ftQ.k(cex2.getTypeName());
                this.eqt.ftR.k(Boolean.toString(cex2.acY()));
            }
        } else if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 2) {
            cex cex3;
            og og3;
            TreePath treePath = this.tree.getPathForRow(this.tree.getRowForLocation(mouseEvent.getX(), mouseEvent.getY()));
            if (treePath != null && (og3 = (og)treePath.getLastPathComponent()) != null && (cex3 = (cex)og3.lj()) != null && og3.isLeaf() && cex3.acY()) {
                eob.a(this.equ).Gg(cex3.getType());
            }
        } else if (mouseEvent.getModifiers() == 4 && mouseEvent.getClickCount() == 1) {
            eob.b(this.equ).show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
            this.X = mouseEvent.getX();
            this.Y = mouseEvent.getY();
        }
    }
}

