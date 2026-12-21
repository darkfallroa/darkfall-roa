// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;

class oad
extends InternalFrameAdapter {
    final /* synthetic */ oac bwml;

    oad(oac oac2) {
        this.bwml = oac2;
    }

    @Override
    public void internalFrameClosed(InternalFrameEvent internalFrameEvent) {
    }

    @Override
    public void internalFrameClosing(InternalFrameEvent internalFrameEvent) {
        if (this.bwml.bwlh != null) {
            this.bwml.bwlh.tgz();
        }
    }
}

