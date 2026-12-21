// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lnb
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ blq hqn;

    lnb(blq blq2) {
        this.hqn = blq2;
    }

    public final void a(lko lko2) {
        if (lko2.getErrorCode() != 0) {
            if (!s) {
                throw new AssertionError();
            }
            return;
        }
        if (!s && !lko2.l().equals(blq.j(this.hqn))) {
            throw new AssertionError();
        }
        blq.a(this.hqn, lko2.aiZ());
    }

    static {
        s = !blq.class.desiredAssertionStatus();
    }
}

