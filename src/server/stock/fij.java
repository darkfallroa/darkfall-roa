// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class fij
implements fak {
    private final int gcR;
    static final /* synthetic */ boolean s;
    final /* synthetic */ lxf dvB;

    public fij(lxf lxf2, int n2) {
        this.dvB = lxf2;
        this.gcR = n2;
    }

    @Override
    public final void a(cef cef2, boolean bl2) {
        if (!s && !kax.bz(cef2)) {
            throw new AssertionError();
        }
        if (bl2) {
            this.dvB.lAC.l(this.gcR);
            this.dvB.crP();
        }
    }

    static {
        s = !lxf.class.desiredAssertionStatus();
    }
}

