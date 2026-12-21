// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class lli
extends llh
implements lmg {
    static final /* synthetic */ boolean bdbd;
    final /* synthetic */ llf bdbe;

    public lli(llf llf2, int n) {
        this.bdbe = llf2;
        super(llf2, n);
    }

    @Override
    public void aaa(lmk lmk2, float f) {
        if (!bdbd && !nfe.ahn(lmk2)) {
            throw new AssertionError();
        }
        this.bdbe.abg(this.bdbc, f);
    }

    static {
        bdbd = !llf.class.desiredAssertionStatus();
    }
}

