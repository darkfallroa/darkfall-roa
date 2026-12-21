// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class itg
extends bgq
implements fak {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bld JO;

    public itg(bld bld2, int n2) {
        this.JO = bld2;
        super(bld2, n2);
    }

    @Override
    public void a(cef cef2, boolean bl2) {
        if (!s && !kax.bz(cef2)) {
            throw new AssertionError();
        }
        bld.a(this.JO, cef2, bl2, this.crj);
    }

    static {
        s = !bld.class.desiredAssertionStatus();
    }
}

