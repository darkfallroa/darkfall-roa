// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class lpi
implements ChangeListener {
    final /* synthetic */ ebg lpu;

    lpi(ebg ebg2) {
        this.lpu = ebg2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        ebg.a(this.lpu, ebg.a(this.lpu).getValue());
    }
}

