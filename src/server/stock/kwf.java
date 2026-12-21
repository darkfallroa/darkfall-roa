// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

class kwf
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ hwv kMO;

    kwf(hwv hwv2) {
        this.kMO = hwv2;
    }

    public final void q(SFMessageBase sFMessageBase) {
        if (!s && !hwv.a(this.kMO)) {
            throw new AssertionError();
        }
        if (!s && sFMessageBase == null) {
            throw new AssertionError();
        }
        if (!s && sFMessageBase.alC() == null) {
            throw new AssertionError();
        }
        if (sFMessageBase.cC() == null) {
            if (!s) {
                throw new AssertionError();
            }
            sFMessageBase.l(hwv.b(this.kMO));
        }
        if (!s && sFMessageBase.cC() != hwv.c(this.kMO)) {
            throw new AssertionError();
        }
        this.kMO.a(sFMessageBase);
    }

    static {
        s = !hwv.class.desiredAssertionStatus();
    }
}

