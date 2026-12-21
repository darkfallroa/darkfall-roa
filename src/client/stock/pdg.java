// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pdg
implements ChangeListener {
    final /* synthetic */ pcr bzpi;

    pdg(pcr pcr2) {
        this.bzpi = pcr2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        int n = this.bzpi.bznv.getValue();
        float f = (float)n / 10.0f;
        this.bzpi.bznw.setText(String.valueOf(f));
    }
}

