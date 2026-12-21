// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDirection1D;

class lds
implements ndn {
    static final /* synthetic */ boolean bbol;
    final /* synthetic */ ldp bbom;

    lds(ldp ldp2) {
        this.bbom = ldp2;
    }

    @Override
    public final boolean lwu() {
        if (!bbol && !this.bbom.Initialized) {
            throw new AssertionError();
        }
        this.bbom.aae(SFDirection1D.BACKWARD);
        return true;
    }

    static {
        bbol = !ldp.class.desiredAssertionStatus();
    }
}

