// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;

class pvi
extends InternalFrameAdapter {
    final /* synthetic */ pvh cbqc;

    pvi(pvh pvh2) {
        this.cbqc = pvh2;
    }

    @Override
    public void internalFrameActivated(InternalFrameEvent internalFrameEvent) {
        if (this.cbqc.cbpy != null) {
            this.cbqc.cbpy.invalidate();
            this.cbqc.uce();
        }
    }
}

