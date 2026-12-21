// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ocp
implements ChangeListener {
    final /* synthetic */ int bwse;
    final /* synthetic */ ocn bwsf;

    ocp(ocn ocn2, int n) {
        this.bwsf = ocn2;
        this.bwse = n;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bwsf.aki(this.bwsf.bwrq[this.bwse].getValue(), this.bwse);
    }
}

