// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

class nyp
extends ComponentAdapter {
    static final /* synthetic */ boolean bwgt;
    final /* synthetic */ nyo bwgu;

    nyp(nyo nyo2) {
        this.bwgu = nyo2;
    }

    @Override
    public void componentHidden(ComponentEvent componentEvent) {
        if (this.bwgu.bwgr != null) {
            this.bwgu.bwgr.awv = false;
            this.bwgu.bwgr = null;
        }
    }

    @Override
    public void componentShown(ComponentEvent componentEvent) {
        if (this.bwgu.bwgq) {
            if (!bwgt && this.bwgu.bwgr != null) {
                throw new AssertionError();
            }
            this.bwgu.bwgq = false;
            this.bwgu.tfu();
        }
    }

    static {
        bwgt = !nyo.class.desiredAssertionStatus();
    }
}

