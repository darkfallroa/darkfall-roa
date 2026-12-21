// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class brl
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ hla cLx;

    brl(hla hla2) {
        this.cLx = hla2;
    }

    public final void a(gsv gsv2) {
        if (!s && !hla.b(this.cLx)) {
            throw new AssertionError();
        }
        if (!s && gsv2 == null) {
            throw new AssertionError();
        }
        if (!s && gsv2.md() != null) {
            throw new AssertionError();
        }
        gsv2.W(hla.a(this.cLx));
        hla.a(this.cLx, gsv2);
    }

    static {
        s = !hla.class.desiredAssertionStatus();
    }
}

