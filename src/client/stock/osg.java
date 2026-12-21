// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JOptionPane;
import javax.swing.JTree;
import javax.swing.tree.TreePath;

class osg
extends MouseAdapter {
    private osf bypa;
    private JTree bxtp;
    private int X = 0;
    private int Y = 0;
    final /* synthetic */ osf bypb;

    osg(osf osf2, JTree jTree, osf osf3) {
        this.bypb = osf2;
        this.bypa = osf3;
        this.bxtp = jTree;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        njb njb2;
        mys mys2;
        TreePath treePath;
        if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 1) {
            njb njb3;
            mys mys3;
            TreePath treePath2 = this.bxtp.getPathForRow(this.bxtp.getRowForLocation(mouseEvent.getX(), mouseEvent.getY()));
            if (treePath2 != null && (mys3 = (mys)treePath2.getLastPathComponent()) != null && mys3.isLeaf() && (njb3 = (njb)mys3.rwi()) != null) {
                this.bypa.bxti.bvb(njb3.getName());
                this.bypa.bxtj.bvb(njb3.getTypeName());
                this.bypa.bxtk.bvb(Boolean.toString(njb3.sjf()));
            }
        } else if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 2 && (treePath = this.bxtp.getPathForRow(this.bxtp.getRowForLocation(mouseEvent.getX(), mouseEvent.getY()))) != null && (mys2 = (mys)treePath.getLastPathComponent()) != null && (njb2 = (njb)mys2.rwi()) != null && mys2.isLeaf()) {
            nhv.aav(0, this.getClass().getSimpleName(), "mouseClicked() : Adding ResourceType = " + njb2.getType());
            String string = njb2.getName();
            this.bypb.byop.bst(string);
            JOptionPane.showMessageDialog(this.bypb, "ResourceType changed to: " + string);
            this.bypb.dispose();
            nhv.aav(0, this.getClass().getName(), "mouseClicked() : Value is: " + njb2.getDescription());
        }
    }
}

