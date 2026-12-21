// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class jof
implements lmh {
    private final int avds;
    static final /* synthetic */ boolean avdt;
    final /* synthetic */ jnv avdu;

    public jof(jnv jnv2, int n) {
        this.avdu = jnv2;
        this.avds = n;
    }

    @Override
    public final void aaa(lml lml2, boolean bl) {
        if (!avdt && !nfe.ahn(lml2)) {
            throw new AssertionError();
        }
        if (bl) {
            this.avdu.avcm.eag(this.avds);
        }
    }

    static {
        avdt = !jnv.class.desiredAssertionStatus();
    }
}

