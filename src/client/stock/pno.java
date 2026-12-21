// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JOptionPane;
import javax.swing.JTree;
import javax.swing.tree.TreePath;
import spenefett.util.SFGamelogicInfo;

class pno
extends MouseAdapter {
    private pnn cats;
    private JTree bxtp;
    private int X = 0;
    private int Y = 0;
    final /* synthetic */ pnn catt;

    pno(pnn pnn2, JTree jTree, pnn pnn3) {
        this.catt = pnn2;
        this.cats = pnn3;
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
                this.cats.bxti.bvb(njb3.getName());
                this.cats.bxtj.bvb(njb3.getTypeName());
                this.cats.bxtk.bvb(Boolean.toString(njb3.sjf()));
            }
        } else if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 2 && (treePath = this.bxtp.getPathForRow(this.bxtp.getRowForLocation(mouseEvent.getX(), mouseEvent.getY()))) != null && (mys2 = (mys)treePath.getLastPathComponent()) != null && (njb2 = (njb)mys2.rwi()) != null && mys2.isLeaf()) {
            int n = njb2.getType();
            JOptionPane.showMessageDialog(this.catt, "ResourceType changed to: " + SFGamelogicInfo.sby().dww(n));
            this.catt.catr.eds(n);
        }
    }
}

