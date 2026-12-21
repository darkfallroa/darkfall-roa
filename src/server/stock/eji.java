// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JTree;
import javax.swing.tree.TreePath;

class eji
extends MouseAdapter {
    private hch foC;
    private JTree tree;
    private int X = 0;
    private int Y = 0;
    final /* synthetic */ hch foD;

    eji(hch hch2, JTree jTree, hch hch3) {
        this.foD = hch2;
        this.foC = hch3;
        this.tree = jTree;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 1) {
            cex cex2;
            og og2;
            TreePath treePath = this.tree.getPathForRow(this.tree.getRowForLocation(mouseEvent.getX(), mouseEvent.getY()));
            if (treePath != null && (og2 = (og)treePath.getLastPathComponent()) != null && og2.isLeaf() && (cex2 = (cex)og2.lj()) != null) {
                this.foC.ftP.k(cex2.getName());
                this.foC.ftQ.k(cex2.getTypeName());
                this.foC.ftR.k(Boolean.toString(cex2.acY()));
            }
        } else if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 2) {
            cex cex3;
            og og3;
            TreePath treePath = this.tree.getPathForRow(this.tree.getRowForLocation(mouseEvent.getX(), mouseEvent.getY()));
            if (treePath != null && (og3 = (og)treePath.getLastPathComponent()) != null && (cex3 = (cex)og3.lj()) != null && og3.isLeaf() && cex3.acY()) {
                hch.a(this.foD, cex3.getName());
                this.foD.dispose();
            }
        } else if (mouseEvent.getModifiers() == 4 && mouseEvent.getClickCount() == 1) {
            hch.a(this.foD).show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
            this.X = mouseEvent.getX();
            this.Y = mouseEvent.getY();
        }
    }
}

