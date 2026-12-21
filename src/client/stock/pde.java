// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pde
implements ChangeListener {
    final /* synthetic */ pcr bzpg;

    pde(pcr pcr2) {
        this.bzpg = pcr2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        int n = this.bzpg.bznz.getValue();
        float f = (float)n / 10.0f;
        this.bzpg.bzoa.setText(String.valueOf(f));
    }
}

