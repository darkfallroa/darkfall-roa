// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class llj
extends llh
implements lmh {
    static final /* synthetic */ boolean bdbf;
    final /* synthetic */ llf bdbg;

    public llj(llf llf2, int n) {
        this.bdbg = llf2;
        super(llf2, n);
    }

    @Override
    public void aaa(lml lml2, boolean bl) {
        if (!bdbf && !nfe.ahn(lml2)) {
            throw new AssertionError();
        }
        this.bdbg.aaa(lml2, bl, this.bdbc);
    }

    static {
        bdbf = !llf.class.desiredAssertionStatus();
    }
}

