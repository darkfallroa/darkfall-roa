// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class bpa
implements hcz {
    private int cKe;
    private hrr cKf;
    static final /* synthetic */ boolean s;
    final /* synthetic */ cwn cKg;

    bpa(cwn cwn2, int n2) {
        this.cKg = cwn2;
        this.cKe = n2;
        if (!s && this.cKe == 0) {
            throw new AssertionError();
        }
    }

    @Override
    public final void w() {
        if (!s && this.cKf == null) {
            throw new AssertionError();
        }
        hcb[] hcbArray = new hcb[2];
        hcb hcb2 = new hcb();
        hcb2.h(dyd.eKD);
        hcb2.ai(this.cKf.bul());
        hcbArray[0] = hcb2;
        hcb hcb3 = new hcb();
        hcb3.h(dyd.eKC);
        hcb3.ai(this.cKf.aci());
        hcbArray[1] = hcb3;
        bdg bdg2 = (bdg)((fna)this.cKg.fvt).fbb.fq.kyT.bR(14341);
        bdg2.he(this.cKe);
        bdg2.a(hcbArray);
        bdg2.hD(bvd.cZq);
        ((fna)this.cKg.fvt).fbb.fq.kyU.l(bdg2);
    }

    public void a(hrr hrr2) {
        this.cKf = hrr2;
    }

    static {
        s = !cwn.class.desiredAssertionStatus();
    }
}

