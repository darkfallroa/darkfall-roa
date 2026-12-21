// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pew
implements ChangeListener {
    final /* synthetic */ pev bzwx;

    pew(pev pev2) {
        this.bzwx = pev2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        int n = this.bzwx.bzvj.getValue();
        float f = (float)n / 10.0f;
        this.bzwx.bzvk.setText(String.valueOf(f));
    }
}

