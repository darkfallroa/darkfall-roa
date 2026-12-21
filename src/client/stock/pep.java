// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pep
implements ChangeListener {
    final /* synthetic */ ped bzun;

    pep(ped ped2) {
        this.bzun = ped2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bzun.aag(this.bzun.bztv.getColor());
    }
}

