// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class luq
implements hcz {
    public int cKe;
    private boolean luI;
    final /* synthetic */ jyi luJ;

    luq(jyi jyi2, int n2, boolean bl2) {
        this.luJ = jyi2;
        this.luI = bl2;
        this.cKe = n2;
    }

    @Override
    public final void w() {
        if (jyi.a(this.luJ) != null) {
            jyi.a(this.luJ).ii(this.cKe);
        } else {
            if (this.luI) {
                jyi.b(this.luJ).pv(true);
                jyi.c(this.luJ).pv(true);
            }
            bdg bdg2 = (bdg)jyi.d((jyi)this.luJ).fbb.fq.kyT.bR(14341);
            bdg2.he(this.cKe);
            bdg2.hD(bvd.cZq);
            jyi.d((jyi)this.luJ).fbb.fq.kyU.l(bdg2);
        }
    }
}

