// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.spenefett.SFApplicationWindow$WindowState;
import spenefett.util.SFRectangle;

class lmo
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ blq hqn;

    lmo(blq blq2) {
        this.hqn = blq2;
    }

    public final void a(hjl hjl2) {
        Object object;
        if (!s && hjl2.getErrorCode() != 0) {
            throw new AssertionError();
        }
        boolean bl2 = false;
        int n2 = hjl2.bgU();
        if ((n2 & 0x20) != 0) {
            blq.a(this.hqn, hjl2.aiZ());
        }
        if ((n2 & 0x80) != 0) {
            blq.b(this.hqn, hjl2.getCursorType());
        }
        if ((n2 & 0x40) != 0) {
            blq.b(this.hqn, hjl2.ajb());
        }
        if ((n2 & 8) != 0) {
            blq.c(this.hqn, hjl2.brh());
        }
        if ((n2 & 1) != 0) {
            object = blq.c(this.hqn, hjl2.getState());
            blq.a(this.hqn, object);
        }
        if ((n2 & 0x10) != 0) {
            // empty if block
        }
        if ((n2 & 4) != 0) {
            object = new SFRectangle(hjl2.brf(), hjl2.brg(), hjl2.Ze(), hjl2.Zf());
            if (blq.f(this.hqn) != SFApplicationWindow$WindowState.MINIMIZED) {
                blq.g(this.hqn).copyFrom((SFRectangle)object);
                bl2 = true;
            }
        }
        if ((n2 & 2) != 0) {
            object = new SFRectangle(hjl2.brj(), hjl2.brk(), hjl2.brl(), hjl2.bri());
            if (blq.f(this.hqn) != SFApplicationWindow$WindowState.MINIMIZED) {
                blq.h(this.hqn).copyFrom((SFRectangle)object);
                bl2 = true;
            }
        }
        if (bl2) {
            blq.i(this.hqn);
        }
    }

    static {
        s = !blq.class.desiredAssertionStatus();
    }
}

