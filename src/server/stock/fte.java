// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class fte
implements ActionListener {
    final /* synthetic */ jah dB;

    fte(jah jah2) {
        this.dB = jah2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        dkh.c(5, this.getClass().getName(), "SFEffectDialog() :" + Runtime.getRuntime().freeMemory() / 0x100000L + " MB ");
        new agn().a(hsj.bvN(), hip.igT + jah.bNy());
        jah.j(this.dB).clear();
        jah.m(this.dB).updateUI();
        dkh.c(5, this.getClass().getName(), "SFEffectDialog() :" + Runtime.getRuntime().freeMemory() / 0x100000L + " MB ");
    }
}

