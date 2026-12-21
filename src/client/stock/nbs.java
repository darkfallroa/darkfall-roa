// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;

class nbs
extends AbstractAction {
    final /* synthetic */ nbo bold;

    nbs(nbo nbo2, String string) {
        this.bold = nbo2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.bold.bolh.getSelectionModel().getSelectionPath();
        if (treePath == null) {
            return;
        }
        int n = JOptionPane.showConfirmDialog(this.bold, "Do you really want to delete the node", "Deletion confirmation", 0);
        if (n == 1) {
            return;
        }
        mys mys2 = (mys)treePath.getLastPathComponent();
        nhv.aav(0, "SFXMLSpecialEffectTreeView.DeleteNode", "actionPerformed() Removing node '" + mys2.getName() + "' and its descendants.");
        mys mys3 = (mys)mys2.getParent();
        switch (mys2.aca()) {
            case 19: {
                SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)mys2.anl();
                this.bold.yii.remove(new Integer(sFSpecialEffect.getSpecialEffectType()));
                SFSpecialEffectConstants.aan(sFSpecialEffect.getSpecialEffectName(), sFSpecialEffect.getSpecialEffectType());
                this.bold.bnxs.aaa(null, false);
                break;
            }
            case 21: {
                SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)mys3.anl();
                dpo dpo2 = sFSpecialEffect.getContainerManager();
                if (dpo2 == null) {
                    nhv.aav(5, "SFXMLSpecialEffectTreeView.DeleteNode", "actionPerformed() Effect '" + sFSpecialEffect.getSpecialEffectName() + "' has subeffect but no containermanager.");
                    return;
                }
                SFSpecialEffect sFSpecialEffect2 = (SFSpecialEffect)mys2.anl();
                dpo2.aad(sFSpecialEffect2);
                if (dpo2.jfl() == null || dpo2.jfl().length == 0) {
                    sFSpecialEffect.setContainerManager(null);
                }
                this.bold.bnxs.aaa(null, true);
                break;
            }
            default: {
                return;
            }
        }
        this.bold.boli.removeNodeFromParent(mys2);
    }
}

