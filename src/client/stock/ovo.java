// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ovo
implements ChangeListener {
    final /* synthetic */ ovg bywi;

    ovo(ovg ovg2) {
        this.bywi = ovg2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        this.bywi.tse();
    }
}

