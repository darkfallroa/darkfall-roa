// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pcv
implements ChangeListener {
    final /* synthetic */ pcr bzox;

    pcv(pcr pcr2) {
        this.bzox = pcr2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        int n = this.bzox.bznf.getValue();
        this.bzox.bzng.setText(String.valueOf(n));
    }
}

