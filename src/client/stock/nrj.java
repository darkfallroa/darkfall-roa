// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nrj
extends nov {
    public static final nrj bvje;
    public final long bvjf;
    public final long bvjg;
    static final /* synthetic */ boolean bvjh;

    public nrj() {
        this(nov.bved);
    }

    protected nrj(nov nov2) {
        this(nov2, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    protected nrj(long l, long l2) {
        this(bvje, l, l2);
    }

    protected nrj(nov nov2, long l, long l2) {
        super(nov2);
        if (!bvjh && l > l2) {
            throw new AssertionError();
        }
        this.bvjf = l;
        this.bvjg = l2;
    }

    public final nri stw() {
        return this.stx();
    }

    @Override
    protected final now qhd() {
        return this.stw();
    }

    protected nri stx() {
        if (!bvjh) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    protected String mcv() {
        return "Long";
    }

    public final long ach(long l) {
        l = Math.min(l, this.bvjg);
        l = Math.max(l, this.bvjf);
        return l;
    }

    public final boolean aci(long l) {
        return l == this.ach(l);
    }

    static {
        bvjh = !nri.class.desiredAssertionStatus();
        bvje = new nrj();
    }
}

