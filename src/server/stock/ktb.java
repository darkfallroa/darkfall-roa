// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ktb
implements hcz {
    public int cKe;
    private boolean aow;
    private hbu eqw;
    private String kJW;
    final /* synthetic */ cwn cKg;

    ktb(cwn cwn2, int n2, boolean bl2, String string) {
        this.cKg = cwn2;
        this.aow = bl2;
        this.kJW = string;
        this.cKe = n2;
    }

    public void a(hbu hbu2) {
        this.eqw = hbu2;
    }

    @Override
    public final void w() {
        int n2 = this.eqw.bnP();
        int n3 = this.eqw.bnQ();
        n2 = this.aow ? ++n2 : --n2;
        if (n2 < 0) {
            n2 = n3;
        } else if (n2 > n3) {
            n2 = 0;
        }
        this.eqw.yD(n2);
        this.eqw.id(cwn.a(this.cKg, this.eqw.bnP(), this.eqw.bnQ()));
        bdg bdg2 = (bdg)cwn.a((cwn)this.cKg).fbb.fq.kyT.bR(14341);
        bdg2.he(1050);
        hcb hcb2 = new hcb();
        hcb2.h(n2);
        hcb2.ai(this.kJW);
        bdg2.a(new hcb[]{hcb2});
        bdg2.hD(bvd.cZq);
        cwn.a((cwn)this.cKg).fbb.fq.kyU.l(bdg2);
    }
}

