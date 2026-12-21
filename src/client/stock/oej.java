// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;

class oej
implements ActionListener {
    final /* synthetic */ oec bwxi;

    oej(oec oec2) {
        this.bwxi = oec2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        nhv.aav(0, this.getClass().getName(), "actionPerformed() : jaja");
        if (this.bwxi.bwwl != null) {
            this.bwxi.bwwl.dyx(SFSpecialEffectConstants.ago(((pbo)this.bwxi.bwws.getSelectedItem()).getName()));
        }
    }
}

