// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class knx
implements ChangeListener {
    final /* synthetic */ ghw eoI;

    knx(ghw ghw2) {
        this.eoI = ghw2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        if (!ghw.h(this.eoI).getValueIsAdjusting()) {
            ghw.b(this.eoI).G(ghw.h(this.eoI).getValue());
        }
    }
}

