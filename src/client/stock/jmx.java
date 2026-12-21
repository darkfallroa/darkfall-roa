// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jmx
implements ndf {
    static final /* synthetic */ boolean auyf;
    final /* synthetic */ jmv auyg;

    jmx(jmv jmv2) {
        this.auyg = jmv2;
    }

    public void aaa(gkm gkm2) {
        if (!auyf && !nfe.ahn(gkm2)) {
            throw new AssertionError();
        }
        if (!auyf && this.auyg.ahyg == null) {
            throw new AssertionError();
        }
        this.auyg.ahyg = null;
        this.auyg.auxz.say();
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((gkm)object);
    }

    static {
        auyf = !jmv.class.desiredAssertionStatus();
    }
}

