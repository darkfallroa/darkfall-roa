// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class dgk
implements hcz {
    private hbu eqw;
    private final ecd eqx;
    private final boolean aow;
    private final dck eqy;
    private jat eqz;
    static final /* synthetic */ boolean s;
    final /* synthetic */ ip eqA;

    dgk(ip ip2, ecd ecd2, boolean bl2, dck dck2) {
        this.eqA = ip2;
        this.eqx = ecd2;
        this.aow = bl2;
        this.eqy = dck2;
    }

    public void a(hbu hbu2) {
        this.eqw = hbu2;
    }

    @Override
    public final void w() {
        if (this.eqw == null) {
            dkh.c(5, this.getClass().getSimpleName(), "observeEvent() : Selector is null!");
            if (!s) {
                throw new AssertionError();
            }
            return;
        }
        int n2 = this.eqw.bnP();
        int n3 = n2++;
        int n4 = this.eqx.fdT.length;
        if (!this.aow) {
            --n2;
        }
        if (n2 < 0) {
            n2 = n4 - 1;
        } else if (n2 >= n4) {
            n2 = 0;
        }
        this.al(n2, n3);
    }

    private void apz() {
        String string = this.eqx.fdT[this.eqw.bnP()];
        if (string.length() == 0) {
            if (this.eqy != null) {
                float f2 = 0.0f;
                if (this.eqw.bnP() != this.eqA.a(this.eqx)) {
                    f2 = 150.0f;
                }
                this.eqz.pv(f2 == 0.0f);
                this.eqy.D(new kep(f2).h());
            }
        } else {
            int n2 = hsj.bvJ().getType(string);
            if (this.eqy != null && n2 > 0) {
                float f3 = 150.0f;
                cex cex2 = (cex)hsj.bvJ().pi(n2);
                f3 = cex2 != null ? ip.a(this.eqA, cex2) : 0.0f;
                if (this.eqw.bnP() == this.eqA.a(this.eqx)) {
                    f3 = 0.0f;
                }
                this.eqy.D(new kep(f3).h());
                this.eqz.pv(f3 == 0.0f);
            }
        }
    }

    private void al(int n2, int n3) {
        this.eqw.yD(n2);
        this.eqx.awL = n2;
        this.eqw.id(ip.a(this.eqA, this.eqw.bnP(), this.eqw.bnQ()));
        String string = this.eqx.fdT[n2];
        if (string.length() == 0) {
            int n4 = hsj.bvJ().getType(this.eqx.fdT[n3]);
            this.eqA.a(2, n4, null);
            if (this.eqy != null) {
                float f2 = 0.0f;
                if (n2 != this.eqA.a(this.eqx)) {
                    f2 = 150.0f;
                }
                this.eqz.pv(f2 == 0.0f);
                this.eqy.D(new kep(f2).h());
            }
        } else {
            int n5 = hsj.bvJ().getType(string);
            this.eqA.a(1, n5, null);
            if (this.eqy != null && n5 > 0) {
                float f3 = 150.0f;
                cex cex2 = (cex)hsj.bvJ().pi(n5);
                f3 = cex2 != null ? ip.a(this.eqA, cex2) : 0.0f;
                if (n2 == this.eqA.a(this.eqx)) {
                    f3 = 0.0f;
                }
                this.eqz.pv(f3 == 0.0f);
                this.eqy.D(new kep(f3).h());
            }
        }
        ip.b(this.eqA);
    }

    public final void apA() {
        int n2;
        int n3 = this.eqw.bnP();
        if (n3 == (n2 = this.eqA.a(this.eqx))) {
            return;
        }
        this.al(n2, n3);
    }

    static /* synthetic */ jat a(dgk dgk2, jat jat2) {
        dgk2.eqz = jat2;
        return dgk2.eqz;
    }

    static /* synthetic */ void a(dgk dgk2) {
        dgk2.apz();
    }

    static {
        s = !ip.class.desiredAssertionStatus();
    }
}

