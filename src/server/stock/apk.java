// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class apk
implements ChangeListener {
    final /* synthetic */ kfs aNL;

    apk(kfs kfs2) {
        this.aNL = kfs2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.aNL.nj(kfs.a(this.aNL).awL());
    }
}

