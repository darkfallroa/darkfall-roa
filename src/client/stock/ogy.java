// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ogy
implements ChangeListener {
    final /* synthetic */ ogx bxdo;

    ogy(ogx ogx2) {
        this.bxdo = ogx2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bxdo.bab(this.bxdo.bxcv.cod());
    }
}

