// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ctm
implements ChangeListener {
    final /* synthetic */ dwq dZM;
    final /* synthetic */ jyc dZd;

    ctm(jyc jyc2, dwq dwq2) {
        this.dZd = jyc2;
        this.dZM = dwq2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        jyc.b(this.dZd).t(jyc.d(this.dZd).awL());
        if (jyc.d(this.dZd).awL()) {
            this.dZM.gs(false);
        }
    }
}

