// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class iyl
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bub jlZ;

    iyl(bub bub2) {
        this.jlZ = bub2;
    }

    @Override
    public final void w() {
        if (!s && !bub.a(this.jlZ)) {
            throw new AssertionError();
        }
        bub.b(this.jlZ);
    }

    static {
        s = !bub.class.desiredAssertionStatus();
    }
}

