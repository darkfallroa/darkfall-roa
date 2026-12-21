// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.InternalFrameEvent;
import javax.swing.event.InternalFrameListener;

class otv
implements InternalFrameListener {
    final /* synthetic */ oto byry;

    otv(oto oto2) {
        this.byry = oto2;
    }

    @Override
    public void internalFrameActivated(InternalFrameEvent internalFrameEvent) {
        if (this.byry.byrq != null) {
            this.byry.trl();
        }
    }

    @Override
    public void internalFrameClosed(InternalFrameEvent internalFrameEvent) {
        oto.byrp = null;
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

