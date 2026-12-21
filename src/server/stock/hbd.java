// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;

class hbd
extends InternalFrameAdapter {
    final /* synthetic */ ims hQX;

    hbd(ims ims2) {
        this.hQX = ims2;
    }

    @Override
    public void internalFrameActivated(InternalFrameEvent internalFrameEvent) {
        ibx.b(ims.b(this.hQX));
    }

    @Override
    public void internalFrameClosing(InternalFrameEvent internalFrameEvent) {
        this.hQX.bGx();
    }
}

