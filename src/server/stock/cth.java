// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class cth
implements ChangeListener {
    final /* synthetic */ jyc dZd;

    cth(jyc jyc2) {
        this.dZd = jyc2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        jyc.b(this.dZd).G(jyc.f(this.dZd).getValue());
    }
}

