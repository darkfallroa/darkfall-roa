// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class jra
implements lmh {
    private final int avpn;
    static final /* synthetic */ boolean avpo;
    final /* synthetic */ jqw avpp;

    public jra(jqw jqw2, int n) {
        this.avpp = jqw2;
        this.avpn = n;
    }

    @Override
    public final void aaa(lml lml2, boolean bl) {
        if (!avpo && !nfe.ahn(lml2)) {
            throw new AssertionError();
        }
        if (bl) {
            this.avpp.avoz.eag(this.avpn);
        }
    }

    static {
        avpo = !jqw.class.desiredAssertionStatus();
    }
}

