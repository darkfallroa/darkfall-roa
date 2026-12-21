// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class qg
implements ChangeListener {
    final /* synthetic */ ayl Lp;

    qg(ayl ayl2) {
        this.Lp = ayl2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        ayl.c(this.Lp, ayl.g(this.Lp).getValue());
    }
}

