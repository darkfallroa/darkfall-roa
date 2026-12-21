// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ddf
implements ChangeListener {
    final /* synthetic */ ghw eoI;

    ddf(ghw ghw2) {
        this.eoI = ghw2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        ghw.b(this.eoI).setLooping(ghw.c(this.eoI).isSelected());
    }
}

