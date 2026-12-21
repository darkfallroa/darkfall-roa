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

class nbr
extends AbstractAction {
    final /* synthetic */ nbo bolc;

    nbr(nbo nbo2, String string) {
        this.bolc = nbo2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.bolc.bolh.getSelectionModel().getSelectionPath();
        if (treePath == null || this.bolc.aac((mys)treePath.getLastPathComponent())) {
            return;
        }
        mys mys2 = (mys)treePath.getLastPathComponent();
        switch (mys2.aca()) {
            case 19: {
                String string = JOptionPane.showInputDialog(this.bolc, "Enter SpecialEffectName", "se_");
                if (string == null || string.trim().equals("")) {
                    return;
                }
                int n = SFSpecialEffectConstants.ark(string);
                if (n <= 0) {
                    nhv.aav(5, "SFXMLSpecialEffectTreeView.CreateNodeCopy", "actionPerformed() Unable to create mapping for the specialeffect.");
                    return;
                }
                SFSpecialEffect sFSpecialEffect = ((SFSpecialEffect)mys2.anl()).createCopy();
                sFSpecialEffect.setSpecialEffectType(n);
                this.bolc.yii.put(sFSpecialEffect.getSpecialEffectType(), sFSpecialEffect);
                mys mys3 = this.bolc.aac(sFSpecialEffect, false);
                mys mys4 = (mys)mys2.getParent();
                mys4.add(mys3);
                this.bolc.boli.reload(mys4);
                this.bolc.bolh.getSelectionModel().setSelectionPath(treePath.getParentPath().pathByAddingChild(mys3));
                this.bolc.bnxs.aaa(sFSpecialEffect, false);
                break;
            }
            case 21: {
                SFSpecialEffect sFSpecialEffect = ((SFSpecialEffect)mys2.anl()).createCopy();
                mys mys5 = (mys)mys2.getParent();
                SFSpecialEffect sFSpecialEffect2 = (SFSpecialEffect)mys5.anl();
                dpo dpo2 = sFSpecialEffect2.getContainerManager();
                if (dpo2 == null) {
                    dpo2 = new dpo();
                    sFSpecialEffect2.setContainerManager(dpo2);
                }
                sFSpecialEffect.setEffectInstanceID(dpo2.jfo());
                dpo2.aac(sFSpecialEffect);
                mys mys6 = this.bolc.aac(sFSpecialEffect, true);
                mys5.add(mys6);
                this.bolc.boli.reload(mys5);
                this.bolc.bolh.getSelectionModel().setSelectionPath(treePath.getParentPath().pathByAddingChild(mys6));
                this.bolc.bnxs.aaa(sFSpecialEffect, true);
                break;
            }
            default: {
                return;
            }
        }
    }
}

