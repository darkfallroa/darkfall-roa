// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pqq
implements ChangeListener {
    final /* synthetic */ ppv cbcl;

    pqq(ppv ppv2) {
        this.cbcl = ppv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cbcl.bbg(this.cbcl.cazx.getValue());
    }
}

