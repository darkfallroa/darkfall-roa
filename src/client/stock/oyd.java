// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class oyd
implements ChangeListener {
    final /* synthetic */ oya bzbk;

    oyd(oya oya2) {
        this.bzbk = oya2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        this.bzbk.aai(changeEvent);
    }
}

