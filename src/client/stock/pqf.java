// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pqf
implements ChangeListener {
    final /* synthetic */ ppv cbca;

    pqf(ppv ppv2) {
        this.cbca = ppv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cbca.bbt(this.cbca.cbbh.getValue());
    }
}

