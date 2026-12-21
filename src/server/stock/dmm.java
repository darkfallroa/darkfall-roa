// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class dmm
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ lx evZ;

    dmm(lx lx2) {
        this.evZ = lx2;
    }

    @Override
    public final void w() {
        if (!s && !lx.a(this.evZ)) {
            throw new AssertionError();
        }
        lx.b(this.evZ);
    }

    static {
        s = !lx.class.desiredAssertionStatus();
    }
}

