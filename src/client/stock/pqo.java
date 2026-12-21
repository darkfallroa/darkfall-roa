// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pqo
implements ChangeListener {
    final /* synthetic */ ppv cbcj;

    pqo(ppv ppv2) {
        this.cbcj = ppv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cbcj.bbz(this.cbcj.cbah.getValue());
    }
}

