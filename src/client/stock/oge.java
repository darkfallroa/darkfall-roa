// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class oge
implements ChangeListener {
    final /* synthetic */ nyc bxca;
    final /* synthetic */ ogb bxcb;

    oge(ogb ogb2, nyc nyc2) {
        this.bxcb = ogb2;
        this.bxca = nyc2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bxcb.bxap.bps(this.bxcb.bxbn.tfp());
        if (this.bxcb.bxbn.tfp()) {
            this.bxca.bqs(false);
        }
    }
}

