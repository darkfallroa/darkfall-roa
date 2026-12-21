// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class cvj
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ hre eaH;

    cvj(hre hre2) {
        this.eaH = hre2;
    }

    @Override
    public final void w() {
        double d2;
        if (!s && !hre.a(this.eaH).isStarted()) {
            throw new AssertionError();
        }
        double d3 = hre.a(this.eaH).atZ();
        double d4 = hre.a(this.eaH).getDuration();
        if (!(s || d3 >= 0.0 && d3 <= d4)) {
            throw new AssertionError();
        }
        double d5 = d2 = d4 == 0.0 ? 1.0 : d3 / d4;
        if (!(s || d2 >= 0.0 && d2 <= 1.0)) {
            throw new AssertionError();
        }
        hre.a(this.eaH, hre.b(this.eaH) + (hre.c(this.eaH) - hre.b(this.eaH)) * d2);
        hre.d(this.eaH).aKM();
    }

    static {
        s = !hre.class.desiredAssertionStatus();
    }
}

