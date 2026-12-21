// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class lpg
implements ChangeListener {
    final /* synthetic */ ebg lpu;

    lpg(ebg ebg2) {
        this.lpu = ebg2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        ebg.b(this.lpu, ebg.b(this.lpu).getValue());
    }
}

