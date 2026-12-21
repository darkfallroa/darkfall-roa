// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class npz
extends npv
implements nos {
    public static final npz bvgj;
    public final Class bvgk;
    static final /* synthetic */ boolean bvgl;

    private npz() {
        super(npv.bvge);
        this.bvgk = null;
    }

    public npz(Class clazz) {
        super(bvgj);
        if (!bvgl && clazz == null) {
            throw new AssertionError();
        }
        this.bvgk = clazz;
    }

    @Override
    protected npu ssh() {
        if (!bvgl) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public final now aaa(nps nps2, int n) {
        return this.aab(nps2, n);
    }

    @Override
    public final Class sqo() {
        return this.bvgk;
    }

    public final npy aab(nps nps2, int n) {
        if (!bvgl && this.bvgk == null) {
            throw new AssertionError();
        }
        if (!bvgl && nps2 == null) {
            throw new AssertionError();
        }
        if (!bvgl && !this.bvgk.isAssignableFrom(nps2.ssb().ssd())) {
            throw new AssertionError();
        }
        return new npy(this, nps2, n);
    }

    @Override
    protected final nov sqt() {
        return npv.bvge;
    }

    static {
        bvgl = !npy.class.desiredAssertionStatus();
        bvgj = new npz();
    }
}

