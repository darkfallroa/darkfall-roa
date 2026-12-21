// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.InternalFrameEvent;
import javax.swing.event.InternalFrameListener;
import spenefett.worldbuilder.SFWorldbuilderGlobals$WorldbuilderModes;

class ghq
implements InternalFrameListener {
    final /* synthetic */ bnn aCG;

    ghq(bnn bnn2) {
        this.aCG = bnn2;
    }

    @Override
    public void internalFrameActivated(InternalFrameEvent internalFrameEvent) {
    }

    @Override
    public void internalFrameClosed(InternalFrameEvent internalFrameEvent) {
        bnn.a(this.aCG, false);
        bnn.m(null);
        act.agq = SFWorldbuilderGlobals$WorldbuilderModes.CAMERA_CONTROL;
    }

    @Override
    public void internalFrameClosing(InternalFrameEvent internalFrameEvent) {
        bnn.n(this.aCG).setValue(1);
        bnn.o(this.aCG).setSelected(false);
        bnn.i(this.aCG);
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

