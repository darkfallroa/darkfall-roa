// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pqi
implements ChangeListener {
    final /* synthetic */ ppv cbcd;

    pqi(ppv ppv2) {
        this.cbcd = ppv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cbcd.bbv(this.cbcd.cbbl.getValue());
    }
}

