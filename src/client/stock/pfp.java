// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pfp
implements ChangeListener {
    final /* synthetic */ pev bzxr;

    pfp(pev pev2) {
        this.bzxr = pev2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        int n = this.bzxr.bzvw.getValue();
        float f = (float)n / 10.0f;
        this.bzxr.bzvx.setText(String.valueOf(f));
    }
}

