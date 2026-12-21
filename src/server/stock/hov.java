// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hov
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ dqy itF;

    hov(dqy dqy2) {
        this.itF = dqy2;
    }

    @Override
    public final void w() {
        if (!s && !dqy.a(this.itF)) {
            throw new AssertionError();
        }
        dqy.b(this.itF);
    }

    static {
        s = !dqy.class.desiredAssertionStatus();
    }
}

