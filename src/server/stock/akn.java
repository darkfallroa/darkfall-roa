// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class akn
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ggu aEI;

    akn(ggu ggu2) {
        this.aEI = ggu2;
    }

    @Override
    public final void w() {
        if (!s && !ggu.a(this.aEI)) {
            throw new AssertionError();
        }
        hcl hcl2 = (hcl)ggu.b(this.aEI).bTL();
        ljj ljj2 = hcl2.aOa();
        if (ljj2 == ggu.bdZ()) {
            bdg bdg2 = (bdg)ggu.c((ggu)this.aEI).fbb.fq.kyT.bR(14341);
            bdg2.he(2308);
            bdg2.hD(bvd.cZq);
            hcb hcb2 = new hcb();
            hcb2.h(dyd.eKG);
            hcb2.ai(ggu.d(this.aEI).getBindstoneName());
            bdg2.a(new hcb[]{hcb2});
            ggu.c((ggu)this.aEI).fbb.fq.kyU.l(bdg2);
        }
        ggu.a(this.aEI, null);
    }

    static {
        s = !ggu.class.desiredAssertionStatus();
    }
}

