// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.InternalFrameEvent;
import javax.swing.event.InternalFrameListener;
import spenefett.worldbuilder.SFWorldbuilderGlobals;
import spenefett.worldbuilder.SFWorldbuilderGlobals$WorldbuilderModes;

class oup
implements InternalFrameListener {
    final /* synthetic */ ouh byts;

    oup(ouh ouh2) {
        this.byts = ouh2;
    }

    @Override
    public void internalFrameActivated(InternalFrameEvent internalFrameEvent) {
    }

    @Override
    public void internalFrameClosed(InternalFrameEvent internalFrameEvent) {
        ouh.bysu = null;
        SFWorldbuilderGlobals.bvwl = SFWorldbuilderGlobals$WorldbuilderModes.CAMERA_CONTROL;
    }

    @Override
    public void internalFrameClosing(InternalFrameEvent internalFrameEvent) {
        this.byts.byic.setValue(1);
        this.byts.tse();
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

