// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ovu
implements ChangeListener {
    final /* synthetic */ ovg bywo;

    ovu(ovg ovg2) {
        this.bywo = ovg2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        this.bywo.tse();
    }
}

