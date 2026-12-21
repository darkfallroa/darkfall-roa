// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ohc
implements ChangeListener {
    final /* synthetic */ ogx bxds;

    ohc(ogx ogx2) {
        this.bxds = ogx2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bxds.afri.bpz(this.bxds.bxda.tfp());
        if (this.bxds.bxda.tfp()) {
            this.bxds.bxcz.bqs(false);
        }
        this.bxds.bxdc.setEnabled(this.bxds.bxda.tfp());
    }
}

