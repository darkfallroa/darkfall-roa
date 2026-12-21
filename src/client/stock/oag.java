// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

class oag
implements FocusListener {
    final /* synthetic */ oac bwmo;

    oag(oac oac2) {
        this.bwmo = oac2;
    }

    @Override
    public void focusGained(FocusEvent focusEvent) {
        this.bwmo.bwmg.remove(8192);
        this.bwmo.repaint();
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
    }
}

