// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lkw
implements ndf {
    final /* synthetic */ lkv bdaj;

    lkw(lkv lkv2) {
        this.bdaj = lkv2;
    }

    public void aaa(fte fte2) {
        this.bdaj.aidy = fte2.aidy;
        this.bdaj.aidz = fte2.aidz;
        this.bdaj.aiea = fte2.aiea;
        if (this.bdaj.bdaa != null) {
            this.bdaj.bdaa.aac(this.bdaj.aidy, this.bdaj.aidz, this.bdaj.aiea);
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((fte)object);
    }
}

