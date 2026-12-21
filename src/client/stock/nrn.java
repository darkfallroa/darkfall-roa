// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nrn
extends nrj
implements nos {
    public static final nrn bvjm;
    public final Class bvjn;
    static final /* synthetic */ boolean bvjo;

    private nrn() {
        super(nrj.bvje);
        this.bvjn = null;
    }

    public nrn(Class clazz) {
        super(bvjm);
        if (!bvjo && clazz == null) {
            throw new AssertionError();
        }
        this.bvjn = clazz;
    }

    @Override
    protected final nri stx() {
        if (!bvjo) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public final now aaa(nps nps2, int n) {
        return this.aag(nps2, n);
    }

    @Override
    public final Class sqo() {
        return this.bvjn;
    }

    public final nrm aag(nps nps2, int n) {
        if (!bvjo && this.bvjn == null) {
            throw new AssertionError();
        }
        if (!bvjo && nps2 == null) {
            throw new AssertionError();
        }
        if (!bvjo && !this.bvjn.isAssignableFrom(nps2.ssb().ssd())) {
            throw new AssertionError();
        }
        return new nrm(this, nps2, n);
    }

    @Override
    protected final nov sqt() {
        return nrj.bvje;
    }

    static {
        bvjo = !nrm.class.desiredAssertionStatus();
        bvjm = new nrn();
    }
}

