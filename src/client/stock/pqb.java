// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pqb
implements ChangeListener {
    final /* synthetic */ ppv cbbw;

    pqb(ppv ppv2) {
        this.cbbw = ppv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cbbw.bbp(this.cbbw.cbaz.getValue());
    }
}

