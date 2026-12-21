// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JOptionPane;
import javax.swing.JTree;
import javax.swing.tree.TreePath;

class osd
extends MouseAdapter {
    private osa byov;
    private JTree bxtp;
    private int X = 0;
    private int Y = 0;
    final /* synthetic */ osa byow;

    osd(osa osa2, JTree jTree, osa osa3) {
        this.byow = osa2;
        this.byov = osa3;
        this.bxtp = jTree;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        mys mys2;
        TreePath treePath;
        if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 1) {
            TreePath treePath2 = this.bxtp.getPathForRow(this.bxtp.getRowForLocation(mouseEvent.getX(), mouseEvent.getY()));
            if (treePath2 == null) {
                return;
            }
            mys mys3 = (mys)treePath2.getLastPathComponent();
            if (mys3 == null || !mys3.isLeaf()) {
                return;
            }
            njb njb2 = (njb)mys3.rwi();
            if (njb2 == null) {
                return;
            }
            this.byov.bwre.setText(njb2.getName());
            this.byov.byol.setText(Boolean.toString(njb2.sjf()));
            this.byov.byom.setText(njb2.kfe());
        } else if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 2 && (treePath = this.bxtp.getPathForRow(this.bxtp.getRowForLocation(mouseEvent.getX(), mouseEvent.getY()))) != null && (mys2 = (mys)treePath.getLastPathComponent()) != null) {
            njb njb3 = (njb)mys2.rwi();
            if (njb3 == null) {
                return;
            }
            if (this.byow.byor || mys2.isLeaf()) {
                nhv.aav(0, this.getClass().getSimpleName(), "mouseClicked() : Adding ResourceType = " + njb3.getType());
                String string = njb3.getName();
                this.byow.byop.bst(string);
                if (this.byow.byoq) {
                    if (this.byow.byot) {
                        JOptionPane.showMessageDialog(this.byow, "ResourceType Selected: " + string);
                    }
                    this.byow.dispose();
                }
                nhv.aav(0, this.getClass().getName(), "mouseClicked() : Value is: " + njb3.getDescription());
            }
        }
    }
}

