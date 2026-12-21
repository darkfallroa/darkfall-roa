// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JSlider;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class hqj
implements ChangeListener {
    final /* synthetic */ jfw QI;

    hqj(jfw jfw2) {
        this.QI = jfw2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        JSlider jSlider = (JSlider)changeEvent.getSource();
        if (!jSlider.getValueIsAdjusting()) {
            jfw.a(this.QI, jfw.a(this.QI).getValue());
        }
    }
}

