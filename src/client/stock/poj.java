// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JSlider;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class poj
implements ChangeListener {
    final /* synthetic */ poi cavy;

    poj(poi poi2) {
        this.cavy = poi2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        JSlider jSlider = (JSlider)changeEvent.getSource();
        if (!jSlider.getValueIsAdjusting()) {
            this.cavy.bas(this.cavy.cavs.cod());
        }
    }
}

