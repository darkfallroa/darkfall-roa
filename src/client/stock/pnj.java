// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pnj
implements ChangeListener {
    final /* synthetic */ pni catj;

    pnj(pni pni2) {
        this.catj = pni2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        this.catj.aam(changeEvent);
    }
}

