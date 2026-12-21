// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;

class jyp
extends InternalFrameAdapter {
    final /* synthetic */ jyb ejd;

    jyp(jyb jyb2) {
        this.ejd = jyb2;
    }

    @Override
    public void internalFrameClosed(InternalFrameEvent internalFrameEvent) {
    }

    @Override
    public void internalFrameClosing(InternalFrameEvent internalFrameEvent) {
        if (this.ejd.jUK != null) {
            this.ejd.jUK.bEp();
        }
    }
}

