// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;

class drr
extends AbstractAction {
    final /* synthetic */ fpd eBJ;

    drr(fpd fpd2, String string) {
        this.eBJ = fpd2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.eBJ.dSS.getSelectionModel().getSelectionPath();
        if (treePath == null) {
            return;
        }
        int n2 = JOptionPane.showConfirmDialog(this.eBJ, "Do you really want to delete the node", "Deletion confirmation", 0);
        if (n2 == 1) {
            return;
        }
        og og2 = (og)treePath.getLastPathComponent();
        dkh.c(0, "SFXMLSpecialEffectTreeView.DeleteNode", "actionPerformed() Removing node '" + og2.getName() + "' and its descendants.");
        og og3 = (og)og2.getParent();
        switch (og2.getNodeType()) {
            case 19: {
                SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)og2.getValue();
                fpd.c(this.eBJ).remove(new Integer(sFSpecialEffect.getSpecialEffectType()));
                lut.I(sFSpecialEffect.getSpecialEffectName(), sFSpecialEffect.getSpecialEffectType());
                this.eBJ.Wu.b(null, false);
                break;
            }
            case 21: {
                SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)og3.getValue();
                jsp jsp2 = sFSpecialEffect.getContainerManager();
                if (jsp2 == null) {
                    dkh.c(5, "SFXMLSpecialEffectTreeView.DeleteNode", "actionPerformed() Effect '" + sFSpecialEffect.getSpecialEffectName() + "' has subeffect but no containermanager.");
                    return;
                }
                SFSpecialEffect sFSpecialEffect2 = (SFSpecialEffect)og2.getValue();
                jsp2.f(sFSpecialEffect2);
                if (jsp2.bUg() == null || jsp2.bUg().length == 0) {
                    sFSpecialEffect.setContainerManager(null);
                }
                this.eBJ.Wu.b(null, true);
                break;
            }
            default: {
                return;
            }
        }
        this.eBJ.imw.removeNodeFromParent(og2);
    }
}

