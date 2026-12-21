// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ogc
implements ChangeListener {
    final /* synthetic */ ogb bxby;

    ogc(ogb ogb2) {
        this.bxby = ogb2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bxby.bxap.ari(this.bxby.bxbq.cod());
    }
}

