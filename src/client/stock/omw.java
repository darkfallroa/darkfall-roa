// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class omw
implements ChangeListener {
    final /* synthetic */ oms bxqr;

    omw(oms oms2) {
        this.bxqr = oms2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        this.bxqr.bvcu.setDuration(this.bxqr.bwyb.getValue());
    }
}

