// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.tree.TreePath;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;

class nbq
extends AbstractAction {
    final /* synthetic */ nbo bolb;

    nbq(nbo nbo2, String string) {
        this.bolb = nbo2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.bolb.bolh.getSelectionModel().getSelectionPath();
        if (treePath == null || this.bolb.aac((mys)treePath.getLastPathComponent())) {
            return;
        }
        SFSpecialEffect sFSpecialEffect = this.bolb.bnxs.rux();
        if (sFSpecialEffect == null) {
            return;
        }
        mys mys2 = (mys)treePath.getLastPathComponent();
        SFSpecialEffect sFSpecialEffect2 = sFSpecialEffect.createCopy();
        SFSpecialEffect sFSpecialEffect3 = (SFSpecialEffect)mys2.anl();
        dpo dpo2 = sFSpecialEffect3.getContainerManager();
        if (dpo2 == null) {
            dpo2 = new dpo();
            sFSpecialEffect3.setContainerManager(dpo2);
        }
        sFSpecialEffect2.setEffectInstanceID(dpo2.jfo());
        dpo2.aac(sFSpecialEffect2);
        mys mys3 = this.bolb.aac(sFSpecialEffect2, true);
        mys2.add(mys3);
        this.bolb.boli.reload(mys2);
        this.bolb.bolh.getSelectionModel().setSelectionPath(treePath.getParentPath().pathByAddingChild(mys3));
        this.bolb.bnxs.aaa(sFSpecialEffect2, true);
    }
}

