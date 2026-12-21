// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class fvt
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ izq gVp;

    fvt(izq izq2) {
        this.gVp = izq2;
    }

    @Override
    public final void w() {
        if (!s && !izq.a(this.gVp)) {
            throw new AssertionError();
        }
    }

    static {
        s = !izq.class.desiredAssertionStatus();
    }
}

