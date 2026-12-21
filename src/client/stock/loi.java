// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class loi
implements lmc {
    static final /* synthetic */ boolean bece;
    final /* synthetic */ loh becf;

    loi(loh loh2) {
        this.becf = loh2;
    }

    @Override
    public final void aaa(boolean bl, lml lml2, lmh lmh2) {
        if (!bece && lml2 == null) {
            throw new AssertionError();
        }
        if (!bece && lmh2 == null) {
            throw new AssertionError();
        }
        this.becf.becb.bdkm.aaa(bl, lml2, lmh2);
        this.becf.beca.btqb.aah(fsr.aaa(this.becf.beca.btqa, this.becf.bebz, bl, lml2));
    }

    @Override
    public final void aaa(boolean bl, lmk lmk2, lmg lmg2) {
        if (!bece && lmk2 == null) {
            throw new AssertionError();
        }
        if (!bece && lmg2 == null) {
            throw new AssertionError();
        }
        this.becf.becb.bdkm.aaa(bl, lmk2, lmg2);
        this.becf.beca.btqb.aah(fsr.aaa(this.becf.beca.btqa, this.becf.bebz, bl, lmk2));
    }

    static {
        bece = !loh.class.desiredAssertionStatus();
    }
}

