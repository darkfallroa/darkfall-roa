// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class llc
implements ndf {
    static final /* synthetic */ boolean bdaq;
    final /* synthetic */ lkv bdar;

    llc(lkv lkv2) {
        this.bdar = lkv2;
    }

    public final void aaa(lpw lpw2) {
        if (!bdaq && !this.bdar.Initialized) {
            throw new AssertionError();
        }
        if (!bdaq && lpw2 == null) {
            throw new AssertionError();
        }
        if (!bdaq && lpw2.qkt() != null) {
            throw new AssertionError();
        }
        lpw2.blk(this.bdar.bczm);
        this.bdar.bdad.aak(lpw2);
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((lpw)object);
    }

    static {
        bdaq = !lkv.class.desiredAssertionStatus();
    }
}

