// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;

class nae
extends AbstractAction {
    final /* synthetic */ nac boic;

    nae(nac nac2, String string) {
        this.boic = nac2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.boic.bolh.getSelectionModel().getSelectionPath();
        if (treePath == null || this.boic.aac((mys)treePath.getLastPathComponent())) {
            return;
        }
        mys mys2 = (mys)treePath.getLastPathComponent();
        if (mys2.aca() == 12) {
            String string = this.boic.bnxs.ruv();
            if (string == null || string.trim().equals("")) {
                nhv.aav(5, "SFXMLRecipeTreeView.CopyNode", "actionPerformed() No resorce has been selected.");
                return;
            }
            int n = this.boic.ResourceTree.arm(string);
            if (n <= 0) {
                nhv.aav(5, "SFXMLRecipeTreeView.CopyNode", "actionPerformed() The selected resorce is invalid.");
                return;
            }
            Integer n2 = new Integer(n);
            if (this.boic.bohx.containsKey(n2)) {
                nhv.aav(5, "SFXMLRecipeTreeView.CopyNode", "actionPerformed() A recipe for the resource already exists.");
                return;
            }
            deh deh2 = (deh)((deg)mys2.anl()).createCopy();
            deh2.aai(n);
            mys mys3 = this.boic.aak(deh2);
            this.boic.bolj.add(mys3);
            this.boic.boli.reload(this.boic.bolj);
            this.boic.bohx.put(n2, deh2);
            nhv.aav(0, "SFXMLRecipeTreeView.CopyNode", "actionPerformed() Added " + String.valueOf(deh2));
            this.boic.bnxs.aai(deh2);
        } else if (mys2.aca() == 13) {
            String string = JOptionPane.showInputDialog(this.boic, "Enter EnchantmentName", "e_");
            if (string == null || string.trim().equals("")) {
                return;
            }
            if (this.boic.bohy.containsKey(string = string.trim())) {
                nhv.aav(5, "SFXMLRecipeTreeView.CopyNode", "actionPerformed() A recipe with the same name already exists.");
                return;
            }
            int n = this.boic.rxl();
            Integer n3 = new Integer(n);
            if (this.boic.bohy.containsKey(n3)) {
                nhv.aav(5, "SFXMLRecipeTreeView.CopyNode", "actionPerformed() A recipe with the same type already exists.");
                return;
            }
            dei dei2 = (dei)((deg)mys2.anl()).createCopy();
            dei2.EnchantmentType = n;
            dei2.EnchantmentName = string;
            mys mys4 = this.boic.aac(dei2);
            this.boic.bolj.add(mys4);
            this.boic.boli.reload(this.boic.bolj);
            this.boic.bohy.put(n3, dei2);
            this.boic.bohy.put(string, dei2);
            nhv.aav(0, "SFXMLRecipeTreeView.CopyNode", "actionPerformed() Added " + String.valueOf(dei2));
            this.boic.bnxs.aaa(dei2);
        } else if (mys2.aca() == 7) {
            String string = this.boic.bnxs.ruv();
            if (string == null || string.trim().equals("")) {
                nhv.aav(5, "SFXMLRecipeTreeView.CopyNode", "actionPerformed() No resorce has been selected.");
                return;
            }
            int n = this.boic.ResourceTree.arm(string);
            if (n <= 0) {
                nhv.aav(5, "SFXMLRecipeTreeView.CopyNode", "actionPerformed() The selected resorce is invalid.");
                return;
            }
            ddz ddz2 = ((ddz)mys2.anl()).ifv();
            ddz2.ResourceType = n;
            mys mys5 = (mys)mys2.getParent();
            deg deg2 = (deg)mys5.anl();
            if (!deg2.addIngredient(ddz2)) {
                return;
            }
            mys mys6 = new mys(7, ddz2);
            mys5.add(mys6);
            this.boic.boli.reload(mys5);
            nhv.aav(0, "SFXMLRecipeTreeView.CopyNode", "actionPerformed() Added " + String.valueOf(ddz2));
            this.boic.bnxs.aaa(ddz2);
        } else if (mys2.aca() == 14) {
            String string = this.boic.bnxs.ruw();
            if (string == null || string.trim().equals("")) {
                nhv.aav(5, "SFXMLRecipeTreeView.CopyNode", "actionPerformed() No skill has been selected.");
                return;
            }
            int n = this.boic.kps.arm(string);
            if (n <= 0) {
                nhv.aav(5, "SFXMLRecipeTreeView.CopyNode", "actionPerformed() The selected skill is invalid.");
                return;
            }
            dek dek2 = ((dek)mys2.anl()).igf();
            dek2.SkillType = n;
            mys mys7 = (mys)mys2.getParent();
            deh deh3 = (deh)mys7.anl();
            if (!deh3.aaa(dek2)) {
                return;
            }
            mys mys8 = new mys(14, dek2);
            mys7.add(mys8);
            this.boic.boli.reload(mys7);
            nhv.aav(0, "SFXMLRecipeTreeView.CopyNode", "actionPerformed() Added " + String.valueOf(dek2));
            this.boic.bnxs.aac(dek2);
        }
    }
}

