// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ovn
implements ChangeListener {
    final /* synthetic */ ovg bywh;

    ovn(ovg ovg2) {
        this.bywh = ovg2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        this.bywh.tse();
    }
}

