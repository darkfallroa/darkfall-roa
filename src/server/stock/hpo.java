// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hpo
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ hsr iuD;

    hpo(hsr hsr2) {
        this.iuD = hsr2;
    }

    @Override
    public final void w() {
        if (!s && !hsr.b(this.iuD)) {
            throw new AssertionError();
        }
        clk clk2 = hsr.c(this.iuD);
        if (clk2 == null) {
            return;
        }
        hsr.a(this.iuD, (lqj)clk2);
    }

    static {
        s = !hsr.class.desiredAssertionStatus();
    }
}

