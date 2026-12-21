// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pqc
implements ChangeListener {
    final /* synthetic */ ppv cbbx;

    pqc(ppv ppv2) {
        this.cbbx = ppv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cbbx.bbq(this.cbbx.cbbb.getValue());
    }
}

