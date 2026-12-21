// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class nfh
implements ndh {
    static final /* synthetic */ boolean bsyl;
    final /* synthetic */ nfg bsym;

    nfh(nfg nfg2) {
        this.bsym = nfg2;
    }

    @Override
    public void aab(boolean bl, Class clazz, ndf ndf2) {
        this.aad(bl, clazz, ndf2);
    }

    @Override
    public void aac(boolean bl, Class clazz, ndf ndf2) {
        this.aad(bl, clazz, ndf2);
    }

    @Override
    public int ryn() {
        return this.bsym.bsyi.size();
    }

    private void aad(boolean bl, Class clazz, ndf ndf2) {
        if (!bsyl && !(!bl ? this.bsym.bsyi.get(clazz) == ndf2 : !this.bsym.aad(clazz))) {
            throw new AssertionError();
        }
        if (bl) {
            this.bsym.bsyi.put(clazz, ndf2);
        } else {
            this.bsym.bsyi.remove(clazz);
        }
    }

    static {
        bsyl = !nfg.class.desiredAssertionStatus();
    }
}

