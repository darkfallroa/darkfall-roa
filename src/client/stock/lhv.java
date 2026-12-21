// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lhv
implements ndv {
    static final /* synthetic */ boolean bcbl;
    final /* synthetic */ lhs bcbm;

    lhv(lhs lhs2) {
        this.bcbm = lhs2;
    }

    @Override
    public final void aaa(boolean bl, ndf ndf2) {
        if (!bcbl && !this.bcbm.amkw) {
            throw new AssertionError();
        }
        if (!bcbl && ndf2 == null) {
            throw new AssertionError();
        }
        if (!bcbl && this.bcbm.bcbb != (bl ? null : ndf2)) {
            throw new AssertionError();
        }
        this.bcbm.bcbb = bl ? ndf2 : null;
    }

    static {
        bcbl = !lhs.class.desiredAssertionStatus();
    }
}

