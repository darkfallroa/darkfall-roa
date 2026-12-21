// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class dvu
implements hcz {
    public final bie eHV;
    static final /* synthetic */ boolean s;
    final /* synthetic */ btt cZN;

    public dvu(btt btt2, bie bie2) {
        this.cZN = btt2;
        if (!s && bie2 == null) {
            throw new AssertionError();
        }
        this.eHV = bie2;
    }

    @Override
    public final void w() {
        btt.a((btt)this.cZN).bAx.e(this.eHV);
    }

    static {
        s = !btt.class.desiredAssertionStatus();
    }
}

