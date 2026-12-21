// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pid
implements ChangeListener {
    final /* synthetic */ pia cafs;

    pid(pia pia2) {
        this.cafs = pia2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cafs.bak(this.cafs.cafo.cod());
    }
}

