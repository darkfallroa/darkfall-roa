// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JSlider;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class hig
implements ChangeListener {
    final /* synthetic */ adu ibV;

    hig(adu adu2) {
        this.ibV = adu2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        JSlider jSlider = (JSlider)changeEvent.getSource();
        if (!jSlider.getValueIsAdjusting()) {
            adu.c(this.ibV, adu.c(this.ibV).getValue());
        }
    }
}

