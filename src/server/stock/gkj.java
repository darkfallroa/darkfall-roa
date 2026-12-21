// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.spenefett.SFApplicationWindow$WindowState;
import spenefett.util.SFRectangle;

class gkj
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ blq hqn;

    gkj(blq blq2) {
        this.hqn = blq2;
    }

    public final void a(jpm jpm2) {
        SFRectangle sFRectangle;
        if (!s && blq.f(this.hqn) == null) {
            throw new AssertionError();
        }
        if (!s && !jpm2.l().equals(blq.j(this.hqn))) {
            throw new AssertionError();
        }
        if (jpm2.getErrorCode() != 0) {
            if (!s) {
                throw new AssertionError();
            }
            return;
        }
        boolean bl2 = false;
        if (blq.f(this.hqn) != SFApplicationWindow$WindowState.MINIMIZED) {
            sFRectangle = new SFRectangle(jpm2.brf(), jpm2.brg(), jpm2.Ze(), jpm2.Zf());
            blq.g(this.hqn).copyFrom(sFRectangle);
            bl2 = true;
        }
        if (blq.f(this.hqn) != SFApplicationWindow$WindowState.MINIMIZED) {
            sFRectangle = new SFRectangle(jpm2.brj(), jpm2.brk(), jpm2.brl(), jpm2.bri());
            blq.h(this.hqn).copyFrom(sFRectangle);
            bl2 = true;
        }
        if (bl2) {
            blq.i(this.hqn);
        }
    }

    static {
        s = !blq.class.desiredAssertionStatus();
    }
}

