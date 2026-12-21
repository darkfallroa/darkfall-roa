// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JSlider;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class cbn
implements ChangeListener {
    final /* synthetic */ gtx dww;

    cbn(gtx gtx2) {
        this.dww = gtx2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        JSlider jSlider = (JSlider)changeEvent.getSource();
        gtx.a(this.dww, gtx.a(this.dww).getValue());
    }
}

