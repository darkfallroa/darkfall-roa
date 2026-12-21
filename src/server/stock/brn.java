// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class brn
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ hla cLx;

    brn(hla hla2) {
        this.cLx = hla2;
    }

    public final void a(cld cld2) {
        if (!s && !hla.b(this.cLx)) {
            throw new AssertionError();
        }
        if (!s && cld2 == null) {
            throw new AssertionError();
        }
        if (!s && cld2.ada == null) {
            throw new AssertionError();
        }
        cld2.bT = cld2.ada;
        cld2.jse = true;
        hla.d(this.cLx).ac(cld2);
    }

    static {
        s = !hla.class.desiredAssertionStatus();
    }
}

