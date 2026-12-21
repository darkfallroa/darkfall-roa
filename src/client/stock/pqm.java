// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pqm
implements ChangeListener {
    final /* synthetic */ ppv cbch;

    pqm(ppv ppv2) {
        this.cbch = ppv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cbch.bbx(this.cbch.cbad.getValue());
    }
}

