// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lhu
implements ndf {
    static final /* synthetic */ boolean bcbj;
    final /* synthetic */ lhs bcbk;

    lhu(lhs lhs2) {
        this.bcbk = lhs2;
    }

    public void aaa(fsy fsy2) {
        if (!bcbj && !this.bcbk.amkw) {
            throw new AssertionError();
        }
        if (this.bcbk.bcbb != null) {
            this.bcbk.bcbb.aah(fsy2.aidm);
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((fsy)object);
    }

    static {
        bcbj = !lhs.class.desiredAssertionStatus();
    }
}

