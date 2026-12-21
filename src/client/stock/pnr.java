// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JSlider;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pnr
implements ChangeListener {
    final /* synthetic */ pnq cauc;

    pnr(pnq pnq2) {
        this.cauc = pnq2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        JSlider jSlider = (JSlider)changeEvent.getSource();
        this.cauc.bam(this.cauc.catv.cod());
    }
}

