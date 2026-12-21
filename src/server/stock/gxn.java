// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class gxn
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ gwy hMF;

    gxn(gwy gwy2) {
        this.hMF = gwy2;
    }

    @Override
    public final void w() {
        if (!s && gwy.a(this.hMF).isStarted()) {
            throw new AssertionError();
        }
        if (!s && gwy.b(this.hMF) == null) {
            throw new AssertionError();
        }
        gwy.g(this.hMF);
    }

    static {
        s = !gwy.class.desiredAssertionStatus();
    }
}

