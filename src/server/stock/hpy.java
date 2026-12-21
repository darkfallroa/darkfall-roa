// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hpy
extends chz {
    public static final hpy iuF;
    static final /* synthetic */ boolean s;

    private hpy() {
        super(chz.dFy);
    }

    protected hpy(chz chz2) {
        super(chz2);
    }

    @Override
    protected final iya Ro() {
        return this.ay();
    }

    protected lqt ay() {
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    protected String BT() {
        return "Boolean";
    }

    static {
        s = !lqt.class.desiredAssertionStatus();
        iuF = new hpy();
    }
}

