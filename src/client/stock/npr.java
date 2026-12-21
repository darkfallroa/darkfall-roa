// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class npr
extends nrs {
    public static final npr bvfv;
    public final nov bvfw;
    static final /* synthetic */ boolean bvfx;

    private npr() {
        super(nov.bved);
        this.bvfw = null;
    }

    protected npr(nov nov2, nov nov3) {
        super(nov2);
        this.bvfw = nov3;
    }

    public final nov sry() {
        if (!bvfx && this.bvfw == null) {
            throw new AssertionError();
        }
        return this.bvfw;
    }

    public final npq srz() {
        if (!bvfx && this.bvfw == null) {
            throw new AssertionError();
        }
        return this.ssa();
    }

    protected npq ssa() {
        if (!bvfx) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    protected final nrq srh() {
        if (!bvfx && this.bvfw == null) {
            throw new AssertionError();
        }
        return this.ssa();
    }

    public boolean aaa(npr npr2) {
        if (!bvfx && this.bvfw == null) {
            throw new AssertionError();
        }
        if (npr2 == this) {
            return true;
        }
        return this.bvfw.aab(npr2.bvfw);
    }

    static {
        bvfx = !npq.class.desiredAssertionStatus();
        bvfv = new npr();
    }
}

