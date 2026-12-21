// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lna
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ blq hqn;

    lna(blq blq2) {
        this.hqn = blq2;
    }

    public final void a(iid iid2) {
        if (iid2.getErrorCode() != 0) {
            if (!s) {
                throw new AssertionError();
            }
            return;
        }
        if (!s && !iid2.l().equals(blq.j(this.hqn))) {
            throw new AssertionError();
        }
        blq.b(this.hqn, iid2.ajb());
    }

    static {
        s = !blq.class.desiredAssertionStatus();
    }
}

