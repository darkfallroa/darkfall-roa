// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JSlider;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class fzw
implements ChangeListener {
    final /* synthetic */ irk hbE;

    fzw(irk irk2) {
        this.hbE = irk2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        JSlider jSlider = (JSlider)changeEvent.getSource();
        if (!jSlider.getValueIsAdjusting()) {
            irk.c(this.hbE, irk.e(this.hbE).getValue());
        }
    }
}

