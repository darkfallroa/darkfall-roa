// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class iiu
implements fak {
    static final /* synthetic */ boolean s;
    final /* synthetic */ kns iSZ;

    iiu(kns kns2) {
        this.iSZ = kns2;
    }

    @Override
    public final void a(cef cef2, boolean bl2) {
        if (!s && !kns.b(this.iSZ)) {
            throw new AssertionError();
        }
        if (!s && cef2 != fti.gSV) {
            throw new AssertionError();
        }
        if (bl2) {
            kns.c(this.iSZ);
        }
    }

    static {
        s = !kns.class.desiredAssertionStatus();
    }
}

