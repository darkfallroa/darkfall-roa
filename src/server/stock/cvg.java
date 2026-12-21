// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class cvg
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ hre eaH;

    cvg(hre hre2) {
        this.eaH = hre2;
    }

    @Override
    public final void w() {
        if (!s && hre.a(this.eaH).isStarted()) {
            throw new AssertionError();
        }
        hre.e(this.eaH).aKM();
        hre.a(this.eaH, false);
    }

    static {
        s = !hre.class.desiredAssertionStatus();
    }
}

