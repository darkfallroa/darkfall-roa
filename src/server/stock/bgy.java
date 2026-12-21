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

public class bgy
extends hjq {
    protected Action csc;
    protected Action csd;
    protected dux Oz = hsj.bvH();

    public bgy(fwq fwq2) {
        super(fwq2);
    }

    @Override
    protected DefaultTreeModel Mb() {
        fcv fcv2 = this.Oz.awh();
        if (fcv2 == null) {
            dkh.c(5, "SFXMLFunctionTreeView", "createTreeModel() RootNode is null.");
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
        fcv fcv3 = this.Oz.d(fcv2);
        og og3 = null;
        while (fcv3 != null) {
            og3 = new og(6, fcv3.getType(), fcv3.getName());
            og2.add(og3);
            this.a(fcv3, og3);
            fcv3 = this.Oz.e(fcv3);
        }
    }

    @Override
    protected JPopupMenu Mc() {
        JPopupMenu jPopupMenu = super.Mc();
        jPopupMenu.add(new JSeparator());
        this.imC = new ipf(this, "Add Function");
        this.imD = new ipg(this, "Delete Function");
        this.csc = new iph(this, "Save FunctionTree");
        this.csd = new ipj(this, "Save ObjectFunctionList");
        jPopupMenu.add(this.imC);
        jPopupMenu.add(this.csc);
        jPopupMenu.add(this.csd);
        jPopupMenu.addSeparator();
        jPopupMenu.add(this.imD);
        return jPopupMenu;
    }

    @Override
    protected void Md() {
        int n2 = JOptionPane.showConfirmDialog(this, "Do you really want to remove all\nnodes under the TrashCanNode?", "Empty TrashCan", 0);
        if (n2 == 0) {
            dkh.c(0, "SFXMLFunctionTreeView", "emptyTrashCan() Emptying TrashCan");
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
        dkh.c(0, "SFXMLEffectTreeView", "removeSubtree() Removing node " + og2.getName());
        int n2 = this.Oz.getType(og2.getName());
        comparable = this.Oz.pi(n2);
        this.Oz.g((fcv)comparable);
    }
}

