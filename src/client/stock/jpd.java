// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jpd
implements ndf {
    static final /* synthetic */ boolean avhe;

    jpd(jpb jpb2) {
    }

    public void aaa(fpt fpt2) {
        if (!avhe && !nfe.ahn(fpt2)) {
            throw new AssertionError();
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((fpt)object);
    }

    static {
        avhe = !jpb.class.desiredAssertionStatus();
    }
}

