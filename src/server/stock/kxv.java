// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

class kxv
extends FocusAdapter {
    final /* synthetic */ kea dEo;

    kxv(kea kea2) {
        this.dEo = kea2;
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        super.focusLost(focusEvent);
        try {
            kea.c(this.dEo).setValue(Integer.parseInt(kea.d(this.dEo).getText()));
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
    }
}

