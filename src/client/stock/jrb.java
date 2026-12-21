// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class jrb
implements lmh {
    private final int avpq;
    static final /* synthetic */ boolean avpr;
    final /* synthetic */ jqw avps;

    public jrb(jqw jqw2, int n) {
        this.avps = jqw2;
        this.avpq = n;
    }

    @Override
    public final void aaa(lml lml2, boolean bl) {
        if (!avpr && !nfe.ahn(lml2)) {
            throw new AssertionError();
        }
        this.avps.avpb.eag(this.avpq);
        this.avps.bbq(bl);
        if (!bl && this.avps.avcr) {
            this.avps.avoq.bef(false);
            this.avps.avoq.ocn();
            this.avps.avcr = false;
        }
    }

    static {
        avpr = !jqw.class.desiredAssertionStatus();
    }
}

