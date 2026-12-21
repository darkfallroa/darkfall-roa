// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFDragDropServer$STATE;

class kxl
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ikl kOT;

    kxl(ikl ikl2) {
        this.kOT = ikl2;
    }

    @Override
    public final void w() {
        if (!s && ikl.a(this.kOT) == SFDragDropServer$STATE.IDLE) {
            throw new AssertionError();
        }
        this.kOT.acx();
    }

    static {
        s = !ikl.class.desiredAssertionStatus();
    }
}

