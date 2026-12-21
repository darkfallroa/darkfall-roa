// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class cjn
implements ChangeListener {
    final /* synthetic */ hhk dGN;

    cjn(hhk hhk2) {
        this.dGN = hhk2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        hhk.bpT().setText(String.valueOf(hhk.bpS().getValue()));
    }
}

