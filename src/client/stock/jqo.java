// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jqo
implements ndf {
    static final /* synthetic */ boolean avnz;
    final /* synthetic */ jqm avoa;

    jqo(jqm jqm2) {
        this.avoa = jqm2;
    }

    public void aaa(hdd hdd2) {
        if (!avnz && this.avoa.vtd == null) {
            throw new AssertionError();
        }
        this.avoa.avns = hdd2.vsw;
        this.avoa.avnt = hdd2.vst;
        this.avoa.avnu = hdd2.vsv;
        this.avoa.avnv = hdd2.akhz;
        this.avoa.aomk = hdd2.grw;
        this.avoa.avnl.say();
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((hdd)object);
    }

    static {
        avnz = !jqm.class.desiredAssertionStatus();
    }
}

