// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JSlider;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class hid
implements ChangeListener {
    final /* synthetic */ adu ibV;

    hid(adu adu2) {
        this.ibV = adu2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        JSlider jSlider = (JSlider)changeEvent.getSource();
        if (!jSlider.getValueIsAdjusting()) {
            adu.a(this.ibV, adu.a(this.ibV).getValue());
        }
    }
}

