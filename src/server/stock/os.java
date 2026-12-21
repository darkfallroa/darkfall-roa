// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

class os
implements FocusListener {
    final /* synthetic */ fup JZ;

    os(fup fup2) {
        this.JZ = fup2;
    }

    @Override
    public void focusGained(FocusEvent focusEvent) {
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        fup.b(fup.aWH());
    }
}

