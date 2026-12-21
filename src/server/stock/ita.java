// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;

class ita
extends AbstractAction {
    final /* synthetic */ btp jfP;

    ita(btp btp2, String string) {
        this.jfP = btp2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.jfP.dSS.getSelectionModel().getSelectionPath();
        if (treePath == null || this.jfP.c((og)treePath.getLastPathComponent())) {
            return;
        }
        og og2 = (og)treePath.getLastPathComponent();
        if (og2.getNodeType() == 12) {
            String string = this.jfP.Wu.aXh();
            if (string == null || string.trim().equals("")) {
                dkh.c(5, "SFXMLRecipeTreeView.CopyNode", "actionPerformed() No resorce has been selected.");
                return;
            }
            int n2 = btp.a(this.jfP).getType(string);
            if (n2 <= 0) {
                dkh.c(5, "SFXMLRecipeTreeView.CopyNode", "actionPerformed() The selected resorce is invalid.");
                return;
            }
            Integer n3 = new Integer(n2);
            if (btp.b(this.jfP).containsKey(n3)) {
                dkh.c(5, "SFXMLRecipeTreeView.CopyNode", "actionPerformed() A recipe for the resource already exists.");
                return;
            }
            aax aax2 = (aax)((sb)og2.getValue()).createCopy();
            aax2.S(n2);
            og og3 = btp.a(this.jfP, aax2);
            this.jfP.imx.add(og3);
            this.jfP.imw.reload(this.jfP.imx);
            btp.b(this.jfP).put(n3, aax2);
            dkh.c(0, "SFXMLRecipeTreeView.CopyNode", "actionPerformed() Added " + aax2);
            this.jfP.Wu.d(aax2);
        } else if (og2.getNodeType() == 13) {
            String string = JOptionPane.showInputDialog(this.jfP, "Enter EnchantmentName", "e_");
            if (string == null || string.trim().equals("")) {
                return;
            }
            string = string.trim();
            if (btp.c(this.jfP).containsKey(string)) {
                dkh.c(5, "SFXMLRecipeTreeView.CopyNode", "actionPerformed() A recipe with the same name already exists.");
                return;
            }
            int n4 = btp.d(this.jfP);
            Integer n5 = new Integer(n4);
            if (btp.c(this.jfP).containsKey(n5)) {
                dkh.c(5, "SFXMLRecipeTreeView.CopyNode", "actionPerformed() A recipe with the same type already exists.");
                return;
            }
            fnj fnj2 = (fnj)((sb)og2.getValue()).createCopy();
            fnj2.EnchantmentType = n4;
            fnj2.EnchantmentName = string;
            og og4 = btp.a(this.jfP, fnj2);
            this.jfP.imx.add(og4);
            this.jfP.imw.reload(this.jfP.imx);
            btp.c(this.jfP).put(n5, fnj2);
            btp.c(this.jfP).put(string, fnj2);
            dkh.c(0, "SFXMLRecipeTreeView.CopyNode", "actionPerformed() Added " + fnj2);
            this.jfP.Wu.c(fnj2);
        } else if (og2.getNodeType() == 7) {
            String string = this.jfP.Wu.aXh();
            if (string == null || string.trim().equals("")) {
                dkh.c(5, "SFXMLRecipeTreeView.CopyNode", "actionPerformed() No resorce has been selected.");
                return;
            }
            int n6 = btp.a(this.jfP).getType(string);
            if (n6 <= 0) {
                dkh.c(5, "SFXMLRecipeTreeView.CopyNode", "actionPerformed() The selected resorce is invalid.");
                return;
            }
            hou hou2 = ((hou)og2.getValue()).btL();
            hou2.ResourceType = n6;
            og og5 = (og)og2.getParent();
            sb sb2 = (sb)og5.getValue();
            if (!sb2.addIngredient(hou2)) {
                return;
            }
            og og6 = new og(7, hou2);
            og5.add(og6);
            this.jfP.imw.reload(og5);
            dkh.c(0, "SFXMLRecipeTreeView.CopyNode", "actionPerformed() Added " + hou2);
            this.jfP.Wu.b(hou2);
        } else if (og2.getNodeType() == 14) {
            String string = this.jfP.Wu.aXi();
            if (string == null || string.trim().equals("")) {
                dkh.c(5, "SFXMLRecipeTreeView.CopyNode", "actionPerformed() No skill has been selected.");
                return;
            }
            int n7 = btp.e(this.jfP).getType(string);
            if (n7 <= 0) {
                dkh.c(5, "SFXMLRecipeTreeView.CopyNode", "actionPerformed() The selected skill is invalid.");
                return;
            }
            jhw jhw2 = ((jhw)og2.getValue()).bQg();
            jhw2.SkillType = n7;
            og og7 = (og)og2.getParent();
            aax aax3 = (aax)og7.getValue();
            if (!aax3.a(jhw2)) {
                return;
            }
            og og8 = new og(14, jhw2);
            og7.add(og8);
            this.jfP.imw.reload(og7);
            dkh.c(0, "SFXMLRecipeTreeView.CopyNode", "actionPerformed() Added " + jhw2);
            this.jfP.Wu.d(jhw2);
        }
    }
}

