// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;

class drq
extends AbstractAction {
    final /* synthetic */ fpd eBJ;

    drq(fpd fpd2, String string) {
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
            case 19: {
                String string = JOptionPane.showInputDialog(this.eBJ, "Enter SpecialEffectName", "se_");
                if (string == null || string.trim().equals("")) {
                    return;
                }
                int n2 = lut.sl(string);
                if (n2 <= 0) {
                    dkh.c(5, "SFXMLSpecialEffectTreeView.CreateNodeCopy", "actionPerformed() Unable to create mapping for the specialeffect.");
                    return;
                }
                SFSpecialEffect sFSpecialEffect = ((SFSpecialEffect)og2.getValue()).createCopy();
                sFSpecialEffect.setSpecialEffectType(n2);
                fpd.c(this.eBJ).put(sFSpecialEffect.getSpecialEffectType(), sFSpecialEffect);
                og og3 = fpd.a(this.eBJ, sFSpecialEffect, false);
                og og4 = (og)og2.getParent();
                og4.add(og3);
                this.eBJ.imw.reload(og4);
                this.eBJ.dSS.getSelectionModel().setSelectionPath(treePath.getParentPath().pathByAddingChild(og3));
                this.eBJ.Wu.b(sFSpecialEffect, false);
                break;
            }
            case 21: {
                SFSpecialEffect sFSpecialEffect = ((SFSpecialEffect)og2.getValue()).createCopy();
                og og5 = (og)og2.getParent();
                SFSpecialEffect sFSpecialEffect2 = (SFSpecialEffect)og5.getValue();
                jsp jsp2 = sFSpecialEffect2.getContainerManager();
                if (jsp2 == null) {
                    jsp2 = new jsp();
                    sFSpecialEffect2.setContainerManager(jsp2);
                }
                sFSpecialEffect.setEffectInstanceID(jsp2.bUj());
                jsp2.e(sFSpecialEffect);
                og og6 = fpd.a(this.eBJ, sFSpecialEffect, true);
                og5.add(og6);
                this.eBJ.imw.reload(og5);
                this.eBJ.dSS.getSelectionModel().setSelectionPath(treePath.getParentPath().pathByAddingChild(og6));
                this.eBJ.Wu.b(sFSpecialEffect, true);
                break;
            }
            default: {
                return;
            }
        }
    }
}

