// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class dde
implements ChangeListener {
    final /* synthetic */ ghw eoI;

    dde(ghw ghw2) {
        this.eoI = ghw2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        ghw.b(this.eoI).t(ghw.e(this.eoI).isSelected());
        if (ghw.e(this.eoI).isSelected()) {
            ghw.f(this.eoI).setSelected(false);
        }
    }
}

