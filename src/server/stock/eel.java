// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class eel
implements ActionListener {
    final /* synthetic */ dpp eHo;

    eel(dpp dpp2) {
        this.eHo = dpp2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        dpp.f(this.eHo, actionEvent);
    }
}

