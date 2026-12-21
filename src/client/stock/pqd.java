// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pqd
implements ChangeListener {
    final /* synthetic */ ppv cbby;

    pqd(ppv ppv2) {
        this.cbby = ppv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cbby.bbr(this.cbby.cbbd.getValue());
    }
}

