// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nqd
extends nov {
    public static final nqd bvgs;
    public final double bvgt;
    public final double bvgu;
    static final /* synthetic */ boolean bvgv;

    public nqd() {
        this(nov.bved);
    }

    public nqd(double d, double d2) {
        this(bvgs, d, d2);
    }

    protected nqd(nov nov2) {
        this(nov2, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY);
    }

    protected nqd(nov nov2, double d, double d2) {
        super(nov2);
        if (!bvgv && !(d <= d2)) {
            throw new AssertionError();
        }
        this.bvgt = d;
        this.bvgu = d2;
    }

    @Override
    protected final now qhd() {
        return this.sso();
    }

    protected nqc sso() {
        if (!bvgv) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    protected String mcv() {
        return "Double";
    }

    public final boolean ajn(double d) {
        return d == this.ajo(d);
    }

    public final double ajo(double d) {
        d = Math.min(d, this.bvgu);
        d = Math.max(d, this.bvgt);
        return d;
    }

    static {
        bvgv = !nqc.class.desiredAssertionStatus();
        bvgs = new nqd();
    }
}

