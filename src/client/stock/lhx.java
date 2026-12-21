// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lhx
implements kab {
    static final /* synthetic */ boolean bcbp;
    final /* synthetic */ lhs bcbq;

    lhx(lhs lhs2) {
        this.bcbq = lhs2;
    }

    @Override
    public final double oty() {
        if (!bcbp && !this.bcbq.amkw) {
            throw new AssertionError();
        }
        return this.bcbq.bcbc;
    }

    @Override
    public final double otz() {
        if (!bcbp && !this.bcbq.amkw) {
            throw new AssertionError();
        }
        return this.bcbq.bcbd;
    }

    static {
        bcbp = !lhs.class.desiredAssertionStatus();
    }
}

