// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nrb
extends nov {
    public static final nrb bvin;
    public final int bvio;
    public final int bvip;
    public final int bviq;
    static final /* synthetic */ boolean bvir;

    public nrb() {
        this(nov.bved);
    }

    protected nrb(nov nov2) {
        this(nov2, Integer.MIN_VALUE, Integer.MAX_VALUE, 1);
    }

    protected nrb(int n, int n2) {
        this(bvin, n, n2, 1);
    }

    protected nrb(nov nov2, int n, int n2, int n3) {
        super(nov2);
        if (!bvir && n > n2) {
            throw new AssertionError();
        }
        this.bvio = n;
        this.bvip = n2;
        this.bviq = n3;
    }

    public final nra stn() {
        return this.sto();
    }

    @Override
    protected final now qhd() {
        return this.stn();
    }

    protected nra sto() {
        if (!bvir) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    protected String mcv() {
        return "Integer";
    }

    public final boolean eak(int n) {
        return n == this.eal(n);
    }

    public final int eal(int n) {
        n = Math.min(n, this.bvip);
        n = Math.max(n, this.bvio);
        return n;
    }

    static {
        bvir = !nra.class.desiredAssertionStatus();
        bvin = new nrb();
    }
}

