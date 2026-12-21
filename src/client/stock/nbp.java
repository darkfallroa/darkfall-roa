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

class nbp
extends AbstractAction {
    final /* synthetic */ nbo bola;

    nbp(nbo nbo2, String string) {
        this.bola = nbo2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.bola.bolh.getSelectionModel().getSelectionPath();
        if (treePath == null || this.bola.aac((mys)treePath.getLastPathComponent())) {
            return;
        }
        mys mys2 = (mys)treePath.getLastPathComponent();
        switch (mys2.aca()) {
            case 16: {
                String string = JOptionPane.showInputDialog(this.bola, "Enter SpecialEffectName", "se_");
                if (string == null || string.trim().equals("")) {
                    return;
                }
                if (SFSpecialEffectConstants.arl(string)) {
                    nhv.aav(5, "SFXMLSpecialEffectTreeView.AddNode", "actionPerformed() There already exists a specialeffect with the name='" + string + "'");
                    return;
                }
                String string2 = (String)JOptionPane.showInputDialog(this.bola, "Select EffectClassType", "Add Node", 3, null, this.bola.yah, this.bola.yah[0]);
                if (string2 == null) {
                    return;
                }
                if (!this.bola.bitq.containsKey(string2)) {
                    nhv.aav(5, "SFXMLSpecialEffectTreeView.AddNode", "actionPerformed() EffectClass '" + string2 + "' has not been reflected.");
                    return;
                }
                mys mys3 = this.bola.acs(string, string2);
                if (mys3 == null) {
                    nhv.aav(5, "SFXMLSpecialEffectTreeView.AddNode", "actionPerformed() NewEffectNode is null for EffectClass='" + string2 + "'");
                    return;
                }
                SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)mys3.anl();
                this.bola.yii.put(sFSpecialEffect.getSpecialEffectType(), sFSpecialEffect);
                mys2.add(mys3);
                this.bola.boli.reload(mys2);
                this.bola.bolh.getSelectionModel().setSelectionPath(treePath.pathByAddingChild(mys3));
                this.bola.bnxs.aaa(sFSpecialEffect, false);
                break;
            }
            case 19: {
                String string = (String)JOptionPane.showInputDialog(this.bola, "Select EffectClassType", "Add Node", 3, null, this.bola.yah, this.bola.yah[0]);
                if (string == null) {
                    return;
                }
                int n = SFSpecialEffectConstants.getEffectClassType(string);
                if (n <= 0) {
                    nhv.aav(5, "SFXMLSpecialEffectTreeView.AddNode", "actionPerformed() EffectClassName '" + string + "' is invalid.");
                    return;
                }
                SFSpecialEffect sFSpecialEffect = this.bola.bitp.createSpecialEffect(n);
                mys mys4 = this.bola.aac(sFSpecialEffect, true);
                if (mys4 == null) {
                    nhv.aav(5, "SFXMLSpecialEffectTreeView.AddNode", "actionPerformed() NewEffectNode is null for EffectClass='" + string + "'");
                    return;
                }
                SFSpecialEffect sFSpecialEffect2 = (SFSpecialEffect)mys2.anl();
                dpo dpo2 = sFSpecialEffect2.getContainerManager();
                if (dpo2 == null) {
                    dpo2 = new dpo();
                    sFSpecialEffect2.setContainerManager(dpo2);
                }
                sFSpecialEffect.setEffectInstanceID(dpo2.jfo());
                sFSpecialEffect.setDefaultValues();
                dpo2.aac(sFSpecialEffect);
                mys2.add(mys4);
                this.bola.boli.reload(mys2);
                this.bola.bolh.getSelectionModel().setSelectionPath(treePath.pathByAddingChild(mys4));
                this.bola.bnxs.aaa(sFSpecialEffect, true);
                break;
            }
            default: {
                return;
            }
        }
    }
}

