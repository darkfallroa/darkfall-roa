// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pqu
implements ChangeListener {
    final /* synthetic */ ppv cbcp;

    pqu(ppv ppv2) {
        this.cbcp = ppv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cbcp.bbj(this.cbcp.cban.getValue());
    }
}

