// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class gkm
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ blq hqn;

    gkm(blq blq2) {
        this.hqn = blq2;
    }

    public final void a(fgb fgb2) {
        if (!s && fgb2.getErrorCode() != 0) {
            throw new AssertionError();
        }
        if (!s && !fgb2.l().equals(blq.j(this.hqn))) {
            throw new AssertionError();
        }
        blq.c(this.hqn, fgb2.aOH());
    }

    static {
        s = !blq.class.desiredAssertionStatus();
    }
}

