// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

class hml
implements FocusListener {
    final /* synthetic */ jyb ejd;

    hml(jyb jyb2) {
        this.ejd = jyb2;
    }

    @Override
    public void focusGained(FocusEvent focusEvent) {
        this.ejd.jVc.remove(8192);
        this.ejd.repaint();
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
    }
}

