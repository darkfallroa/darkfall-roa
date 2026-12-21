// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pfn
implements ChangeListener {
    final /* synthetic */ pev bzxp;

    pfn(pev pev2) {
        this.bzxp = pev2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        int n = this.bzxp.bzvs.getValue();
        float f = (float)n / 10.0f;
        this.bzxp.bzvt.setText(String.valueOf(f));
    }
}

