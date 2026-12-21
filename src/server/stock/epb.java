// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class epb
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bcn fuD;

    epb(bcn bcn2) {
        this.fuD = bcn2;
    }

    @Override
    public final void w() {
        if (!s && !bcn.a(this.fuD)) {
            throw new AssertionError();
        }
        this.fuD.IQ();
    }

    static {
        s = !bcn.class.desiredAssertionStatus();
    }
}

