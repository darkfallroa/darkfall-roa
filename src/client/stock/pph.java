// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pph
implements ChangeListener {
    final /* synthetic */ ppf cayj;

    pph(ppf ppf2) {
        this.cayj = ppf2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cayj.bbd(this.cayj.caye.cod());
    }
}

