// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFDragDropServer$STATE;

class kxk
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ikl kOT;

    kxk(ikl ikl2) {
        this.kOT = ikl2;
    }

    @Override
    public final void w() {
        if (ikl.a(this.kOT) == SFDragDropServer$STATE.IDLE) {
            return;
        }
        if (ikl.b(this.kOT) != null && !ikl.b(this.kOT).isInitialized()) {
            ikl.c(this.kOT);
            if (!s && ikl.b(this.kOT) != null && !ikl.b(this.kOT).isInitialized()) {
                throw new AssertionError();
            }
        }
    }

    static {
        s = !ikl.class.desiredAssertionStatus();
    }
}

