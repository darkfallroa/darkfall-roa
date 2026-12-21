// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pna
implements ChangeListener {
    final /* synthetic */ pmw casx;

    pna(pmw pmw2) {
        this.casx = pmw2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        this.casx.aak(changeEvent);
    }
}

