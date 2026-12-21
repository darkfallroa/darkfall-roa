// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kst
implements ndk {
    final /* synthetic */ int baai;
    final /* synthetic */ int baaj;
    final /* synthetic */ krv baak;

    kst(krv krv2, int n, int n2) {
        this.baak = krv2;
        this.baai = n;
        this.baaj = n2;
    }

    @Override
    public void observeEvent() {
        this.baak.aac("create", null, this.baai, this.baaj);
    }
}

