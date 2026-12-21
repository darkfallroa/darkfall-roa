// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ppy
implements ChangeListener {
    final /* synthetic */ ppv cbbt;

    ppy(ppv ppv2) {
        this.cbbt = ppv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cbbt.bbm(this.cbbt.cbat.getValue());
    }
}

