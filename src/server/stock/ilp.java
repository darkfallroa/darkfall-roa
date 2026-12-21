// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ilp
implements ChangeListener {
    final /* synthetic */ hnn iVB;

    ilp(hnn hnn2) {
        this.iVB = hnn2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        hnn.e(this.iVB).gw(hnn.d(this.iVB).awL());
        if (hnn.d(this.iVB).awL()) {
            hnn.f(this.iVB).gs(false);
        }
        hnn.g(this.iVB).setEnabled(hnn.d(this.iVB).awL());
    }
}

