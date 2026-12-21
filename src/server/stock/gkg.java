// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.spenefett.SFApplicationWindow$WindowState;

class gkg
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ blq hqn;

    gkg(blq blq2) {
        this.hqn = blq2;
    }

    public final void a(loi loi2) {
        if (loi2.getErrorCode() != 0) {
            if (!s) {
                throw new AssertionError();
            }
            return;
        }
        if (!s && !loi2.l().equals(blq.j(this.hqn))) {
            throw new AssertionError();
        }
        SFApplicationWindow$WindowState sFApplicationWindow$WindowState = blq.c(this.hqn, loi2.getState());
        blq.a(this.hqn, sFApplicationWindow$WindowState);
    }

    static {
        s = !blq.class.desiredAssertionStatus();
    }
}

