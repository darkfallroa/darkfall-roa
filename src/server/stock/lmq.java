// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lmq
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ blq hqn;

    lmq(blq blq2) {
        this.hqn = blq2;
    }

    public final void a(evr evr2) {
        if (evr2.getErrorCode() != 0) {
            if (!s) {
                throw new AssertionError();
            }
            return;
        }
        switch (evr2.Go()) {
            case 0: {
                blq.a(this.hqn, evr2.l());
                break;
            }
            case 2: {
                if (!s) {
                    throw new AssertionError();
                }
                return;
            }
            case 1: {
                if (!s) {
                    throw new AssertionError();
                }
                return;
            }
            default: {
                if (!s) {
                    throw new AssertionError(evr2.Go());
                }
                return;
            }
        }
    }

    static {
        s = !blq.class.desiredAssertionStatus();
    }
}

