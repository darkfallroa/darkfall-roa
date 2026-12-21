// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ppz
implements ChangeListener {
    final /* synthetic */ ppv cbbu;

    ppz(ppv ppv2) {
        this.cbbu = ppv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cbbu.bbn(this.cbbu.cbav.getValue());
    }
}

