// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

class pai
implements FocusListener {
    final /* synthetic */ ozk bzhk;

    pai(ozk ozk2) {
        this.bzhk = ozk2;
    }

    @Override
    public void focusGained(FocusEvent focusEvent) {
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        this.bzhk.aer(focusEvent.getSource());
    }
}

