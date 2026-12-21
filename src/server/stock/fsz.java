// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class fsz
implements ActionListener {
    final /* synthetic */ jah dB;

    fsz(jah jah2) {
        this.dB = jah2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        jah.b(this.dB, actionEvent.getActionCommand());
    }
}

