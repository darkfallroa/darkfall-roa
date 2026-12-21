// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ofx
implements ChangeListener {
    final /* synthetic */ ofm bxbf;

    ofx(ofm ofm2) {
        this.bxbf = ofm2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bxbf.bxap.setLooping(this.bxbf.bwrd.isSelected());
    }
}

