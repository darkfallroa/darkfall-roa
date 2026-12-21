// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class oha
implements ChangeListener {
    final /* synthetic */ ogx bxdq;

    oha(ogx ogx2) {
        this.bxdq = ogx2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bxdq.bac(this.bxdq.bxcx.cod());
    }
}

