// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;

class naf
extends AbstractAction {
    final /* synthetic */ nac boid;

    naf(nac nac2, String string) {
        this.boid = nac2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.boid.bolh.getSelectionModel().getSelectionPath();
        if (treePath == null || this.boid.aac((mys)treePath.getLastPathComponent())) {
            return;
        }
        int n = JOptionPane.showConfirmDialog(this.boid, "Do you really want to delete the node", "Deletion confirmation", 0);
        if (n == 1) {
            return;
        }
        mys mys2 = (mys)treePath.getLastPathComponent();
        if (mys2.aca() == 12) {
            deh deh2 = (deh)mys2.anl();
            this.boid.bohx.remove(new Integer(deh2.getResourceType()));
            this.boid.boli.removeNodeFromParent(mys2);
            nhv.aav(0, "SFXMLRecipeTreeView.DeleteNode", "actionPerformed() Removed " + String.valueOf(deh2));
        } else if (mys2.aca() == 13) {
            dei dei2 = (dei)mys2.anl();
            this.boid.bohy.remove(new Integer(dei2.EnchantmentType));
            this.boid.bohy.remove(dei2.getEnchantmentName());
            this.boid.boli.removeNodeFromParent(mys2);
            nhv.aav(0, "SFXMLRecipeTreeView.DeleteNode", "actionPerformed() Removed " + String.valueOf(dei2));
        } else if (mys2.aca() == 7) {
            ddz ddz2 = (ddz)mys2.anl();
            mys mys3 = (mys)mys2.getParent();
            deg deg2 = (deg)mys3.anl();
            if (!deg2.removeIngredient(ddz2)) {
                return;
            }
            this.boid.boli.removeNodeFromParent(mys2);
            nhv.aav(0, "SFXMLRecipeTreeView.DeleteNode", "actionPerformed() Removed " + String.valueOf(ddz2));
        } else if (mys2.aca() == 14) {
            dek dek2 = (dek)mys2.anl();
            mys mys4 = (mys)mys2.getParent();
            deh deh3 = (deh)mys4.anl();
            if (!deh3.aab(dek2)) {
                return;
            }
            this.boid.boli.removeNodeFromParent(mys2);
            nhv.aav(0, "SFXMLRecipeTreeView.DeleteNode", "actionPerformed() Removed " + String.valueOf(dek2));
        } else if (mys2.aca() == 5) {
            azq azq2 = (azq)mys2.anl();
            mys mys5 = (mys)mys2.getParent();
            dei dei3 = (dei)mys5.anl();
            this.boid.boli.removeNodeFromParent(mys2);
            nhv.aav(0, "SFXMLRecipeTreeView.DeleteNode", "actionPerformed() Removed " + String.valueOf(azq2));
        }
    }
}

