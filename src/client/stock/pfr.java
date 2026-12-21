// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pfr
implements ChangeListener {
    final /* synthetic */ pev bzxt;

    pfr(pev pev2) {
        this.bzxt = pev2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        int n = this.bzxt.bzwa.getValue();
        float f = (float)n / 10.0f;
        this.bzxt.bzwb.setText(String.valueOf(f));
    }
}

