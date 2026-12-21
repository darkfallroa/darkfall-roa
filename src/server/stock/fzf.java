// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

class fzf
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ewc gYQ;

    fzf(ewc ewc2) {
        this.gYQ = ewc2;
    }

    public final void q(SFMessageBase sFMessageBase) {
        if (!s && !ewc.g(this.gYQ)) {
            throw new AssertionError();
        }
        if (!s && sFMessageBase == null) {
            throw new AssertionError();
        }
        if (!s && sFMessageBase.alC() == null) {
            throw new AssertionError();
        }
        if (!s && sFMessageBase.cC() != null) {
            throw new AssertionError();
        }
        sFMessageBase.l(ewc.h(this.gYQ));
        ewc.i(this.gYQ).ac(sFMessageBase);
    }

    static {
        s = !ewc.class.desiredAssertionStatus();
    }
}

