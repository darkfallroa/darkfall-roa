// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kzh
implements hcz {
    private int cKe;
    private hka jCH;
    static final /* synthetic */ boolean s;
    final /* synthetic */ fna fmN;

    kzh(fna fna2, int n2) {
        this.fmN = fna2;
        this.cKe = n2;
        if (!s && this.cKe == 0) {
            throw new AssertionError();
        }
    }

    @Override
    public final void w() {
        if (!s && this.jCH == null) {
            throw new AssertionError();
        }
        hcb[] hcbArray = new hcb[1];
        hcb hcb2 = new hcb();
        hcb2.h(dyd.eKC);
        hcb2.ai(Float.valueOf((float)this.jCH.aci()));
        hcbArray[0] = hcb2;
        if (fna.b(this.fmN)) {
            // empty if block
        }
        bdg bdg2 = (bdg)this.fmN.fbb.fq.kyT.bR(14341);
        bdg2.he(this.cKe);
        bdg2.a(hcbArray);
        bdg2.hD(bvd.cZq);
        this.fmN.fbb.fq.kyU.l(bdg2);
    }

    public void d(hka hka2) {
        this.jCH = hka2;
    }

    static {
        s = !fna.class.desiredAssertionStatus();
    }
}

