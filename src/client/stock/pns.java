// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JSlider;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pns
implements ChangeListener {
    final /* synthetic */ pnq caud;

    pns(pnq pnq2) {
        this.caud = pnq2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        JSlider jSlider = (JSlider)changeEvent.getSource();
        this.caud.ban(this.caud.catw.cod());
    }
}

