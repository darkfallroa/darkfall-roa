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

public class dsq
extends hjq {
    protected Action eCT;
    protected dux dXA = hsj.bvF();

    public dsq(fwq fwq2) {
        super(fwq2);
    }

    @Override
    protected DefaultTreeModel Mb() {
        fcv fcv2 = this.dXA.awh();
        if (fcv2 == null) {
            return new DefaultTreeModel(new og(16, 0, "RootNode"));
        }
        this.imx = new og(16, 0, fcv2.getName());
        DefaultTreeModel defaultTreeModel = new DefaultTreeModel(this.imx);
        this.a(fcv2, this.imx);
        this.imy = new og(18, 0, "** TRASHCAN NODE **");
        this.imx.add(this.imy);
        return defaultTreeModel;
    }

    private void a(fcv fcv2, og og2) {
        fcv fcv3 = this.dXA.d(fcv2);
        og og3 = null;
        while (fcv3 != null) {
            og3 = new og(1, fcv3.getType(), fcv3.getName());
            og2.add(og3);
            this.a(fcv3, og3);
            fcv3 = this.dXA.e(fcv3);
        }
    }

    @Override
    protected JPopupMenu Mc() {
        JPopupMenu jPopupMenu = super.Mc();
        jPopupMenu.add(new JSeparator());
        this.imC = new hai(this, "Add Action");
        this.imD = new haj(this, "Delete Action");
        this.eCT = new hag(this, "Save ActionTree");
        jPopupMenu.add(this.imC);
        jPopupMenu.add(this.eCT);
        jPopupMenu.addSeparator();
        jPopupMenu.add(this.imD);
        return jPopupMenu;
    }

    @Override
    protected void Md() {
        int n2 = JOptionPane.showConfirmDialog(this, "Do you really want to remove all\nnodes under the TrashCanNode?", "Empty TrashCan", 0);
        if (n2 == 0) {
            og og2 = null;
            for (int i2 = this.imy.getChildCount() - 1; i2 >= 0; --i2) {
                og2 = (og)this.imy.getChildAt(i2);
                this.imw.removeNodeFromParent(og2);
                this.a(og2);
            }
            this.imw.reload(this.imy);
        }
    }

    @Override
    protected void a(og og2) {
        Comparable comparable;
        if (og2.getChildCount() > 0) {
            Enumeration enumeration = og2.children();
            comparable = null;
            while (enumeration.hasMoreElements()) {
                comparable = (og)enumeration.nextElement();
                this.a((og)comparable);
            }
        }
        int n2 = this.dXA.getType(og2.getName());
        comparable = this.dXA.pi(n2);
        this.dXA.g((fcv)comparable);
    }
}

