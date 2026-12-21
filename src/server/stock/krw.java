// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class krw
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ byd fWl;

    krw(byd byd2) {
        this.fWl = byd2;
    }

    @Override
    public final void w() {
        if (!s && !byd.f(this.fWl)) {
            throw new AssertionError();
        }
        boolean bl2 = byd.g(this.fWl).isFocusOwner();
        if (!this.fWl.del.ffv.aK.IY() && !byd.g(this.fWl).aBV()) {
            byd.g(this.fWl).h(bl2, true);
        }
    }

    static {
        s = !byd.class.desiredAssertionStatus();
    }
}

