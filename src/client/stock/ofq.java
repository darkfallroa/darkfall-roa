// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ofq
implements ChangeListener {
    final /* synthetic */ ofm bxay;

    ofq(ofm ofm2) {
        this.bxay = ofm2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        if (!this.bxay.bxam.tgk()) {
            this.bxay.bxap.ayp(this.bxay.bxam.cod());
        }
    }
}

