// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;

class ofv
extends InternalFrameAdapter {
    final /* synthetic */ ofm bxbd;

    ofv(ofm ofm2) {
        this.bxbd = ofm2;
    }

    @Override
    public void internalFrameClosing(InternalFrameEvent internalFrameEvent) {
        this.bxbd.mak();
    }
}

