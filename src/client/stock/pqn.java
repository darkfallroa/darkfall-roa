// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pqn
implements ChangeListener {
    final /* synthetic */ ppv cbci;

    pqn(ppv ppv2) {
        this.cbci = ppv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cbci.bby(this.cbci.cbaf.getValue());
    }
}

