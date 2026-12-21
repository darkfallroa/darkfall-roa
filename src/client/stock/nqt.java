// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nqt
extends nov {
    public static final nqt bvhx;
    public final float bvhy;
    public final float bvhz;
    static final /* synthetic */ boolean bvia;

    private nqt() {
        this(nov.bved);
    }

    protected nqt(nov nov2) {
        this(nov2, Float.NEGATIVE_INFINITY, Float.POSITIVE_INFINITY);
    }

    public nqt(float f, float f2) {
        this(bvhx, f, f2);
    }

    protected nqt(nov nov2, float f, float f2) {
        super(nov2);
        if (!bvia && !(f <= f2)) {
            throw new AssertionError();
        }
        this.bvhy = f;
        this.bvhz = f2;
    }

    public final nqs std() {
        return this.ste();
    }

    @Override
    protected final now qhd() {
        return this.std();
    }

    protected nqs ste() {
        if (!bvia) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    protected String mcv() {
        return "Float";
    }

    public final boolean ayu(float f) {
        return f == this.ayv(f);
    }

    public final float ayv(float f) {
        f = Math.min(f, this.bvhz);
        f = Math.max(f, this.bvhy);
        return f;
    }

    static {
        bvia = !nqs.class.desiredAssertionStatus();
        bvhx = new nqt();
    }
}

