// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hqt
implements lmh {
    static final /* synthetic */ boolean anyp;
    final /* synthetic */ hqr anyq;

    hqt(hqr hqr2) {
        this.anyq = hqr2;
    }

    @Override
    public final void aaa(lml lml2, boolean bl) {
        if (!anyp && lml2 != lll.bdcm) {
            throw new AssertionError();
        }
        if (bl) {
            this.anyq.mgz();
        }
    }

    static {
        anyp = !hqr.class.desiredAssertionStatus();
    }
}

