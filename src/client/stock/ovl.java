// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ovl
implements ChangeListener {
    final /* synthetic */ ovg bywf;

    ovl(ovg ovg2) {
        this.bywf = ovg2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        this.bywf.tse();
    }
}

