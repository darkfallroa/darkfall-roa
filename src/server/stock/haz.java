// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class haz
implements ChangeListener {
    final /* synthetic */ ims hQX;

    haz(ims ims2) {
        this.hQX = ims2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        ims.a(this.hQX);
    }
}

