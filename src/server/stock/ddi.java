// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;

class ddi
extends InternalFrameAdapter {
    final /* synthetic */ ghw eoI;

    ddi(ghw ghw2) {
        this.eoI = ghw2;
    }

    @Override
    public void internalFrameClosing(InternalFrameEvent internalFrameEvent) {
        this.eoI.wV();
    }
}

