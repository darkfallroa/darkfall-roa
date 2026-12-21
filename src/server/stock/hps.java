// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hps
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ hsr iuD;

    hps(hsr hsr2) {
        this.iuD = hsr2;
    }

    @Override
    public final void w() {
        if (!s && !hsr.b(this.iuD)) {
            throw new AssertionError();
        }
        hsr.a(this.iuD);
    }

    static {
        s = !hsr.class.desiredAssertionStatus();
    }
}

