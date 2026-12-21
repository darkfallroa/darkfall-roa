// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;

class nbm
extends AbstractAction {
    final /* synthetic */ nbl bokr;

    nbm(nbl nbl2) {
        this.bokr = nbl2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = this.bokr.bokp.getText();
        if (string == null || string.trim().equals("")) {
            return;
        }
        if (SFSpecialEffectConstants.aap(this.bokr.bokl.getSpecialEffectType(), string)) {
            this.bokr.bnxs.rvc();
        }
    }
}

