// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class hxt
implements ChangeListener {
    final /* synthetic */ axg iFd;

    hxt(axg axg2) {
        this.iFd = axg2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        axg.a(this.iFd, changeEvent);
    }
}

