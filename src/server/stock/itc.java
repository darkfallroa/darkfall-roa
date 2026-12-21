// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;

class itc
extends AbstractAction {
    static final /* synthetic */ boolean s;
    final /* synthetic */ btp jfP;

    itc(btp btp2, String string) {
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
        Object[] objectArray = null;
        switch (og2.getNodeType()) {
            case 12: {
                objectArray = new String[]{"Ingredient", "RequiredSkill"};
                break;
            }
            case 13: {
                objectArray = new String[]{"EnchantmentConfiguration", "Ingredient"};
                break;
            }
            case 16: {
                objectArray = new String[]{"RecipeCrafting", "RecipeEnchanting"};
                break;
            }
            default: {
                return;
            }
        }
        String string = (String)JOptionPane.showInputDialog(this.jfP, "Select NodeType", "Add Node", 3, null, objectArray, "Null");
        if (string == null) {
            return;
        }
        og og3 = null;
        if (string.equals("RecipeCrafting")) {
            String string2 = this.jfP.Wu.aXh();
            if (string2 == null || string2.trim().equals("")) {
                dkh.c(5, "SFXMLRecipeTreeView.AddNode", "actionPerformed() No resorce has been selected.");
                return;
            }
            int n2 = btp.a(this.jfP).getType(string2);
            if (n2 <= 0) {
                dkh.c(5, "SFXMLRecipeTreeView.AddNode", "actionPerformed() The selected resorce is invalid.");
                return;
            }
            Integer n3 = new Integer(n2);
            if (btp.b(this.jfP).containsKey(n3)) {
                dkh.c(5, "SFXMLRecipeTreeView.AddNode", "actionPerformed() A recipe for the resource already exists.");
                return;
            }
            hou hou2 = new hou();
            hou2.ResourceType = n2;
            hou2.jW = 1;
            hou2.itE = 0.0f;
            hou[] houArray = new hou[]{hou2};
            aax aax2 = new aax();
            aax2.S(n2);
            aax2.aa(1);
            aax2.aA(0.0f);
            aax2.aB(1.0f);
            aax2.cO(lft.kYb);
            aax2.Ingredients = houArray;
            og3 = btp.a(this.jfP, aax2);
            btp.b(this.jfP).put(n3, aax2);
            dkh.c(0, "SFXMLRecipeTreeView.AddNode", "actionPerformed() Added " + aax2);
        } else if (string.equals("RecipeEnchanting")) {
            String string3 = this.jfP.Wu.aXh();
            if (string3 == null || string3.trim().equals("")) {
                dkh.c(5, "SFXMLRecipeTreeView.AddNode", "actionPerformed() No resorce has been selected. It is needed as an ingredient.");
                return;
            }
            int n4 = btp.a(this.jfP).getType(string3);
            if (n4 <= 0) {
                dkh.c(5, "SFXMLRecipeTreeView.AddNode", "actionPerformed() The selected resorce is invalid.");
                return;
            }
            String string4 = JOptionPane.showInputDialog(this.jfP, "Enter EnchantmentName", "Add Enchantment", 3);
            if (string4 == null || string4.trim().equals("")) {
                return;
            }
            string4 = string4.trim();
            if (btp.c(this.jfP).containsKey(string4)) {
                dkh.c(5, "SFXMLRecipeTreeView.AddNode", "actionPerformed() A recipe with the same name already exists.");
                return;
            }
            int n5 = btp.d(this.jfP);
            Integer n6 = new Integer(n5);
            if (btp.c(this.jfP).containsKey(n6)) {
                dkh.c(5, "SFXMLRecipeTreeView.AddNode", "actionPerformed() A recipe with the same type already exists.");
                return;
            }
            hou hou3 = new hou();
            hou3.ResourceType = n4;
            hou3.jW = 1;
            hou3.itE = 0.0f;
            hou[] houArray = new hou[]{hou3};
            atq atq2 = new atq();
            atq2.fS(5);
            atq2.fT(3);
            atq2.fU(1104);
            atq2.bC(0.0f);
        } else if (string.equals("Ingredient")) {
            String string5 = this.jfP.Wu.aXh();
            if (string5 == null || string5.trim().equals("")) {
                dkh.c(5, "SFXMLRecipeTreeView.AddNode", "actionPerformed() No resorce has been selected.");
                return;
            }
            int n7 = btp.a(this.jfP).getType(string5);
            if (n7 <= 0) {
                dkh.c(5, "SFXMLRecipeTreeView.AddNode", "actionPerformed() The selected resorce is invalid.");
                return;
            }
            hou hou4 = new hou();
            hou4.ResourceType = n7;
            hou4.jW = 1;
            hou4.itE = 0.0f;
            sb sb2 = (sb)og2.getValue();
            if (!sb2.addIngredient(hou4)) {
                return;
            }
            og3 = new og(7, hou4);
            dkh.c(0, "SFXMLRecipeTreeView.AddNode", "actionPerformed() Adding " + hou4);
        } else if (string.equals("RequiredSkill")) {
            String string6 = this.jfP.Wu.aXi();
            if (string6 == null || string6.trim().equals("")) {
                dkh.c(5, "SFXMLRecipeTreeView.AddNode", "actionPerformed() No skill has been selected.");
                return;
            }
            int n8 = btp.e(this.jfP).getType(string6);
            if (n8 <= 0) {
                dkh.c(5, "SFXMLRecipeTreeView.AddNode", "actionPerformed() The selected skill is invalid.");
                return;
            }
            jhw jhw2 = new jhw();
            jhw2.SkillType = n8;
            jhw2.SkillLevel = 1.0f;
            jhw2.iVx = 0.0f;
            jhw2.jAE = false;
            aax aax3 = (aax)og2.getValue();
            if (!aax3.a(jhw2)) {
                return;
            }
            og3 = new og(14, jhw2);
            dkh.c(0, "SFXMLRecipeTreeView.AddNode", "actionPerformed() Adding " + jhw2);
        } else if (string.equals("EnchantmentConfiguration")) {
            Object[] objectArray2 = huz.bxY();
            String string7 = (String)JOptionPane.showInputDialog(this.jfP, "EnchantmentConfiguration", "Select EnchantmentClassName", 3, null, objectArray2, "Null");
            if (string7 == null) {
                return;
            }
            int n9 = huz.mK(string7);
            if (n9 <= 0) {
                dkh.c(0, "SFXMLRecipeTreeView.AddNode", "actionPerformed() EnchantmentClassName '" + string7 + "' is invalid.");
                return;
            }
            Object[] objectArray3 = huz.bxZ();
            String string8 = (String)JOptionPane.showInputDialog(this.jfP, "EnchantmentConfiguration", "Select ItemClassName", 3, null, objectArray3, "Null");
            if (string8 == null) {
                return;
            }
            int n10 = huz.mL(string8);
            if (n10 <= 0) {
                dkh.c(0, "SFXMLRecipeTreeView.AddNode", "actionPerformed() ItemClassName '" + string8 + "' is invalid.");
                return;
            }
            atq atq3 = new atq();
            atq3.fS(n9);
            atq3.fT(n10);
            switch (n9) {
                case 1: {
                    atq3.ab(mk.uA);
                    atq3.au(arc.aRB);
                    atq3.bC(5.0f);
                    break;
                }
                case 2: {
                    atq3.au(arc.aRB);
                    atq3.bC(0.0f);
                    break;
                }
                case 3: {
                    atq3.S(lft.kYg);
                    atq3.bC(5.0f);
                    break;
                }
                case 4: {
                    atq3.fU(208);
                    atq3.bC(0.0f);
                    break;
                }
                case 5: {
                    atq3.fU(1104);
                    atq3.bC(0.0f);
                    break;
                }
                case 6: {
                    atq3.au(arc.aRB);
                    break;
                }
                default: {
                    dkh.c(0, "SFXMLRecipeTreeView.AddNode", "actionPerformed() EnchantmentClassName '" + string7 + "' is invalid.");
                    return;
                }
            }
            og3 = new og(5, atq3);
            dkh.c(0, "SFXMLRecipeTreeView.AddNode", "actionPerformed() Adding " + atq3);
        } else {
            dkh.c(0, "SFXMLRecipeTreeView.AddNode", "actionPerformed() Invalid nodetype provided: '" + string + "'");
            return;
        }
        if (!s && og3 == null) {
            throw new AssertionError();
        }
        og2.add(og3);
        this.jfP.imw.reload(og2);
        this.jfP.dSS.getSelectionModel().setSelectionPath(treePath.pathByAddingChild(og3));
        switch (og3.getNodeType()) {
            case 5: {
                this.jfP.Wu.b((atq)og3.getValue());
                break;
            }
            case 7: {
                this.jfP.Wu.b((hou)og3.getValue());
                break;
            }
            case 12: {
                this.jfP.Wu.d((aax)og3.getValue());
                break;
            }
            case 13: {
                this.jfP.Wu.c((fnj)og3.getValue());
                break;
            }
            case 14: {
                this.jfP.Wu.d((jhw)og3.getValue());
                break;
            }
            default: {
                return;
            }
        }
    }

    static {
        s = !btp.class.desiredAssertionStatus();
    }
}

