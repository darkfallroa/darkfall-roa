// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class knt
implements ChangeListener {
    final /* synthetic */ ghw eoI;

    knt(ghw ghw2) {
        this.eoI = ghw2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        ghw.b(this.eoI).v(ghw.g(this.eoI).isSelected());
        ghw.h(this.eoI).setEnabled(ghw.g(this.eoI).isSelected());
        if (ghw.g(this.eoI).isSelected()) {
            ghw.f(this.eoI).setSelected(true);
        }
    }
}

