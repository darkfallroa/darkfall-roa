// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;

class ite
extends AbstractAction {
    final /* synthetic */ btp jfP;

    ite(btp btp2, String string) {
        this.jfP = btp2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.jfP.dSS.getSelectionModel().getSelectionPath();
        if (treePath == null || this.jfP.c((og)treePath.getLastPathComponent())) {
            return;
        }
        int n2 = JOptionPane.showConfirmDialog(this.jfP, "Do you really want to delete the node", "Deletion confirmation", 0);
        if (n2 == 1) {
            return;
        }
        og og2 = (og)treePath.getLastPathComponent();
        if (og2.getNodeType() == 12) {
            aax aax2 = (aax)og2.getValue();
            btp.b(this.jfP).remove(new Integer(aax2.br()));
            this.jfP.imw.removeNodeFromParent(og2);
            dkh.c(0, "SFXMLRecipeTreeView.DeleteNode", "actionPerformed() Removed " + aax2);
        } else if (og2.getNodeType() == 13) {
            fnj fnj2 = (fnj)og2.getValue();
            btp.c(this.jfP).remove(new Integer(fnj2.EnchantmentType));
            btp.c(this.jfP).remove(fnj2.getEnchantmentName());
            this.jfP.imw.removeNodeFromParent(og2);
            dkh.c(0, "SFXMLRecipeTreeView.DeleteNode", "actionPerformed() Removed " + fnj2);
        } else if (og2.getNodeType() == 7) {
            hou hou2 = (hou)og2.getValue();
            og og3 = (og)og2.getParent();
            sb sb2 = (sb)og3.getValue();
            if (!sb2.removeIngredient(hou2)) {
                return;
            }
            this.jfP.imw.removeNodeFromParent(og2);
            dkh.c(0, "SFXMLRecipeTreeView.DeleteNode", "actionPerformed() Removed " + hou2);
        } else if (og2.getNodeType() == 14) {
            jhw jhw2 = (jhw)og2.getValue();
            og og4 = (og)og2.getParent();
            aax aax3 = (aax)og4.getValue();
            if (!aax3.b(jhw2)) {
                return;
            }
            this.jfP.imw.removeNodeFromParent(og2);
            dkh.c(0, "SFXMLRecipeTreeView.DeleteNode", "actionPerformed() Removed " + jhw2);
        } else if (og2.getNodeType() == 5) {
            atq atq2 = (atq)og2.getValue();
            og og5 = (og)og2.getParent();
            fnj fnj3 = (fnj)og5.getValue();
            this.jfP.imw.removeNodeFromParent(og2);
            dkh.c(0, "SFXMLRecipeTreeView.DeleteNode", "actionPerformed() Removed " + atq2);
        }
    }
}

