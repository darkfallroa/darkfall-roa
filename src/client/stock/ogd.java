// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ogd
implements ChangeListener {
    final /* synthetic */ ogb bxbz;

    ogd(ogb ogb2) {
        this.bxbz = ogb2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bxbz.bxap.setLooping(this.bxbz.bxbo.tfp());
    }
}

