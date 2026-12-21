// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

class duz
extends FocusAdapter {
    final /* synthetic */ dpp eHo;

    duz(dpp dpp2) {
        this.eHo = dpp2;
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        dpp.a(this.eHo, focusEvent);
    }
}

