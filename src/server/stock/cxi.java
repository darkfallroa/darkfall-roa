// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JSlider;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class cxi
implements ChangeListener {
    final /* synthetic */ bgb efY;

    cxi(bgb bgb2) {
        this.efY = bgb2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        JSlider jSlider = (JSlider)changeEvent.getSource();
        if (!jSlider.getValueIsAdjusting()) {
            bgb.a(this.efY, bgb.a(this.efY).getValue());
        }
    }
}

