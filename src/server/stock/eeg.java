// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class eeg
extends MouseAdapter {
    final /* synthetic */ dpp eHo;

    eeg(dpp dpp2) {
        this.eHo = dpp2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        dpp.a(this.eHo, mouseEvent);
    }
}

