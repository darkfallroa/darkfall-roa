// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ogh
implements ChangeListener {
    final /* synthetic */ ogb bxcg;

    ogh(ogb ogb2) {
        this.bxcg = ogb2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bxcg.bxap.ayp(this.bxcg.bxbx.cod());
    }
}

