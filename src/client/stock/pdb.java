// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pdb
implements ChangeListener {
    final /* synthetic */ pcr bzpd;

    pdb(pcr pcr2) {
        this.bzpd = pcr2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        int n = this.bzpd.bznr.getValue();
        float f = (float)n / 10.0f;
        this.bzpd.bzns.setText(String.valueOf(f));
    }
}

