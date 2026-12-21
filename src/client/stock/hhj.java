// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hhj
implements ndf {
    static final /* synthetic */ boolean akxb;
    final /* synthetic */ hhd akxc;

    hhj(hhd hhd2) {
        this.akxc = hhd2;
    }

    public final void aab(nui nui2) {
        if (!akxb && !this.akxc.Initialized) {
            throw new AssertionError();
        }
        if (!akxb && nui2 == null) {
            throw new AssertionError();
        }
        if (!akxb && nui2.qkt() != null) {
            throw new AssertionError();
        }
        nui2.blk(this.akxc.akvp);
        this.akxc.aaa(nui2);
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aab((nui)object);
    }

    static {
        akxb = !hhd.class.desiredAssertionStatus();
    }
}

