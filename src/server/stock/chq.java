// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class chq
extends bgq
implements aum {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bld JO;

    public chq(bld bld2, int n2) {
        this.JO = bld2;
        super(bld2, n2);
    }

    @Override
    public void a(kdn kdn2, float f2) {
        if (!s && !kax.bz(kdn2)) {
            throw new AssertionError();
        }
        bld.a(this.JO, this.crj, f2);
    }

    static {
        s = !bld.class.desiredAssertionStatus();
    }
}

