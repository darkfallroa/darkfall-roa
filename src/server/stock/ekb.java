// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ekb
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ gwf fpF;

    ekb(gwf gwf2) {
        this.fpF = gwf2;
    }

    @Override
    public final void w() {
        if (!s && !gwf.a(this.fpF)) {
            throw new AssertionError();
        }
        if (!this.fpF.aHV() || !this.fpF.aHU()) {
            this.fpF.aHT();
        }
        gwf.f(this.fpF);
    }

    static {
        s = !gwf.class.desiredAssertionStatus();
    }
}

