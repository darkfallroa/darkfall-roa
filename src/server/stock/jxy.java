// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

class jxy
implements FocusListener {
    final /* synthetic */ jah frd;
    final /* synthetic */ dab jUj;

    jxy(dab dab2, jah jah2) {
        this.jUj = dab2;
        this.frd = jah2;
    }

    @Override
    public void focusGained(FocusEvent focusEvent) {
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        dab.a(this.jUj);
    }
}

