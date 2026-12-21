// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class odk
implements ActionListener {
    final /* synthetic */ ocs bwve;

    odk(ocs ocs2) {
        this.bwve = ocs2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        nhv.aav(0, this.getClass().getSimpleName(), "playStateButton_ActionPerformed() : Sending AnimationStartMessage!");
        enh enh2 = (enh)this.bwve.bwdk.aac(7425);
        enh2.bfa(this.bwve.bwsw.getGUID());
        enh2.aal(net.bowf);
        enh2.pou = 65566;
        this.bwve.bwdk.aaa(enh2);
    }
}

