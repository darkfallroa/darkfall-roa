// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class cpv
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ kyu dSQ;

    cpv(kyu kyu2) {
        this.dSQ = kyu2;
    }

    @Override
    public final void w() {
        if (!s && !kyu.a(this.dSQ)) {
            throw new AssertionError();
        }
        this.dSQ.ciC();
    }

    static {
        s = !kyu.class.desiredAssertionStatus();
    }
}

