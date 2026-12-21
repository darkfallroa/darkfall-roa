// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;

class nad
extends AbstractAction {
    static final /* synthetic */ boolean boia;
    final /* synthetic */ nac boib;

    nad(nac nac2, String string) {
        this.boib = nac2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.boib.bolh.getSelectionModel().getSelectionPath();
        if (treePath == null || this.boib.aac((mys)treePath.getLastPathComponent())) {
            return;
        }
        mys mys2 = (mys)treePath.getLastPathComponent();
        Object[] objectArray = null;
        switch (mys2.aca()) {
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
        String string = (String)JOptionPane.showInputDialog(this.boib, "Select NodeType", "Add Node", 3, null, objectArray, "Null");
        if (string == null) {
            return;
        }
        mys mys3 = null;
        if (string.equals("RecipeCrafting")) {
            String string2 = this.boib.bnxs.ruv();
            if (string2 == null || string2.trim().equals("")) {
                nhv.aav(5, "SFXMLRecipeTreeView.AddNode", "actionPerformed() No resorce has been selected.");
                return;
            }
            int n = this.boib.ResourceTree.arm(string2);
            if (n <= 0) {
                nhv.aav(5, "SFXMLRecipeTreeView.AddNode", "actionPerformed() The selected resorce is invalid.");
                return;
            }
            Integer n2 = new Integer(n);
            if (this.boib.bohx.containsKey(n2)) {
                nhv.aav(5, "SFXMLRecipeTreeView.AddNode", "actionPerformed() A recipe for the resource already exists.");
                return;
            }
            ddz ddz2 = new ddz();
            ddz2.ResourceType = n;
            ddz2.gjm = 1;
            ddz2.uao = 0.0f;
            ddz[] ddzArray = new ddz[]{ddz2};
            deh deh2 = new deh();
            deh2.aai(n);
            deh2.akx(1);
            deh2.akb(0.0f);
            deh2.akc(1.0f);
            deh2.bqk(SFResourceConstants.ucl);
            deh2.Ingredients = ddzArray;
            mys3 = this.boib.aak(deh2);
            this.boib.bohx.put(n2, deh2);
            nhv.aav(0, "SFXMLRecipeTreeView.AddNode", "actionPerformed() Added " + String.valueOf(deh2));
        } else if (string.equals("RecipeEnchanting")) {
            String string3 = this.boib.bnxs.ruv();
            if (string3 == null || string3.trim().equals("")) {
                nhv.aav(5, "SFXMLRecipeTreeView.AddNode", "actionPerformed() No resorce has been selected. It is needed as an ingredient.");
                return;
            }
            int n = this.boib.ResourceTree.arm(string3);
            if (n <= 0) {
                nhv.aav(5, "SFXMLRecipeTreeView.AddNode", "actionPerformed() The selected resorce is invalid.");
                return;
            }
            String string4 = JOptionPane.showInputDialog(this.boib, "Enter EnchantmentName", "Add Enchantment", 3);
            if (string4 == null || string4.trim().equals("")) {
                return;
            }
            if (this.boib.bohy.containsKey(string4 = string4.trim())) {
                nhv.aav(5, "SFXMLRecipeTreeView.AddNode", "actionPerformed() A recipe with the same name already exists.");
                return;
            }
            int n3 = this.boib.rxl();
            Integer n4 = new Integer(n3);
            if (this.boib.bohy.containsKey(n4)) {
                nhv.aav(5, "SFXMLRecipeTreeView.AddNode", "actionPerformed() A recipe with the same type already exists.");
                return;
            }
            ddz ddz3 = new ddz();
            ddz3.ResourceType = n;
            ddz3.gjm = 1;
            ddz3.uao = 0.0f;
            ddz[] ddzArray = new ddz[]{ddz3};
            azq azq2 = new azq();
            azq2.aom(5);
            azq2.aon(3);
            azq2.ani(1104);
            azq2.acj(0.0f);
        } else if (string.equals("Ingredient")) {
            String string5 = this.boib.bnxs.ruv();
            if (string5 == null || string5.trim().equals("")) {
                nhv.aav(5, "SFXMLRecipeTreeView.AddNode", "actionPerformed() No resorce has been selected.");
                return;
            }
            int n = this.boib.ResourceTree.arm(string5);
            if (n <= 0) {
                nhv.aav(5, "SFXMLRecipeTreeView.AddNode", "actionPerformed() The selected resorce is invalid.");
                return;
            }
            ddz ddz4 = new ddz();
            ddz4.ResourceType = n;
            ddz4.gjm = 1;
            ddz4.uao = 0.0f;
            deg deg2 = (deg)mys2.anl();
            if (!deg2.addIngredient(ddz4)) {
                return;
            }
            mys3 = new mys(7, ddz4);
            nhv.aav(0, "SFXMLRecipeTreeView.AddNode", "actionPerformed() Adding " + String.valueOf(ddz4));
        } else if (string.equals("RequiredSkill")) {
            String string6 = this.boib.bnxs.ruw();
            if (string6 == null || string6.trim().equals("")) {
                nhv.aav(5, "SFXMLRecipeTreeView.AddNode", "actionPerformed() No skill has been selected.");
                return;
            }
            int n = this.boib.kps.arm(string6);
            if (n <= 0) {
                nhv.aav(5, "SFXMLRecipeTreeView.AddNode", "actionPerformed() The selected skill is invalid.");
                return;
            }
            dek dek2 = new dek();
            dek2.SkillType = n;
            dek2.SkillLevel = 1.0f;
            dek2.ubr = 0.0f;
            dek2.ubs = false;
            deh deh3 = (deh)mys2.anl();
            if (!deh3.aaa(dek2)) {
                return;
            }
            mys3 = new mys(14, dek2);
            nhv.aav(0, "SFXMLRecipeTreeView.AddNode", "actionPerformed() Adding " + String.valueOf(dek2));
        } else if (string.equals("EnchantmentConfiguration")) {
            Object[] objectArray2 = azs.chx();
            String string7 = (String)JOptionPane.showInputDialog(this.boib, "EnchantmentConfiguration", "Select EnchantmentClassName", 3, null, objectArray2, "Null");
            if (string7 == null) {
                return;
            }
            int n = azs.afg(string7);
            if (n <= 0) {
                nhv.aav(0, "SFXMLRecipeTreeView.AddNode", "actionPerformed() EnchantmentClassName '" + string7 + "' is invalid.");
                return;
            }
            Object[] objectArray3 = azs.chy();
            String string8 = (String)JOptionPane.showInputDialog(this.boib, "EnchantmentConfiguration", "Select ItemClassName", 3, null, objectArray3, "Null");
            if (string8 == null) {
                return;
            }
            int n5 = azs.afh(string8);
            if (n5 <= 0) {
                nhv.aav(0, "SFXMLRecipeTreeView.AddNode", "actionPerformed() ItemClassName '" + string8 + "' is invalid.");
                return;
            }
            azq azq3 = new azq();
            azq3.aom(n);
            azq3.aon(n5);
            switch (n) {
                case 1: {
                    azq3.ans(bsb.mqo);
                    azq3.aep(SFSkillConstants.waa);
                    azq3.acj(5.0f);
                    break;
                }
                case 2: {
                    azq3.aep(SFSkillConstants.waa);
                    azq3.acj(0.0f);
                    break;
                }
                case 3: {
                    azq3.aai(SFResourceConstants.ucs);
                    azq3.acj(5.0f);
                    break;
                }
                case 4: {
                    azq3.ani(208);
                    azq3.acj(0.0f);
                    break;
                }
                case 5: {
                    azq3.ani(1104);
                    azq3.acj(0.0f);
                    break;
                }
                case 6: {
                    azq3.aep(SFSkillConstants.waa);
                    break;
                }
                default: {
                    nhv.aav(0, "SFXMLRecipeTreeView.AddNode", "actionPerformed() EnchantmentClassName '" + string7 + "' is invalid.");
                    return;
                }
            }
            mys3 = new mys(5, azq3);
            nhv.aav(0, "SFXMLRecipeTreeView.AddNode", "actionPerformed() Adding " + String.valueOf(azq3));
        } else {
            nhv.aav(0, "SFXMLRecipeTreeView.AddNode", "actionPerformed() Invalid nodetype provided: '" + string + "'");
            return;
        }
        if (!boia && mys3 == null) {
            throw new AssertionError();
        }
        mys2.add(mys3);
        this.boib.boli.reload(mys2);
        this.boib.bolh.getSelectionModel().setSelectionPath(treePath.pathByAddingChild(mys3));
        switch (mys3.aca()) {
            case 5: {
                this.boib.bnxs.aaa((azq)mys3.anl());
                break;
            }
            case 7: {
                this.boib.bnxs.aaa((ddz)mys3.anl());
                break;
            }
            case 12: {
                this.boib.bnxs.aai((deh)mys3.anl());
                break;
            }
            case 13: {
                this.boib.bnxs.aaa((dei)mys3.anl());
                break;
            }
            case 14: {
                this.boib.bnxs.aac((dek)mys3.anl());
                break;
            }
            default: {
                return;
            }
        }
    }

    static {
        boia = !nac.class.desiredAssertionStatus();
    }
}

