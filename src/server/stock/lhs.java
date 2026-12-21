// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lhs
extends chz {
    public static final lhs ljE;
    public final double dzY;
    public final double dzZ;
    static final /* synthetic */ boolean s;

    public lhs() {
        this(chz.dFy);
    }

    public lhs(double d2, double d3) {
        this(ljE, d2, d3);
    }

    protected lhs(chz chz2) {
        this(chz2, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY);
    }

    protected lhs(chz chz2, double d2, double d3) {
        super(chz2);
        if (!s && !(d2 <= d3)) {
            throw new AssertionError();
        }
        this.dzY = d2;
        this.dzZ = d3;
    }

    @Override
    protected final iya Ro() {
        return this.Yt();
    }

    protected bnf Yt() {
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    protected String BT() {
        return "Double";
    }

    public final boolean cb(double d2) {
        return d2 == this.cc(d2);
    }

    public final double cc(double d2) {
        d2 = Math.min(d2, this.dzZ);
        d2 = Math.max(d2, this.dzY);
        return d2;
    }

    static {
        s = !bnf.class.desiredAssertionStatus();
        ljE = new lhs();
    }
}

