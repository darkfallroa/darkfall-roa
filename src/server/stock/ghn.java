// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ghn
implements ChangeListener {
    final /* synthetic */ bnn aCG;

    ghn(bnn bnn2) {
        this.aCG = bnn2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        if (bnn.p(this.aCG).getSelectedIndex() == 0) {
            bnn.q(this.aCG).setSelected(true);
            bnn.r(this.aCG).setEnabled(true);
            bnn.s(this.aCG).setEnabled(true);
        } else if (bnn.p(this.aCG).getSelectedIndex() == 1) {
            bnn.t(this.aCG).setSelected(true);
            bnn.r(this.aCG).setEnabled(false);
            bnn.s(this.aCG).setEnabled(false);
        } else if (bnn.p(this.aCG).getSelectedIndex() == 2) {
            bnn.t(this.aCG).setSelected(true);
            bnn.r(this.aCG).setEnabled(false);
            bnn.s(this.aCG).setEnabled(false);
        }
        bnn.i(this.aCG);
        if (bnn.p(this.aCG).getSelectedIndex() == 2) {
            bnn.a(this.aCG, true);
            bnn.u(this.aCG);
        } else {
            bnn.a(this.aCG, false);
        }
    }
}

