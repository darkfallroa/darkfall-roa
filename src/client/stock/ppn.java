// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ppn
implements ChangeListener {
    final /* synthetic */ ppf cayp;

    ppn(ppf ppf2) {
        this.cayp = ppf2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cayp.baw(this.cayp.caya.cod());
    }
}

