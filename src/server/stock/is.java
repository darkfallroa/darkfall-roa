// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class is
implements ChangeListener {
    final /* synthetic */ aiv nd;

    is(aiv aiv2) {
        this.nd = aiv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        aiv.o(this.nd, aiv.p(this.nd).getValue());
    }
}

