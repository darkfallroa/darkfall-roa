// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class feo
implements hcz {
    public int cKe;
    static final /* synthetic */ boolean s;
    final /* synthetic */ kqk fZx;

    feo(kqk kqk2, int n2) {
        this.fZx = kqk2;
        this.cKe = n2;
        if (!s && this.cKe == 0) {
            throw new AssertionError();
        }
    }

    @Override
    public final void w() {
        if (kqk.a(this.fZx)) {
            bdg bdg2 = (bdg)((fna)this.fZx.fvt).fbb.fq.kyT.bR(14341);
            bdg2.he(this.cKe);
            bdg2.a(null);
            this.fZx.fn(false);
            kqk.a(this.fZx, false);
            bdg2.hD(bvd.cZq);
            ((fna)this.fZx.fvt).fbb.fq.kyU.l(bdg2);
        }
    }

    static {
        s = !kqk.class.desiredAssertionStatus();
    }
}

