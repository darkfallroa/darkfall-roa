// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class npe
implements npj {
    static final /* synthetic */ boolean bvfc;
    final /* synthetic */ npd bvfd;

    npe(npd npd2) {
        this.bvfd = npd2;
    }

    @Override
    public final void dzw(int n) {
        if (!bvfc && !this.bvfd.sra()) {
            throw new AssertionError();
        }
        npc npc2 = (npc)this.bvfd.srn().srl().get(n);
        nov nov2 = npc2.bveo;
        now now2 = nov2.sqp();
        if (npc2.bvex != null) {
            now2.aai(npc2.bvex);
        }
        this.bvfd.aac(n, now2);
    }

    static {
        bvfc = !npd.class.desiredAssertionStatus();
    }
}

