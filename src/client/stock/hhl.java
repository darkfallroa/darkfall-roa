// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hhl
implements ndf {
    static final /* synthetic */ boolean akxf;
    final /* synthetic */ hhd akxg;

    hhl(hhd hhd2) {
        this.akxg = hhd2;
    }

    public final void aaa(mlr mlr2) {
        if (!akxf && !this.akxg.Initialized) {
            throw new AssertionError();
        }
        if (!akxf && mlr2 == null) {
            throw new AssertionError();
        }
        if (!akxf && mlr2.afs == null) {
            throw new AssertionError();
        }
        mlr2.eer = mlr2.afs;
        mlr2.acom = true;
        this.akxg.akwn.abn(mlr2);
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((mlr)object);
    }

    static {
        akxf = !hhd.class.desiredAssertionStatus();
    }
}

