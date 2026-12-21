// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ovp
implements ChangeListener {
    final /* synthetic */ ovg bywj;

    ovp(ovg ovg2) {
        this.bywj = ovg2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        this.bywj.ytt();
    }
}

