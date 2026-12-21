// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JOptionPane;
import javax.swing.JTree;
import javax.swing.tree.TreePath;
import spenefett.util.SFDarkfallConfig;

class ont
extends MouseAdapter {
    private final ons bxto;
    private final JTree bxtp;
    int X = 0;
    int Y = 0;
    final /* synthetic */ ons bxtq;

    ont(ons ons2, JTree jTree, ons ons3) {
        this.bxtq = ons2;
        this.bxto = ons3;
        this.bxtp = jTree;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 1) {
            njb njb2;
            mys mys2;
            TreePath treePath = this.bxtp.getPathForRow(this.bxtp.getRowForLocation(mouseEvent.getX(), mouseEvent.getY()));
            if (treePath != null && (mys2 = (mys)treePath.getLastPathComponent()) != null && mys2.isLeaf() && (njb2 = (njb)mys2.rwi()) != null) {
                this.bxto.bxti.bvb(njb2.getName());
                this.bxto.bxtj.bvb(njb2.getTypeName());
                this.bxto.bxtk.bvb(Boolean.toString(njb2.sjf()));
            }
        } else if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 2) {
            njb njb3;
            mys mys3;
            TreePath treePath = this.bxtp.getPathForRow(this.bxtp.getRowForLocation(mouseEvent.getX(), mouseEvent.getY()));
            if (treePath != null && (mys3 = (mys)treePath.getLastPathComponent()) != null && (njb3 = (njb)mys3.rwi()) != null && mys3.isLeaf()) {
                if (njb3.sjf()) {
                    String string = mys3.toString() + ".xml";
                    lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/server/resource/" + string);
                    if (!lqo2.exists()) {
                        this.bxtq.aag(njb3);
                    }
                    this.bxtq.abr(lqo2);
                } else {
                    String string = SFDarkfallConfig.bprh + "xml-files/server/resource/" + njb3.getName() + ".xml";
                    lqo lqo3 = new lqo(string.toLowerCase());
                    if (lqo3.exists()) {
                        int n = JOptionPane.showConfirmDialog(this.bxto, "Resource SFFile [] exists, but HasResourceFile is false in ResourceTree. Set it to true?");
                        if (n == 0) {
                            this.bxtq.ecw(njb3.getType());
                            njb3.bph(true);
                            this.bxtp.revalidate();
                        }
                        return;
                    }
                    int n = JOptionPane.showConfirmDialog(this.bxto, "Resource has no ResourceFile. Create one?");
                    if (n == 0) {
                        this.bxtq.aag(njb3);
                        this.bxtq.ecw(njb3.getType());
                        n = JOptionPane.showConfirmDialog(this.bxto, "Trigger Exporting of ResourceTree to server location?");
                        if (n == 0) {
                            ons.toc();
                        }
                        njb3.bph(true);
                        this.bxtp.revalidate();
                    }
                }
            }
        } else if (mouseEvent.getModifiers() == 4 && mouseEvent.getClickCount() == 1) {
            this.bxtq.bxtg.show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
            this.X = mouseEvent.getX();
            this.Y = mouseEvent.getY();
        }
    }
}

