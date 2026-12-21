// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JSlider;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class oco
implements ChangeListener {
    final /* synthetic */ ocn bwsd;

    oco(ocn ocn2) {
        this.bwsd = ocn2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        JSlider jSlider = (JSlider)changeEvent.getSource();
        if (!jSlider.getValueIsAdjusting()) {
            this.bwsd.azx(this.bwsd.bwrw.cod());
        }
    }
}

