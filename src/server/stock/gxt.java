// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class gxt
implements ChangeListener {
    final /* synthetic */ dwq hMM;

    private gxt(dwq dwq2) {
        this.hMM = dwq2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        dwq.a(this.hMM, true);
    }

    /* synthetic */ gxt(dwq dwq2, so so2) {
        this(dwq2);
    }
}

