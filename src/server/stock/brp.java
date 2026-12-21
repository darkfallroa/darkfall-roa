// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class brp
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ hla cLx;

    brp(hla hla2) {
        this.cLx = hla2;
    }

    public final void c(ayp ayp2) {
        if (!s && !hla.b(this.cLx)) {
            throw new AssertionError();
        }
        if (!s && ayp2 == null) {
            throw new AssertionError();
        }
        if (!s && ayp2.GC() != null) {
            throw new AssertionError();
        }
        ayp2.i(hla.a(this.cLx));
        hla.c(this.cLx).ac(ayp2);
    }

    static {
        s = !hla.class.desiredAssertionStatus();
    }
}

