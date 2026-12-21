// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class grj
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bzo hBZ;

    grj(bzo bzo2) {
        this.hBZ = bzo2;
    }

    @Override
    public final void w() {
        if (!s && !bzo.a(this.hBZ)) {
            throw new AssertionError();
        }
        bzo.b(this.hBZ);
    }

    static {
        s = !bzo.class.desiredAssertionStatus();
    }
}

