// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pqv
implements ChangeListener {
    final /* synthetic */ ppv cbcq;

    pqv(ppv ppv2) {
        this.cbcq = ppv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cbcq.bbk(this.cbcq.cbap.getValue());
    }
}

