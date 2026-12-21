// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ogz
implements ChangeListener {
    final /* synthetic */ ogx bxdp;

    ogz(ogx ogx2) {
        this.bxdp = ogx2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bxdp.baa(this.bxdp.bxcw.cod());
    }
}

