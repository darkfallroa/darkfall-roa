// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lnd
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ blq hqn;

    lnd(blq blq2) {
        this.hqn = blq2;
    }

    public final void a(sa sa2) {
        if (sa2.getErrorCode() != 0) {
            if (!s) {
                throw new AssertionError();
            }
            return;
        }
        if (!s && !sa2.l().equals(blq.j(this.hqn))) {
            throw new AssertionError();
        }
        blq.b(this.hqn, sa2.getCursorType());
    }

    static {
        s = !blq.class.desiredAssertionStatus();
    }
}

