// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class cwj
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ hnf eeW;

    cwj(hnf hnf2) {
        this.eeW = hnf2;
    }

    @Override
    public final void w() {
        if (!s && !hnf.a(this.eeW)) {
            throw new AssertionError();
        }
        if (hnf.b(this.eeW) == null) {
            this.eeW.cK();
        }
    }

    static {
        s = !hnf.class.desiredAssertionStatus();
    }
}

