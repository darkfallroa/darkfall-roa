// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class eei
implements ActionListener {
    final /* synthetic */ dpp eHo;

    eei(dpp dpp2) {
        this.eHo = dpp2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        dpp.e(this.eHo, actionEvent);
    }
}

