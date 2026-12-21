// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDirection1D;

class ldr
implements ndn {
    static final /* synthetic */ boolean bboj;
    final /* synthetic */ ldp bbok;

    ldr(ldp ldp2) {
        this.bbok = ldp2;
    }

    @Override
    public final boolean lwu() {
        if (!bboj && !this.bbok.Initialized) {
            throw new AssertionError();
        }
        this.bbok.aae(SFDirection1D.FORWARD);
        return true;
    }

    static {
        bboj = !ldp.class.desiredAssertionStatus();
    }
}

