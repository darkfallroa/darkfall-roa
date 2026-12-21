// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JSlider;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class gaa
implements ChangeListener {
    final /* synthetic */ irk hbE;

    gaa(irk irk2) {
        this.hbE = irk2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        JSlider jSlider = (JSlider)changeEvent.getSource();
        irk.a(this.hbE, irk.a(this.hbE).getValue());
    }
}

