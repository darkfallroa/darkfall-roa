// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.InternalFrameEvent;
import javax.swing.event.InternalFrameListener;

class hav
implements InternalFrameListener {
    final /* synthetic */ ims hQX;

    hav(ims ims2) {
        this.hQX = ims2;
    }

    @Override
    public void internalFrameActivated(InternalFrameEvent internalFrameEvent) {
        if (ims.b(this.hQX) != null) {
            this.hQX.bGu();
        }
    }

    @Override
    public void internalFrameClosed(InternalFrameEvent internalFrameEvent) {
        ims.iXQ = null;
    }

    @Override
    public void internalFrameClosing(InternalFrameEvent internalFrameEvent) {
    }

    @Override
    public void internalFrameDeactivated(InternalFrameEvent internalFrameEvent) {
    }

    @Override
    public void internalFrameDeiconified(InternalFrameEvent internalFrameEvent) {
    }

    @Override
    public void internalFrameIconified(InternalFrameEvent internalFrameEvent) {
    }

    @Override
    public void internalFrameOpened(InternalFrameEvent internalFrameEvent) {
    }
}

