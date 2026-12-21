// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nqh
extends nqd
implements nos {
    public static final nqh bvgz;
    public final Class bvha;
    static final /* synthetic */ boolean bvhb;

    private nqh() {
        super(nqd.bvgs);
        this.bvha = null;
    }

    public nqh(Class clazz) {
        super(bvgz);
        if (!bvhb && clazz == null) {
            throw new AssertionError();
        }
        this.bvha = clazz;
    }

    @Override
    protected final nqc sso() {
        if (!bvhb) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public final now aaa(nps nps2, int n) {
        return this.aac(nps2, n);
    }

    public final nqg aac(nps nps2, int n) {
        if (!bvhb && this.bvha == null) {
            throw new AssertionError();
        }
        if (!bvhb && nps2 == null) {
            throw new AssertionError();
        }
        if (!bvhb && !this.bvha.isAssignableFrom(nps2.ssb().ssd())) {
            throw new AssertionError();
        }
        return new nqg(this, nps2, n);
    }

    @Override
    public final Class sqo() {
        return this.bvha;
    }

    @Override
    protected final nov sqt() {
        return nqd.bvgs;
    }

    static {
        bvhb = !nqg.class.desiredAssertionStatus();
        bvgz = new nqh();
    }
}

