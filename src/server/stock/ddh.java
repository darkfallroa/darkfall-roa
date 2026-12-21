// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ddh
implements ChangeListener {
    final /* synthetic */ ghw eoI;

    ddh(ghw ghw2) {
        this.eoI = ghw2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        ghw.b(this.eoI).x(ghw.d(this.eoI).isSelected());
    }
}

