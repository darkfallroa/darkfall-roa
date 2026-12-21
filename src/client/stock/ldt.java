// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDirection1D;

class ldt
implements ndn {
    static final /* synthetic */ boolean bbon;
    final /* synthetic */ ldp bboo;

    ldt(ldp ldp2) {
        this.bboo = ldp2;
    }

    @Override
    public final boolean lwu() {
        if (!bbon && !this.bboo.Initialized) {
            throw new AssertionError();
        }
        this.bboo.aae(SFDirection1D.BACKWARD);
        return true;
    }

    static {
        bbon = !ldp.class.desiredAssertionStatus();
    }
}

