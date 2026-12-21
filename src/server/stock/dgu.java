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

public class dgu
extends hjq {
    protected Action eqN = null;
    protected dux ResourceTree = hsj.bvJ();

    public dgu(fwq fwq2) {
        super(fwq2);
    }

    @Override
    public void init() {
        super.init();
        this.dSS.setCellRenderer(new igm(this));
    }

    @Override
    protected DefaultTreeModel Mb() {
        fcv fcv2 = this.ResourceTree.awh();
        if (fcv2 == null) {
            dkh.c(5, "SFXMLResourceTreeView", "createTreeModel() RootNode is null.");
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
        cex cex2 = (cex)this.ResourceTree.d(fcv2);
        while (cex2 != null) {
            og og3 = null;
            og3 = cex2.Km().endsWith("doom_01.dds") ? new og(15, cex2.getType(), cex2.getName() + " *") : new og(15, cex2.getType(), cex2.getName());
            og2.add(og3);
            this.a(cex2, og3);
            cex2 = (cex)this.ResourceTree.e(cex2);
        }
    }

    @Override
    protected JPopupMenu Mc() {
        JPopupMenu jPopupMenu = super.Mc();
        jPopupMenu.add(new JSeparator());
        this.imC = new lho(this, "Add Resource");
        this.imD = new lhp(this, "Delete Resource");
        this.eqN = new lhj(this, "Save ResourceTree");
        jPopupMenu.add(this.imC);
        jPopupMenu.add(this.eqN);
        jPopupMenu.addSeparator();
        jPopupMenu.add(this.imD);
        return jPopupMenu;
    }

    @Override
    protected void Md() {
        int n2 = JOptionPane.showConfirmDialog(this, "Do you really want to remove all\nnodes under the TrashCanNode?", "Empty TrashCan", 0);
        if (n2 == 0) {
            dkh.c(0, "SFXMLResourceTreeView", "emptyTrashCan() Emptying TrashCan");
            og og2 = null;
            for (int i2 = this.imy.getChildCount() - 1; i2 >= 0; --i2) {
                og2 = (og)this.imy.getChildAt(i2);
                this.imw.removeNodeFromParent(og2);
                this.Wu.jS(og2.getName());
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
        dkh.c(0, "SFXMLResourceTreeView", "removeSubtree() Removing node " + og2.getName());
        int n2 = this.ResourceTree.getType(og2.getName());
        comparable = this.ResourceTree.pi(n2);
        this.ResourceTree.g((fcv)comparable);
    }
}

