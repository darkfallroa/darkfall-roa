// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.InternalFrameEvent;
import javax.swing.event.InternalFrameListener;
import spenefett.worldbuilder.SFWorldbuilderGlobals$WorldbuilderModes;

class epv
implements InternalFrameListener {
    final /* synthetic */ fup JZ;

    epv(fup fup2) {
        this.JZ = fup2;
    }

    @Override
    public void internalFrameActivated(InternalFrameEvent internalFrameEvent) {
    }

    @Override
    public void internalFrameClosed(InternalFrameEvent internalFrameEvent) {
        fup.e(null);
        act.agq = SFWorldbuilderGlobals$WorldbuilderModes.CAMERA_CONTROL;
    }

    @Override
    public void internalFrameClosing(InternalFrameEvent internalFrameEvent) {
        fup.f(this.JZ).setValue(1);
        fup.b(this.JZ);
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

