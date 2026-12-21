// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ofz
implements ChangeListener {
    final /* synthetic */ ofm bxbh;

    ofz(ofm ofm2) {
        this.bxbh = ofm2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bxbh.bxap.bps(this.bxbh.bxag.isSelected());
        if (this.bxbh.bxag.isSelected()) {
            this.bxbh.bxah.setSelected(false);
        }
    }
}

