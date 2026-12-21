// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;

class prg
extends InternalFrameAdapter {
    final /* synthetic */ prf cbdn;

    prg(prf prf2) {
        this.cbdn = prf2;
    }

    @Override
    public void internalFrameClosing(InternalFrameEvent internalFrameEvent) {
        this.cbdn.bxfk = false;
    }
}

