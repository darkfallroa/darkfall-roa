// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ghd
implements ChangeListener {
    final /* synthetic */ bnn aCG;

    ghd(bnn bnn2) {
        this.aCG = bnn2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        bnn.i(this.aCG);
    }
}

