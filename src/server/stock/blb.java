// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class blb
extends chz {
    public static final blb cCB;
    public final int cCC;
    public final int cCD;
    public final int cCE;
    static final /* synthetic */ boolean s;

    public blb() {
        this(chz.dFy);
    }

    protected blb(chz chz2) {
        this(chz2, Integer.MIN_VALUE, Integer.MAX_VALUE, 1);
    }

    protected blb(int n2, int n3) {
        this(cCB, n2, n3, 1);
    }

    protected blb(chz chz2, int n2, int n3, int n4) {
        super(chz2);
        if (!s && n2 > n3) {
            throw new AssertionError();
        }
        this.cCC = n2;
        this.cCD = n3;
        this.cCE = n4;
    }

    public final bk Rn() {
        return this.Rp();
    }

    @Override
    protected final iya Ro() {
        return this.Rn();
    }

    protected bk Rp() {
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    protected String BT() {
        return "Integer";
    }

    public final boolean isValidValue(int n2) {
        return n2 == this.in(n2);
    }

    public final int in(int n2) {
        n2 = Math.min(n2, this.cCD);
        n2 = Math.max(n2, this.cCC);
        return n2;
    }

    static {
        s = !bk.class.desiredAssertionStatus();
        cCB = new blb();
    }
}

