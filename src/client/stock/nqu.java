// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nqu
extends nqs {
    private float cxp;

    public nqu() {
        this(nqv.bvic, 0.0f);
    }

    public nqu(float f) {
        this(nqv.bvic, f);
    }

    public nqu(nqv nqv2) {
        this(nqv2, nqv2.ayv(0.0f));
    }

    public nqu(nqv nqv2, float f) {
        super(nqv2);
        assert (f >= nqv2.bvhy);
        assert (f <= nqv2.bvhz);
        this.cxp = f;
    }

    public nqu(nqu nqu2) {
        super(nqu2.stf());
    }

    public final nqv stf() {
        return (nqv)this.sqv();
    }

    @Override
    protected final float stc() {
        return this.cxp;
    }

    @Override
    protected final void ays(float f) {
        this.cxp = f;
    }
}

