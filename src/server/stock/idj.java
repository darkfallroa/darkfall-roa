// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class idj
implements emf {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bji iKR;

    idj(bji bji2) {
        this.iKR = bji2;
    }

    @Override
    public final double aEu() {
        if (!s && !bji.a(this.iKR)) {
            throw new AssertionError();
        }
        return bji.d(this.iKR);
    }

    @Override
    public final double aEv() {
        if (!s && !bji.a(this.iKR)) {
            throw new AssertionError();
        }
        return bji.e(this.iKR);
    }

    static {
        s = !bji.class.desiredAssertionStatus();
    }
}

