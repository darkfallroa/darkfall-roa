// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class dml
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ lx evZ;

    dml(lx lx2) {
        this.evZ = lx2;
    }

    @Override
    public final void w() {
        if (!s && !lx.a(this.evZ)) {
            throw new AssertionError();
        }
        this.evZ.J(false);
    }

    static {
        s = !lx.class.desiredAssertionStatus();
    }
}

