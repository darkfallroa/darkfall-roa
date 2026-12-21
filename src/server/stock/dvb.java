// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class dvb
implements ActionListener {
    final /* synthetic */ dpp eHo;

    dvb(dpp dpp2) {
        this.eHo = dpp2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        dpp.c(this.eHo, actionEvent);
    }
}

