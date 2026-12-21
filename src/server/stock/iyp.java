// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class iyp
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bub jlZ;

    iyp(bub bub2) {
        this.jlZ = bub2;
    }

    @Override
    public final void w() {
        if (!s && !bub.a(this.jlZ)) {
            throw new AssertionError();
        }
        bub.c(this.jlZ);
    }

    static {
        s = !bub.class.desiredAssertionStatus();
    }
}

