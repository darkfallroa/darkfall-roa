// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lcb
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ece kUz;

    lcb(ece ece2) {
        this.kUz = ece2;
    }

    @Override
    public final void w() {
        if (!s && !ece.a(this.kUz)) {
            throw new AssertionError();
        }
        ece.c(this.kUz);
    }

    static {
        s = !ece.class.desiredAssertionStatus();
    }
}

