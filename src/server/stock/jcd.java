// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jcd
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ibz jvb;

    jcd(ibz ibz2) {
        this.jvb = ibz2;
    }

    @Override
    public final void w() {
        if (!s && !ibz.a(this.jvb)) {
            throw new AssertionError();
        }
        double d2 = ibz.b(this.jvb).atZ();
        double d3 = d2 * (double)this.jvb.DF().kcu;
        d3 = Math.sin(d3);
        if (!(s || d3 >= -1.0 && d3 <= 1.0)) {
            throw new AssertionError();
        }
        d3 = Math.abs(d3);
        ibz.a(this.jvb, (float)d3);
    }

    static {
        s = !ibz.class.desiredAssertionStatus();
    }
}

