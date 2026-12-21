// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

class brm
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ hla cLx;

    brm(hla hla2) {
        this.cLx = hla2;
    }

    public final void q(SFMessageBase sFMessageBase) {
        if (!s && !hla.b(this.cLx)) {
            throw new AssertionError();
        }
        if (!s && sFMessageBase == null) {
            throw new AssertionError();
        }
        if (!s && sFMessageBase.alC() == null) {
            throw new AssertionError();
        }
        if (sFMessageBase.cC() == null) {
            sFMessageBase.l(hla.a(this.cLx));
        }
        if (!s && sFMessageBase.cC() != hla.a(this.cLx)) {
            throw new AssertionError();
        }
        if (sFMessageBase.caF() == 11520) {
            hla.a(this.cLx, (jjp)sFMessageBase);
        } else {
            hla.a(this.cLx, sFMessageBase);
        }
    }

    static {
        s = !hla.class.desiredAssertionStatus();
    }
}

