// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ctk
implements ChangeListener {
    final /* synthetic */ dwq dZM;
    final /* synthetic */ jyc dZd;

    ctk(jyc jyc2, dwq dwq2) {
        this.dZd = jyc2;
        this.dZM = dwq2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        jyc.b(this.dZd).u(this.dZM.awL());
        if (this.dZM.awL()) {
            jyc.d(this.dZd).gs(false);
        }
    }
}

