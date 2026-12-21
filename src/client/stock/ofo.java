// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ofo
implements ChangeListener {
    final /* synthetic */ ofm bxaw;

    ofo(ofm ofm2) {
        this.bxaw = ofm2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bxaw.bxap.bpt(this.bxaw.bxah.isSelected());
        if (this.bxaw.bxah.isSelected()) {
            this.bxaw.bxag.setSelected(false);
        }
    }
}

