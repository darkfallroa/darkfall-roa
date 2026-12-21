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

public class mxq
extends nbu {
    protected Action boaq;
    protected SFListItemTree caw = SFGamelogicInfo.sbv();

    public mxq(mxm mxm2) {
        super(mxm2);
    }

    @Override
    public void ack() {
        super.ack();
        this.bolh.setCellRenderer(new mxu(this));
    }

    @Override
    protected DefaultTreeModel rul() {
        ngx ngx2 = this.caw.sgl();
        if (ngx2 == null) {
            nhv.aav(5, "SFXMLEffectTreeView", "createTreeModel() RootNode is null.");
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
        nfl nfl2 = (nfl)this.caw.aag(ngx2);
        while (nfl2 != null) {
            mys mys3 = null;
            mys3 = nfl2.fja() != null ? new mys(4, nfl2.getType(), nfl2.getName() + " *") : new mys(4, nfl2.getType(), nfl2.getName());
            mys2.add(mys3);
            this.aaa(nfl2, mys3);
            nfl2 = (nfl)this.caw.aah(nfl2);
        }
    }

    @Override
    protected JPopupMenu rum() {
        JPopupMenu jPopupMenu = super.rum();
        jPopupMenu.add(new JSeparator());
        this.bols = new mxr(this, "Add Effect");
        this.bolt = new mxs(this, "Delete Effect");
        this.boaq = new mxt(this, "Save EffectTree");
        jPopupMenu.add(this.bols);
        jPopupMenu.add(this.boaq);
        jPopupMenu.addSeparator();
        jPopupMenu.add(this.bolt);
        return jPopupMenu;
    }

    @Override
    protected void ruo() {
        int n = JOptionPane.showConfirmDialog(this, "Do you really want to remove all\nnodes under the TrashCanNode?", "Empty TrashCan", 0);
        if (n == 0) {
            nhv.aav(0, "SFXMLEffectTreeView", "emptyTrashCan() Emptying TrashCan");
            mys mys2 = null;
            for (int i = this.bolk.getChildCount() - 1; i >= 0; --i) {
                mys2 = (mys)this.bolk.getChildAt(i);
                this.boli.removeNodeFromParent(mys2);
                this.aaa(mys2);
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
        nhv.aav(0, "SFXMLEffectTreeView", "removeSubtree() Removing node " + mys2.getName());
        int n = this.caw.arm(mys2.getName());
        comparable = this.caw.dxj(n);
        this.caw.aaj((ngx)comparable);
    }
}

