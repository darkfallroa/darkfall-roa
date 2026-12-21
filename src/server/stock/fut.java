// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

class fut
implements FocusListener {
    final /* synthetic */ jah dB;

    fut(jah jah2) {
        this.dB = jah2;
    }

    @Override
    public void focusGained(FocusEvent focusEvent) {
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        jah.a(this.dB, focusEvent.getSource());
    }
}

