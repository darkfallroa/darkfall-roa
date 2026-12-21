// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pcz
implements ChangeListener {
    final /* synthetic */ pcr bzpb;

    pcz(pcr pcr2) {
        this.bzpb = pcr2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        int n = this.bzpb.bznn.getValue();
        float f = (float)n / 10.0f;
        this.bzpb.bzno.setText(String.valueOf(f));
    }
}

