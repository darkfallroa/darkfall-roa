// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ltg
implements ChangeListener {
    final /* synthetic */ bcf lqI;

    ltg(bcf bcf2) {
        this.lqI = bcf2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        bcf.a(this.lqI, bcf.f(this.lqI).getValue());
    }
}

