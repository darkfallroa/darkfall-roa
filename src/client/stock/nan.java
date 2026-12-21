// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Enumeration;
import javax.swing.Action;
import javax.swing.JOptionPane;
import javax.swing.JPopupMenu;
import javax.swing.JSeparator;
import javax.swing.tree.DefaultTreeModel;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class nan
extends nbu {
    protected Action boiw = null;
    protected SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public nan(mxm mxm2) {
        super(mxm2);
    }

    @Override
    public void ack() {
        super.ack();
        this.bolh.setCellRenderer(new nar(this));
    }

    @Override
    protected DefaultTreeModel rul() {
        ngx ngx2 = this.ResourceTree.sgl();
        if (ngx2 == null) {
            nhv.aav(5, "SFXMLResourceTreeView", "createTreeModel() RootNode is null.");
            return new DefaultTreeModel(new mys(16, 0, "RootNode"));
        }
        this.bolj = new mys(16, 0, ngx2.getName());
        DefaultTreeModel defaultTreeModel = new DefaultTreeModel(this.bolj);
        this.aaa(ngx2, this.bolj);
        this.bolk = new mys(18, 0, "** TRASHCAN NODE **");
        this.bolj.add(this.bolk);
        return defaultTreeModel;
    }

    private void aaa(ngx ngx2, mys mys2) {
        njb njb2 = (njb)this.ResourceTree.aag(ngx2);
        while (njb2 != null) {
            mys mys3 = null;
            mys3 = njb2.sav().endsWith("doom_01.dds") ? new mys(15, njb2.getType(), njb2.getName() + " *") : new mys(15, njb2.getType(), njb2.getName());
            mys2.add(mys3);
            this.aaa(njb2, mys3);
            njb2 = (njb)this.ResourceTree.aah(njb2);
        }
    }

    @Override
    protected JPopupMenu rum() {
        JPopupMenu jPopupMenu = super.rum();
        jPopupMenu.add(new JSeparator());
        this.bols = new nao(this, "Add Resource");
        this.bolt = new nap(this, "Delete Resource");
        this.boiw = new naq(this, "Save ResourceTree");
        jPopupMenu.add(this.bols);
        jPopupMenu.add(this.boiw);
        jPopupMenu.addSeparator();
        jPopupMenu.add(this.bolt);
        return jPopupMenu;
    }

    @Override
    protected void ruo() {
        int n = JOptionPane.showConfirmDialog(this, "Do you really want to remove all\nnodes under the TrashCanNode?", "Empty TrashCan", 0);
        if (n == 0) {
            nhv.aav(0, "SFXMLResourceTreeView", "emptyTrashCan() Emptying TrashCan");
            mys mys2 = null;
            for (int i = this.bolk.getChildCount() - 1; i >= 0; --i) {
                mys2 = (mys)this.bolk.getChildAt(i);
                this.boli.removeNodeFromParent(mys2);
                this.bnxs.bow(mys2.getName());
            }
            this.boli.reload(this.bolk);
        }
    }

    @Override
    protected void aaa(mys mys2) {
        Comparable comparable;
        if (mys2.getChildCount() > 0) {
            Enumeration enumeration = mys2.children();
            comparable = null;
            while (enumeration.hasMoreElements()) {
                comparable = (mys)enumeration.nextElement();
                this.aaa((mys)comparable);
            }
        }
        nhv.aav(0, "SFXMLResourceTreeView", "removeSubtree() Removing node " + mys2.getName());
        int n = this.ResourceTree.arm(mys2.getName());
        comparable = this.ResourceTree.dxj(n);
        this.ResourceTree.aaj((ngx)comparable);
    }
}

