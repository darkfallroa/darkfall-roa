// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class cti
implements ChangeListener {
    final /* synthetic */ dwq dZM;
    final /* synthetic */ jyc dZd;

    cti(jyc jyc2, dwq dwq2) {
        this.dZd = jyc2;
        this.dZM = dwq2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        jyc.b(this.dZd).v(jyc.e(this.dZd).awL());
        jyc.f(this.dZd).setEnabled(jyc.e(this.dZd).awL());
        if (jyc.e(this.dZd).awL()) {
            this.dZM.gs(true);
        }
    }
}

