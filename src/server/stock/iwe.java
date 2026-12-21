// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;

class iwe
extends InternalFrameAdapter {
    final /* synthetic */ zv Lc;

    iwe(zv zv2) {
        this.Lc = zv2;
    }

    @Override
    public void internalFrameActivated(InternalFrameEvent internalFrameEvent) {
        if (zv.a(this.Lc) != null) {
            zv.a(this.Lc).invalidate();
            zv.b(this.Lc);
        }
    }
}

