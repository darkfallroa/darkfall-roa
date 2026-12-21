// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JSlider;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pnz
implements ChangeListener {
    final /* synthetic */ pny cauu;

    pnz(pny pny2) {
        this.cauu = pny2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        JSlider jSlider = (JSlider)changeEvent.getSource();
        if (!jSlider.getValueIsAdjusting()) {
            this.cauu.bao(this.cauu.cauq.cod());
        }
    }
}

