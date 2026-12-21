// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ngn
implements ndk {
    static final /* synthetic */ boolean btgc;
    final /* synthetic */ ngm btgd;

    ngn(ngm ngm2) {
        this.btgd = ngm2;
    }

    @Override
    public final void observeEvent() {
        double d;
        if (!btgc && !this.btgd.btft.skp()) {
            throw new AssertionError();
        }
        double d2 = this.btgd.btft.skv();
        double d3 = this.btgd.btft.skt();
        if (!(btgc || d2 >= 0.0 && d2 <= d3)) {
            throw new AssertionError();
        }
        double d4 = d = d3 == 0.0 ? 1.0 : d2 / d3;
        if (!(btgc || d >= 0.0 && d <= 1.0)) {
            throw new AssertionError();
        }
        this.btgd.btfy = this.btgd.btfw + (this.btgd.btfx - this.btgd.btfw) * d;
        this.btgd.btfu.say();
    }

    static {
        btgc = !ngm.class.desiredAssertionStatus();
    }
}

