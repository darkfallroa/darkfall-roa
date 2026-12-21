// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class byz
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ guw abP;

    byz(guw guw2) {
        this.abP = guw2;
    }

    @Override
    public final void w() {
        if (!s && !guw.b(this.abP)) {
            throw new AssertionError();
        }
    }

    static {
        s = !guw.class.desiredAssertionStatus();
    }
}

