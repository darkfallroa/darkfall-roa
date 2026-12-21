// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class jxd
implements ChangeListener {
    final /* synthetic */ dxt jTK;

    jxd(dxt dxt2) {
        this.jTK = dxt2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        dxt.b(this.jTK, dxt.b(this.jTK).getValue());
    }
}

