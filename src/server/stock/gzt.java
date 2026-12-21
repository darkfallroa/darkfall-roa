// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class gzt
implements fak {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bcs dJa;

    gzt(bcs bcs2) {
        this.dJa = bcs2;
    }

    @Override
    public final void a(cef cef2, boolean bl2) {
        if (!s && !bcs.d(this.dJa)) {
            throw new AssertionError();
        }
        if (!s && cef2 != fti.gTb) {
            throw new AssertionError();
        }
        if (bl2) {
            if (!bcs.e(this.dJa)) {
                this.dJa.c(true, true);
            }
            this.dJa.bAe.aGR();
        }
    }

    static {
        s = !bcs.class.desiredAssertionStatus();
    }
}

