// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

class ioo
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ icj jaq;

    ioo(icj icj2) {
        this.jaq = icj2;
    }

    public final void q(SFMessageBase sFMessageBase) {
        if (!s && sFMessageBase == null) {
            throw new AssertionError();
        }
        if (!s && sFMessageBase.alC() == null) {
            throw new AssertionError();
        }
        sFMessageBase.l(bvd.cWW);
        icj.c(this.jaq).w(sFMessageBase);
    }

    static {
        s = !icj.class.desiredAssertionStatus();
    }
}

