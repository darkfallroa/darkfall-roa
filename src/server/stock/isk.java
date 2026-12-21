// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

class isk
implements FocusListener {
    final /* synthetic */ jah frd;
    final /* synthetic */ brj jfz;

    isk(brj brj2, jah jah2) {
        this.jfz = brj2;
        this.frd = jah2;
    }

    @Override
    public void focusGained(FocusEvent focusEvent) {
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        brj.a(this.jfz);
    }
}

