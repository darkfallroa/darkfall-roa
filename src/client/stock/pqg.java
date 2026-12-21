// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pqg
implements ChangeListener {
    final /* synthetic */ ppv cbcb;

    pqg(ppv ppv2) {
        this.cbcb = ppv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cbcb.bbu(this.cbcb.cbbj.getValue());
    }
}

