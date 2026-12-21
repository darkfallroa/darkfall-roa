// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pqs
implements ChangeListener {
    final /* synthetic */ ppv cbcn;

    pqs(ppv ppv2) {
        this.cbcn = ppv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cbcn.bbh(this.cbcn.cbaj.getValue());
    }
}

