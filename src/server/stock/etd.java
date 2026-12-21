// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class etd
implements kii {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bax fAp;

    etd(bax bax2) {
        this.fAp = bax2;
    }

    @Override
    public final boolean cO() {
        if (!s && !bax.a(this.fAp)) {
            throw new AssertionError();
        }
        bax.a(this.fAp, -1);
        return true;
    }

    static {
        s = !bax.class.desiredAssertionStatus();
    }
}

