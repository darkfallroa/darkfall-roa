// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pdr
implements ChangeListener {
    final /* synthetic */ pcr bzpv;

    pdr(pcr pcr2) {
        this.bzpv = pcr2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        int n = this.bzpv.bzmp.getValue();
        float f = (float)n / 10.0f;
        this.bzpv.bzmq.setText(String.valueOf(f));
    }
}

