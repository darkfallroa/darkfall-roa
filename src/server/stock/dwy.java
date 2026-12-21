// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class dwy
implements ChangeListener {
    final /* synthetic */ aiv nd;

    dwy(aiv aiv2) {
        this.nd = aiv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        aiv.e(this.nd, aiv.f(this.nd).getValue());
    }
}

