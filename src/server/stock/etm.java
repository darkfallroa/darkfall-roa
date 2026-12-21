// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class etm
implements kii {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bax fAp;

    etm(bax bax2) {
        this.fAp = bax2;
    }

    @Override
    public final boolean cO() {
        if (!s && !bax.a(this.fAp)) {
            throw new AssertionError();
        }
        if (!bax.c(this.fAp).Uy().Dq().equals(bax.d(this.fAp))) {
            bax.b(this.fAp, bax.e(this.fAp).size());
            bax.c(this.fAp, true);
            bax.c(this.fAp).Uy().iJ(bax.d(this.fAp));
            bax.c(this.fAp).Uy().setCaretPosition(bax.d(this.fAp).length());
            bax.c(this.fAp, false);
            return true;
        }
        return false;
    }

    static {
        s = !bax.class.desiredAssertionStatus();
    }
}

