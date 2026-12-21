// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kct
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bmw kjt;

    kct(bmw bmw2) {
        this.kjt = bmw2;
    }

    @Override
    public final void w() {
        if (!s && !bmw.a(this.kjt)) {
            throw new AssertionError();
        }
        bmw.b(this.kjt);
    }

    static {
        s = !bmw.class.desiredAssertionStatus();
    }
}

