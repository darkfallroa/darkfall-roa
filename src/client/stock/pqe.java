// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pqe
implements ChangeListener {
    final /* synthetic */ ppv cbbz;

    pqe(ppv ppv2) {
        this.cbbz = ppv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cbbz.bbs(this.cbbz.cbbf.getValue());
    }
}

