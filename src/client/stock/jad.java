// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class jad
extends lgj {
    static final /* synthetic */ boolean asyz;

    public jad(nky nky2) {
        super(nky2);
    }

    @Override
    public int nqw() {
        return 1;
    }

    public String aac(hsc hsc2, int n) {
        if (!asyz && n != 0) {
            throw new AssertionError();
        }
        return hsc2.mia().fjh();
    }

    @Override
    public /* synthetic */ Object aaa(Object object, int n) {
        return this.aac((hsc)object, n);
    }

    static {
        asyz = !jac.class.desiredAssertionStatus();
    }
}

