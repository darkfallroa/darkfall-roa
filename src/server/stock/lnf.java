// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lnf
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ blq hqn;

    lnf(blq blq2) {
        this.hqn = blq2;
    }

    public final void a(koh koh2) {
        if (koh2.getErrorCode() != 0) {
            if (!s) {
                throw new AssertionError();
            }
            return;
        }
        if (!s && !koh2.l().equals(blq.j(this.hqn))) {
            throw new AssertionError();
        }
        blq.k(this.hqn).aKM();
    }

    static {
        s = !blq.class.desiredAssertionStatus();
    }
}

