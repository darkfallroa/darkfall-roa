// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ofw
implements ChangeListener {
    final /* synthetic */ ofm bxbe;

    ofw(ofm ofm2) {
        this.bxbe = ofm2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        if (!this.bxbe.bxaj.tgk()) {
            this.bxbe.bxap.ari(this.bxbe.bxaj.cod());
        }
    }
}

