// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDirection1D;

class ldu
implements ndn {
    static final /* synthetic */ boolean bbop;
    final /* synthetic */ ldp bboq;

    ldu(ldp ldp2) {
        this.bboq = ldp2;
    }

    @Override
    public final boolean lwu() {
        if (!bbop && !this.bboq.Initialized) {
            throw new AssertionError();
        }
        this.bboq.aae(SFDirection1D.FORWARD);
        return true;
    }

    static {
        bbop = !ldp.class.desiredAssertionStatus();
    }
}

