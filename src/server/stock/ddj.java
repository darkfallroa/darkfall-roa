// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ddj
implements ChangeListener {
    final /* synthetic */ ghw eoI;

    ddj(ghw ghw2) {
        this.eoI = ghw2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        if (!ghw.a(this.eoI).getValueIsAdjusting()) {
            ghw.b(this.eoI).B(ghw.a(this.eoI).getValue());
        }
    }
}

