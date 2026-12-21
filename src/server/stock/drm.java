// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.tree.TreePath;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;

class drm
extends AbstractAction {
    final /* synthetic */ fpd eBJ;

    drm(fpd fpd2, String string) {
        this.eBJ = fpd2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.eBJ.dSS.getSelectionModel().getSelectionPath();
        if (treePath == null || this.eBJ.c((og)treePath.getLastPathComponent())) {
            return;
        }
        SFSpecialEffect sFSpecialEffect = this.eBJ.Wu.aXj();
        if (sFSpecialEffect == null) {
            return;
        }
        og og2 = (og)treePath.getLastPathComponent();
        SFSpecialEffect sFSpecialEffect2 = sFSpecialEffect.createCopy();
        SFSpecialEffect sFSpecialEffect3 = (SFSpecialEffect)og2.getValue();
        jsp jsp2 = sFSpecialEffect3.getContainerManager();
        if (jsp2 == null) {
            jsp2 = new jsp();
            sFSpecialEffect3.setContainerManager(jsp2);
        }
        sFSpecialEffect2.setEffectInstanceID(jsp2.bUj());
        jsp2.e(sFSpecialEffect2);
        og og3 = fpd.a(this.eBJ, sFSpecialEffect2, true);
        og2.add(og3);
        this.eBJ.imw.reload(og2);
        this.eBJ.dSS.getSelectionModel().setSelectionPath(treePath.getParentPath().pathByAddingChild(og3));
        this.eBJ.Wu.b(sFSpecialEffect2, true);
    }
}

