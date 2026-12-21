// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kff
implements fyy {
    static final /* synthetic */ boolean s;
    final /* synthetic */ kbv kog;

    kff(kbv kbv2) {
        this.kog = kbv2;
    }

    @Override
    public final void uU(int n2) {
        if (!s && !this.kog.isConstructed()) {
            throw new AssertionError();
        }
        this.kog.CM(n2);
    }

    static {
        s = !kbv.class.desiredAssertionStatus();
    }
}

