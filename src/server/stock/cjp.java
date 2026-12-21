// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class cjp
implements ChangeListener {
    final /* synthetic */ hhk dGN;

    cjp(hhk hhk2) {
        this.dGN = hhk2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        hhk.bpQ().setText(String.valueOf(hhk.bpR().getValue()));
    }
}

