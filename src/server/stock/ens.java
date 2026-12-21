// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ens
implements fak {
    static final /* synthetic */ boolean s;
    final /* synthetic */ kvy ftH;

    ens(kvy kvy2) {
        this.ftH = kvy2;
    }

    @Override
    public final void a(cef cef2, boolean bl2) {
        if (!s && cef2 != fti.gST) {
            throw new AssertionError();
        }
        if (bl2) {
            kvy.e(this.ftH);
        }
    }

    static {
        s = !kvy.class.desiredAssertionStatus();
    }
}

