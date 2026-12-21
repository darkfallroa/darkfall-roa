// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class bzg
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ijz dqB;

    bzg(ijz ijz2) {
        this.dqB = ijz2;
    }

    @Override
    public final void w() {
        if (!s && !ijz.a(this.dqB)) {
            throw new AssertionError();
        }
        ijz.d(this.dqB);
        ijz.e(this.dqB);
        ijz.f(this.dqB);
    }

    static {
        s = !ijz.class.desiredAssertionStatus();
    }
}

