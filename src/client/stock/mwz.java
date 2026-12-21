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

public class mwz
extends nbu {
    protected Action bnxc;
    protected SFListItemTree bdwa = SFGamelogicInfo.sbu();

    public mwz(mxm mxm2) {
        super(mxm2);
    }

    @Override
    protected DefaultTreeModel rul() {
        ngx ngx2 = this.bdwa.sgl();
        if (ngx2 == null) {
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
        ngx ngx3 = this.bdwa.aag(ngx2);
        mys mys3 = null;
        while (ngx3 != null) {
            mys3 = new mys(1, ngx3.getType(), ngx3.getName());
            mys2.add(mys3);
            this.aaa(ngx3, mys3);
            ngx3 = this.bdwa.aah(ngx3);
        }
    }

    @Override
    protected JPopupMenu rum() {
        JPopupMenu jPopupMenu = super.rum();
        jPopupMenu.add(new JSeparator());
        this.bols = new mxa(this, "Add Action");
        this.bolt = new mxb(this, "Delete Action");
        this.bnxc = new mxc(this, "Save ActionTree");
        jPopupMenu.add(this.bols);
        jPopupMenu.add(this.bnxc);
        jPopupMenu.addSeparator();
        jPopupMenu.add(this.bolt);
        return jPopupMenu;
    }

    @Override
    protected void ruo() {
        int n = JOptionPane.showConfirmDialog(this, "Do you really want to remove all\nnodes under the TrashCanNode?", "Empty TrashCan", 0);
        if (n == 0) {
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
        int n = this.bdwa.arm(mys2.getName());
        comparable = this.bdwa.dxj(n);
        this.bdwa.aaj((ngx)comparable);
    }
}

