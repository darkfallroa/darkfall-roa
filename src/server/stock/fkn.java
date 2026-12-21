// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class fkn
implements hcz {
    public int cKe;
    static final /* synthetic */ boolean s;
    final /* synthetic */ dhx gfW;

    fkn(dhx dhx2, int n2) {
        this.gfW = dhx2;
        this.cKe = n2;
        if (!s && this.cKe == 0) {
            throw new AssertionError();
        }
    }

    @Override
    public final void w() {
        bdg bdg2 = (bdg)((fna)this.gfW.fvt).fbb.fq.kyT.bR(14341);
        bdg2.he(this.cKe);
        bdg2.a(null);
        bdg2.hD(bvd.cZq);
        ((fna)this.gfW.fvt).fbb.fq.kyU.l(bdg2);
        this.gfW.fn(false);
    }

    static {
        s = !dhx.class.desiredAssertionStatus();
    }
}

