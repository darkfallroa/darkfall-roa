// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pcx
implements ChangeListener {
    final /* synthetic */ pcr bzoz;

    pcx(pcr pcr2) {
        this.bzoz = pcr2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        int n = this.bzoz.bznj.getValue();
        float f = (float)n / 10.0f;
        this.bzoz.bznk.setText(String.valueOf(f));
    }
}

