// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class cxp
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ hnf eeW;

    cxp(hnf hnf2) {
        this.eeW = hnf2;
    }

    @Override
    public final void w() {
        if (!s && !hnf.a(this.eeW)) {
            throw new AssertionError();
        }
        while (hnf.c(this.eeW).size() > 0) {
            eys eys2 = (eys)hnf.c(this.eeW).remove(0);
            eys2.aKM();
        }
        if (hnf.d(this.eeW)) {
            hnf.a(this.eeW, false);
            if (hnf.b(this.eeW) == null) {
                this.eeW.Jg();
            }
        }
    }

    static {
        s = !hnf.class.desiredAssertionStatus();
    }
}

