// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class fag
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ dsj fTw;

    fag(dsj dsj2) {
        this.fTw = dsj2;
    }

    @Override
    public final void w() {
        if (!dsj.a(this.fTw)) {
            return;
        }
        if (!s && !(dsj.b(this.fTw).auk() >= dsj.c(this.fTw))) {
            throw new AssertionError();
        }
        this.fTw.uq();
    }

    static {
        s = !dsj.class.desiredAssertionStatus();
    }
}

