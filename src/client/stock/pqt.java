// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pqt
implements ChangeListener {
    final /* synthetic */ ppv cbco;

    pqt(ppv ppv2) {
        this.cbco = ppv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cbco.bbi(this.cbco.cbal.getValue());
    }
}

