// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDirection1D;

class kdk
implements ndn {
    static final /* synthetic */ boolean axsf;
    final /* synthetic */ kdf axsg;

    kdk(kdf kdf2) {
        this.axsg = kdf2;
    }

    @Override
    public final boolean lwu() {
        if (!axsf && !this.axsg.Initialized) {
            throw new AssertionError();
        }
        this.axsg.aaa(SFDirection1D.BACKWARD);
        return true;
    }

    static {
        axsf = !kdf.class.desiredAssertionStatus();
    }
}

