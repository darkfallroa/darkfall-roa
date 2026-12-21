// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class qm
implements ChangeListener {
    final /* synthetic */ ayl Lp;

    qm(ayl ayl2) {
        this.Lp = ayl2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        ayl.a(this.Lp, ayl.a(this.Lp).getValue());
    }
}

