// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JSlider;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pog
implements ChangeListener {
    final /* synthetic */ poc cavp;

    pog(poc poc2) {
        this.cavp = poc2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        JSlider jSlider = (JSlider)changeEvent.getSource();
        if (!jSlider.getValueIsAdjusting()) {
            this.cavp.baq(this.cavp.cauz.cod());
        }
    }
}

