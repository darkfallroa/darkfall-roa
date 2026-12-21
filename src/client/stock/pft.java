// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pft
implements ChangeListener {
    final /* synthetic */ pev bzxv;

    pft(pev pev2) {
        this.bzxv = pev2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        int n = this.bzxv.bzwe.getValue();
        float f = (float)n / 10.0f;
        this.bzxv.bzwf.setText(String.valueOf(f));
    }
}

