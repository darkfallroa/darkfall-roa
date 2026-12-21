// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDirection1D;

class kdj
implements ndn {
    static final /* synthetic */ boolean axsd;
    final /* synthetic */ kdf axse;

    kdj(kdf kdf2) {
        this.axse = kdf2;
    }

    @Override
    public final boolean lwu() {
        if (!axsd && !this.axse.Initialized) {
            throw new AssertionError();
        }
        this.axse.aaa(SFDirection1D.FORWARD);
        return true;
    }

    static {
        axsd = !kdf.class.desiredAssertionStatus();
    }
}

