// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pnc
implements ChangeListener {
    final /* synthetic */ pmw casz;

    pnc(pmw pmw2) {
        this.casz = pmw2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        this.casz.aal(changeEvent);
    }
}

