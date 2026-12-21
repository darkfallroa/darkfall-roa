// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class bok
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ atf cIr;

    bok(atf atf2) {
        this.cIr = atf2;
    }

    @Override
    public final void w() {
        if (!s && !atf.a(this.cIr)) {
            throw new AssertionError();
        }
        if (!s && atf.b(this.cIr) != null) {
            throw new AssertionError();
        }
        atf.a(this.cIr, atf.e(this.cIr), atf.f(this.cIr));
    }

    static {
        s = !atf.class.desiredAssertionStatus();
    }
}

