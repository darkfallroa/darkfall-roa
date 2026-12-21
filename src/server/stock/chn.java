// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class chn
implements ActionListener {
    final /* synthetic */ bwq dEv;

    chn(bwq bwq2) {
        this.dEv = bwq2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.dEv.setVisible(false);
    }
}

