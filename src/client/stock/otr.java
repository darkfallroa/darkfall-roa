// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class otr
implements ChangeListener {
    final /* synthetic */ oto byrv;

    otr(oto oto2) {
        this.byrv = oto2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        this.byrv.trn();
    }
}

