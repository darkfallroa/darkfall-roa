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

public class epf
extends hjq {
    protected Action fuI = null;
    protected dux Xl = hsj.bvK();

    public epf(fwq fwq2) {
        super(fwq2);
    }

    @Override
    protected DefaultTreeModel Mb() {
        fcv fcv2 = this.Xl.awh();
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
        fcv fcv3 = this.Xl.d(fcv2);
        og og3 = null;
        while (fcv3 != null) {
            og3 = new og(17, fcv3.getType(), fcv3.getName());
            og2.add(og3);
            this.a(fcv3, og3);
            fcv3 = this.Xl.e(fcv3);
        }
    }

    @Override
    protected JPopupMenu Mc() {
        JPopupMenu jPopupMenu = super.Mc();
        jPopupMenu.add(new JSeparator());
        this.imC = new fms(this, "Add Skill");
        this.imD = new fmv(this, "Delete Skill");
        this.fuI = new fmt(this, "Save SkillTree");
        jPopupMenu.add(this.imC);
        jPopupMenu.add(this.fuI);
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
                this.Wu.jT(og2.getName());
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
        int n2 = this.Xl.getType(og2.getName());
        comparable = this.Xl.pi(n2);
        this.Xl.g((fcv)comparable);
    }
}

