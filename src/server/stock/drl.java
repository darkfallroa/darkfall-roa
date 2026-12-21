// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;

class drl
extends AbstractAction {
    final /* synthetic */ fpd eBJ;

    drl(fpd fpd2, String string) {
        this.eBJ = fpd2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.eBJ.dSS.getSelectionModel().getSelectionPath();
        if (treePath == null || this.eBJ.c((og)treePath.getLastPathComponent())) {
            return;
        }
        og og2 = (og)treePath.getLastPathComponent();
        switch (og2.getNodeType()) {
            case 16: {
                String string = JOptionPane.showInputDialog(this.eBJ, "Enter SpecialEffectName", "se_");
                if (string == null || string.trim().equals("")) {
                    return;
                }
                if (lut.sm(string)) {
                    dkh.c(5, "SFXMLSpecialEffectTreeView.AddNode", "actionPerformed() There already exists a specialeffect with the name='" + string + "'");
                    return;
                }
                String string2 = (String)JOptionPane.showInputDialog(this.eBJ, "Select EffectClassType", "Add Node", 3, null, fpd.a(this.eBJ), fpd.a(this.eBJ)[0]);
                if (string2 == null) {
                    return;
                }
                if (!fpd.b(this.eBJ).containsKey(string2)) {
                    dkh.c(5, "SFXMLSpecialEffectTreeView.AddNode", "actionPerformed() EffectClass '" + string2 + "' has not been reflected.");
                    return;
                }
                og og3 = fpd.a(this.eBJ, string, string2);
                if (og3 == null) {
                    dkh.c(5, "SFXMLSpecialEffectTreeView.AddNode", "actionPerformed() NewEffectNode is null for EffectClass='" + string2 + "'");
                    return;
                }
                SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)og3.getValue();
                fpd.c(this.eBJ).put(sFSpecialEffect.getSpecialEffectType(), sFSpecialEffect);
                og2.add(og3);
                this.eBJ.imw.reload(og2);
                this.eBJ.dSS.getSelectionModel().setSelectionPath(treePath.pathByAddingChild(og3));
                this.eBJ.Wu.b(sFSpecialEffect, false);
                break;
            }
            case 19: {
                String string = (String)JOptionPane.showInputDialog(this.eBJ, "Select EffectClassType", "Add Node", 3, null, fpd.a(this.eBJ), fpd.a(this.eBJ)[0]);
                if (string == null) {
                    return;
                }
                int n2 = lut.getEffectClassType(string);
                if (n2 <= 0) {
                    dkh.c(5, "SFXMLSpecialEffectTreeView.AddNode", "actionPerformed() EffectClassName '" + string + "' is invalid.");
                    return;
                }
                SFSpecialEffect sFSpecialEffect = fpd.d(this.eBJ).createSpecialEffect(n2);
                og og4 = fpd.a(this.eBJ, sFSpecialEffect, true);
                if (og4 == null) {
                    dkh.c(5, "SFXMLSpecialEffectTreeView.AddNode", "actionPerformed() NewEffectNode is null for EffectClass='" + string + "'");
                    return;
                }
                SFSpecialEffect sFSpecialEffect2 = (SFSpecialEffect)og2.getValue();
                jsp jsp2 = sFSpecialEffect2.getContainerManager();
                if (jsp2 == null) {
                    jsp2 = new jsp();
                    sFSpecialEffect2.setContainerManager(jsp2);
                }
                sFSpecialEffect.setEffectInstanceID(jsp2.bUj());
                sFSpecialEffect.setDefaultValues();
                jsp2.e(sFSpecialEffect);
                og2.add(og4);
                this.eBJ.imw.reload(og2);
                this.eBJ.dSS.getSelectionModel().setSelectionPath(treePath.pathByAddingChild(og4));
                this.eBJ.Wu.b(sFSpecialEffect, true);
                break;
            }
            default: {
                return;
            }
        }
    }
}

