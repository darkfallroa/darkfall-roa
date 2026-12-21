// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jgx
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ fdb jzx;

    jgx(fdb fdb2) {
        this.jzx = fdb2;
    }

    @Override
    public final void w() {
        if (!s && !fdb.a(this.jzx)) {
            throw new AssertionError();
        }
    }

    static {
        s = !fdb.class.desiredAssertionStatus();
    }
}

