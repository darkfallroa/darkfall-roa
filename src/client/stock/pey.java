// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pey
implements ChangeListener {
    final /* synthetic */ pev bzwz;

    pey(pev pev2) {
        this.bzwz = pev2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        int n = this.bzwz.bzwi.getValue();
        float f = (float)n / 10.0f;
        this.bzwz.bzwj.setText(String.valueOf(f));
    }
}

