// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class jlg
implements ChangeListener {
    final /* synthetic */ agu jJI;

    jlg(agu agu2) {
        this.jJI = agu2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        agu.b(this.jJI).setDuration(agu.a(this.jJI).getValue());
    }
}

