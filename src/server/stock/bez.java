// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JOptionPane;
import javax.swing.JTree;
import javax.swing.tree.TreePath;

class bez
extends MouseAdapter {
    private lrz coj;
    private JTree tree;
    private int X = 0;
    private int Y = 0;
    final /* synthetic */ lrz cok;

    bez(lrz lrz2, JTree jTree, lrz lrz3) {
        this.cok = lrz2;
        this.coj = lrz3;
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
                this.coj.ftP.k(cex3.getName());
                this.coj.ftQ.k(cex3.getTypeName());
                this.coj.ftR.k(Boolean.toString(cex3.acY()));
            }
        } else if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 2 && (treePath = this.tree.getPathForRow(this.tree.getRowForLocation(mouseEvent.getX(), mouseEvent.getY()))) != null && (og2 = (og)treePath.getLastPathComponent()) != null && (cex2 = (cex)og2.lj()) != null && og2.isLeaf()) {
            int n2 = cex2.getType();
            JOptionPane.showMessageDialog(this.cok, "ResourceType changed to: " + hsj.bvJ().getName(n2));
            this.cok.lsV.sI(n2);
        }
    }
}

