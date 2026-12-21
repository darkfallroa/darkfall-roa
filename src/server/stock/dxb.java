// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class dxb
implements ChangeListener {
    final /* synthetic */ aiv nd;

    dxb(aiv aiv2) {
        this.nd = aiv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        aiv.g(this.nd, aiv.h(this.nd).getValue());
    }
}

