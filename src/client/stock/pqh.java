// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pqh
implements ChangeListener {
    final /* synthetic */ ppv cbcc;

    pqh(ppv ppv2) {
        this.cbcc = ppv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cbcc.bbe(this.cbcc.cazt.getValue());
    }
}

