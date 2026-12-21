// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pct
implements ChangeListener {
    final /* synthetic */ pcr bzov;

    pct(pcr pcr2) {
        this.bzov = pcr2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        int n = this.bzov.bznb.getValue();
        float f = (float)n / 10.0f;
        this.bzov.bznc.setText(String.valueOf(f));
    }
}

