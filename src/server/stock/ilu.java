// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ilu
implements ChangeListener {
    final /* synthetic */ hnn iVB;

    ilu(hnn hnn2) {
        this.iVB = hnn2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        hnn.b(this.iVB, hnn.b(this.iVB).getValue());
    }
}

