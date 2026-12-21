// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class odj
implements ActionListener {
    final /* synthetic */ ocs bwvd;

    odj(ocs ocs2) {
        this.bwvd = ocs2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        nhv.aav(0, this.getClass().getSimpleName(), "playStateButton_ActionPerformed() : Sending AnimationStartMessage!");
        enh enh2 = (enh)this.bwvd.bwdk.aac(7425);
        enh2.bfa(this.bwvd.bwsw.getGUID());
        enh2.aal(net.bowf);
        enh2.pou = 65539;
        this.bwvd.bwdk.aaa(enh2);
    }
}

