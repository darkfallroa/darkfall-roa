// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class boh
implements kii {
    static final /* synthetic */ boolean s;
    final /* synthetic */ atf cIr;

    boh(atf atf2) {
        this.cIr = atf2;
    }

    @Override
    public final boolean cO() {
        if (!s && !atf.a(this.cIr)) {
            throw new AssertionError();
        }
        int n2 = atf.k(this.cIr).aEY();
        if (n2 == -1) {
            return true;
        }
        bet bet2 = atf.l(this.cIr).pX(n2);
        atf.j(this.cIr).a(bet2, null);
        return true;
    }

    static {
        s = !atf.class.desiredAssertionStatus();
    }
}

