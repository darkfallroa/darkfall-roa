// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ra
implements lrc {
    static final /* synthetic */ boolean s;
    final /* synthetic */ jls LI;

    ra(jls jls2) {
        this.LI = jls2;
    }

    @Override
    public final void a(boolean bl2, aps aps2) {
        if (!s && !bl2) {
            throw new AssertionError();
        }
        if (!s && aps2 == null) {
            throw new AssertionError();
        }
        if (!s && jls.b(this.LI) != null) {
            throw new AssertionError();
        }
        jls.a(this.LI, aps2);
    }

    static {
        s = !jls.class.desiredAssertionStatus();
    }
}

