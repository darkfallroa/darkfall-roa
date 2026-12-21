// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class fjg
implements fak {
    static final /* synthetic */ boolean s;
    final /* synthetic */ eaf geH;

    fjg(eaf eaf2) {
        this.geH = eaf2;
    }

    @Override
    public final void a(cef cef2, boolean bl2) {
        if (!s && !eaf.a(this.geH)) {
            throw new AssertionError();
        }
        if (!s && cef2 != fti.gSi) {
            throw new AssertionError();
        }
        if (bl2) {
            boolean bl3 = !eaf.d(this.geH);
            eaf.c(this.geH, bl3);
        }
    }

    static {
        s = !eaf.class.desiredAssertionStatus();
    }
}

