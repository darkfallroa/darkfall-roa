// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hhk
implements ndf {
    static final /* synthetic */ boolean akxd;
    final /* synthetic */ hhd akxe;

    hhk(hhd hhd2) {
        this.akxe = hhd2;
    }

    public final void aae(mez mez2) {
        if (!akxd && !this.akxe.Initialized) {
            throw new AssertionError();
        }
        if (!akxd && mez2 == null) {
            throw new AssertionError();
        }
        if (!akxd && mez2.qvt() != null) {
            throw new AssertionError();
        }
        mez2.blu(this.akxe.akvp);
        this.akxe.akwp.abn(mez2);
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aae((mez)object);
    }

    static {
        akxd = !hhd.class.desiredAssertionStatus();
    }
}

