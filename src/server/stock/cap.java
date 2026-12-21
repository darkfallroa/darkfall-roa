// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class cap
implements aum {
    static final /* synthetic */ boolean s;
    final /* synthetic */ lxf dvB;

    cap(lxf lxf2) {
        this.dvB = lxf2;
    }

    @Override
    public final void a(kdn kdn2, float f2) {
        if (!s && kdn2 != fti.gSp) {
            throw new AssertionError();
        }
        int n2 = f2 < 0.0f ? -1 : 1;
        lxf.b(this.dvB, n2);
    }

    static {
        s = !lxf.class.desiredAssertionStatus();
    }
}

