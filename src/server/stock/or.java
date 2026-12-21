// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class or
implements ChangeListener {
    final /* synthetic */ fup JZ;

    or(fup fup2) {
        this.JZ = fup2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        fup.b(this.JZ);
    }
}

