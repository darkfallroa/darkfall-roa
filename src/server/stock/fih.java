// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JOptionPane;
import javax.swing.JTree;
import javax.swing.tree.TreePath;

class fih
extends MouseAdapter {
    private hok gdq;
    private JTree tree;
    private int X = 0;
    private int Y = 0;
    final /* synthetic */ hok feG;

    fih(hok hok2, JTree jTree, hok hok3) {
        this.feG = hok2;
        this.gdq = hok3;
        this.tree = jTree;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        og og2;
        TreePath treePath;
        if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 1) {
            TreePath treePath2 = this.tree.getPathForRow(this.tree.getRowForLocation(mouseEvent.getX(), mouseEvent.getY()));
            if (treePath2 == null) {
                return;
            }
            og og3 = (og)treePath2.getLastPathComponent();
            if (og3 == null || !og3.isLeaf()) {
                return;
            }
            cex cex2 = (cex)og3.lj();
            if (cex2 == null) {
                return;
            }
            hok.e(this.gdq).setText(cex2.getName());
            hok.f(this.gdq).setText(Boolean.toString(cex2.acY()));
            hok.g(this.gdq).setText(cex2.bv());
        } else if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 2 && (treePath = this.tree.getPathForRow(this.tree.getRowForLocation(mouseEvent.getX(), mouseEvent.getY()))) != null && (og2 = (og)treePath.getLastPathComponent()) != null) {
            cex cex3 = (cex)og2.lj();
            if (cex3 == null) {
                return;
            }
            if (hok.b(this.feG) || og2.isLeaf()) {
                dkh.c(0, this.getClass().getSimpleName(), "mouseClicked() : Adding ResourceType = " + cex3.getType());
                String string = cex3.getName();
                this.feG.itl.aT(string);
                if (hok.c(this.feG)) {
                    if (hok.d(this.feG)) {
                        JOptionPane.showMessageDialog(this.feG, "ResourceType Selected: " + string);
                    }
                    this.feG.dispose();
                }
                dkh.c(0, this.getClass().getName(), "mouseClicked() : Value is: " + cex3.getDescription());
            }
        }
    }
}

