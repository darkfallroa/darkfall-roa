// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ofp
implements ChangeListener {
    final /* synthetic */ ofm bxax;

    ofp(ofm ofm2) {
        this.bxax = ofm2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bxax.bxap.bpu(this.bxax.bxal.isSelected());
        this.bxax.bxam.setEnabled(this.bxax.bxal.isSelected());
        if (this.bxax.bxal.isSelected()) {
            this.bxax.bxah.setSelected(true);
        }
    }
}

