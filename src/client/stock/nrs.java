// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nrs
extends nov {
    public static final nrs bvjz;
    private final boolean bvka;
    static final /* synthetic */ boolean bvkb;

    private nrs() {
        super(nov.bved);
        this.bvka = true;
    }

    protected nrs(nov nov2) {
        super(nov2);
        this.bvka = false;
    }

    public final nrq sue() {
        if (!bvkb && this.bvka) {
            throw new AssertionError();
        }
        return this.srh();
    }

    protected nrq srh() {
        if (!bvkb) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    protected final now qhd() {
        if (!bvkb && this.bvka) {
            throw new AssertionError();
        }
        return this.srh();
    }

    @Override
    public final boolean equals(Object object) {
        if (object instanceof nrs) {
            return this.aab((nrs)object);
        }
        if (!bvkb) {
            throw new AssertionError();
        }
        return false;
    }

    public final boolean aab(nrs nrs2) {
        if (!bvkb && this.bvka) {
            throw new AssertionError();
        }
        if (nrs2 == this) {
            return true;
        }
        return this.aaa(nrs2);
    }

    protected boolean aaa(nrs nrs2) {
        if (!bvkb && !nfe.ahn(nrs2)) {
            throw new AssertionError();
        }
        if (!bvkb) {
            throw new AssertionError();
        }
        return false;
    }

    static {
        bvkb = !nrq.class.desiredAssertionStatus();
        bvjz = new nrs();
    }
}

