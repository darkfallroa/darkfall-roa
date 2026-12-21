// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lmp
implements ndf {
    static final /* synthetic */ boolean bdkn;
    final /* synthetic */ lmo bdko;

    lmp(lmo lmo2) {
        this.bdko = lmo2;
    }

    public void aaa(lmw lmw2) {
        if (lmw2 instanceof lmy) {
            this.bdko.aaa((lmy)lmw2);
        } else if (lmw2 instanceof lmx) {
            this.bdko.aaa((lmx)lmw2);
        } else if (!bdkn) {
            throw new AssertionError();
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((lmw)object);
    }

    static {
        bdkn = !lmo.class.desiredAssertionStatus();
    }
}

