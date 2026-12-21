// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lmv
implements ndv {
    static final /* synthetic */ boolean bdlg;
    final /* synthetic */ lmt bdlh;

    lmv(lmt lmt2) {
        this.bdlh = lmt2;
    }

    @Override
    public final void aaa(boolean bl, ndf ndf2) {
        if (!bdlg && !bl) {
            throw new AssertionError();
        }
        if (!bdlg && ndf2 == null) {
            throw new AssertionError();
        }
        if (!bdlg && this.bdlh.bdkl != null) {
            throw new AssertionError();
        }
        this.bdlh.bdkl = ndf2;
    }

    static {
        bdlg = !lmt.class.desiredAssertionStatus();
    }
}

