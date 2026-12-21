// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JOptionPane;
import javax.swing.JTree;
import javax.swing.tree.TreePath;

class jho
extends MouseAdapter {
    private inj jAx;
    private JTree tree;
    private int X = 0;
    private int Y = 0;
    final /* synthetic */ inj aPB;

    jho(inj inj2, JTree jTree, inj inj3) {
        this.aPB = inj2;
        this.jAx = inj3;
        this.tree = jTree;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        cex cex2;
        og og2;
        TreePath treePath;
        if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 1) {
            cex cex3;
            og og3;
            TreePath treePath2 = this.tree.getPathForRow(this.tree.getRowForLocation(mouseEvent.getX(), mouseEvent.getY()));
            if (treePath2 != null && (og3 = (og)treePath2.getLastPathComponent()) != null && og3.isLeaf() && (cex3 = (cex)og3.lj()) != null) {
                this.jAx.ftP.k(cex3.getName());
                this.jAx.ftQ.k(cex3.getTypeName());
                this.jAx.ftR.k(Boolean.toString(cex3.acY()));
            }
        } else if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 2 && (treePath = this.tree.getPathForRow(this.tree.getRowForLocation(mouseEvent.getX(), mouseEvent.getY()))) != null && (og2 = (og)treePath.getLastPathComponent()) != null && (cex2 = (cex)og2.lj()) != null && og2.isLeaf()) {
            dkh.c(0, this.getClass().getSimpleName(), "mouseClicked() : Adding ResourceType = " + cex2.getType());
            String string = cex2.getName();
            this.aPB.itl.aT(string);
            JOptionPane.showMessageDialog(this.aPB, "ResourceType changed to: " + string);
            this.aPB.dispose();
            dkh.c(0, this.getClass().getName(), "mouseClicked() : Value is: " + cex2.getDescription());
        }
    }
}

