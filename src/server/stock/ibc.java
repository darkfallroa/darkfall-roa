// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ibc
extends chz {
    public static final ibc iIw;
    public final long iIx;
    public final long iIy;
    static final /* synthetic */ boolean s;

    public ibc() {
        this(chz.dFy);
    }

    protected ibc(chz chz2) {
        this(chz2, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    protected ibc(long l2, long l3) {
        this(iIw, l2, l3);
    }

    protected ibc(chz chz2, long l2, long l3) {
        super(chz2);
        if (!s && l2 > l3) {
            throw new AssertionError();
        }
        this.iIx = l2;
        this.iIy = l3;
    }

    public final bwk bAM() {
        return this.aV();
    }

    @Override
    protected final iya Ro() {
        return this.bAM();
    }

    protected bwk aV() {
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    protected String BT() {
        return "Long";
    }

    public final long u(long l2) {
        l2 = Math.min(l2, this.iIy);
        l2 = Math.max(l2, this.iIx);
        return l2;
    }

    public final boolean v(long l2) {
        return l2 == this.u(l2);
    }

    static {
        s = !bwk.class.desiredAssertionStatus();
        iIw = new ibc();
    }
}

