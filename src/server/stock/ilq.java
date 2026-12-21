// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ilq
implements ChangeListener {
    final /* synthetic */ hnn iVB;

    ilq(hnn hnn2) {
        this.iVB = hnn2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        hnn.e(this.iVB).gx(hnn.f(this.iVB).awL());
        if (hnn.f(this.iVB).awL()) {
            hnn.d(this.iVB).gs(false);
        }
        hnn.h(this.iVB).setEnabled(hnn.f(this.iVB).awL());
    }
}

