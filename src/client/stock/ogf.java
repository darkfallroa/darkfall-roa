// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ogf
implements ChangeListener {
    final /* synthetic */ nyc bxcc;
    final /* synthetic */ ogb bxcd;

    ogf(ogb ogb2, nyc nyc2) {
        this.bxcd = ogb2;
        this.bxcc = nyc2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bxcd.bxap.bpt(this.bxcc.tfp());
        if (this.bxcc.tfp()) {
            this.bxcd.bxbn.bqs(false);
        }
    }
}

