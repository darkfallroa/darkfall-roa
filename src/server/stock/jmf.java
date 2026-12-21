// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JOptionPane;
import javax.swing.JTree;
import javax.swing.tree.TreePath;

class jmf
extends MouseAdapter {
    private final hqk jKA;
    private final JTree tree;
    private int X = 0;
    private int Y = 0;
    final /* synthetic */ hqk jKB;

    jmf(hqk hqk2, JTree jTree, hqk hqk3) {
        this.jKB = hqk2;
        this.jKA = hqk3;
        this.tree = jTree;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 1) {
            cex cex2;
            og og2;
            TreePath treePath = this.tree.getPathForRow(this.tree.getRowForLocation(mouseEvent.getX(), mouseEvent.getY()));
            if (treePath != null && (og2 = (og)treePath.getLastPathComponent()) != null && og2.isLeaf() && (cex2 = (cex)og2.lj()) != null) {
                hqk.a(this.jKA).k(cex2.getName());
                hqk.b(this.jKA).k(cex2.getTypeName());
                hqk.c(this.jKA).k(Boolean.toString(cex2.acY()));
            }
        } else if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 2) {
            cex cex3;
            og og3;
            TreePath treePath = this.tree.getPathForRow(this.tree.getRowForLocation(mouseEvent.getX(), mouseEvent.getY()));
            if (treePath != null && (og3 = (og)treePath.getLastPathComponent()) != null && (cex3 = (cex)og3.lj()) != null && og3.isLeaf()) {
                if (cex3.acY()) {
                    String string = og3.toString() + ".xml";
                    jtz jtz2 = new jtz(hip.igT + "xml-files/server/resource/" + string);
                    if (!jtz2.exists()) {
                        hqk.a(this.jKB, cex3);
                    }
                    hqk.a(this.jKB, jtz2);
                } else {
                    String string = hip.igT + "xml-files/server/resource/" + cex3.getName() + ".xml";
                    jtz jtz3 = new jtz(string.toLowerCase());
                    if (jtz3.exists()) {
                        int n2 = JOptionPane.showConfirmDialog(this.jKA, "Resource SFFile [] exists, but HasResourceFile is false in ResourceTree. Set it to true?");
                        if (n2 == 0) {
                            hqk.a(this.jKB, cex3.getType());
                            cex3.eq(true);
                            this.tree.revalidate();
                        }
                        return;
                    }
                    int n3 = JOptionPane.showConfirmDialog(this.jKA, "Resource has no ResourceFile. Create one?");
                    if (n3 == 0) {
                        hqk.a(this.jKB, cex3);
                        hqk.a(this.jKB, cex3.getType());
                        n3 = JOptionPane.showConfirmDialog(this.jKA, "Trigger Exporting of ResourceTree to server location?");
                        if (n3 == 0) {
                            hqk.bue();
                        }
                        cex3.eq(true);
                        this.tree.revalidate();
                    }
                }
            }
        } else if (mouseEvent.getModifiers() == 4 && mouseEvent.getClickCount() == 1) {
            hqk.d(this.jKB).show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
            this.X = mouseEvent.getX();
            this.Y = mouseEvent.getY();
        }
    }

    static /* synthetic */ int a(jmf jmf2) {
        return jmf2.X;
    }

    static /* synthetic */ int b(jmf jmf2) {
        return jmf2.Y;
    }
}

