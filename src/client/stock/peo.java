// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

class peo
extends FocusAdapter {
    final /* synthetic */ ped bzum;

    peo(ped ped2) {
        this.bzum = ped2;
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        super.focusLost(focusEvent);
        try {
            this.bzum.bztg.setValue(Integer.parseInt(this.bzum.bzth.getText()));
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
    }
}

