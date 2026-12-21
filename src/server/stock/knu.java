// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class knu
implements ChangeListener {
    final /* synthetic */ ghw eoI;

    knu(ghw ghw2) {
        this.eoI = ghw2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        ghw.b(this.eoI).u(ghw.f(this.eoI).isSelected());
        if (ghw.f(this.eoI).isSelected()) {
            ghw.e(this.eoI).setSelected(false);
        }
    }
}

