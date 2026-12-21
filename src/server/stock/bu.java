// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bu
extends hpy
implements hze {
    public static final bu cA;
    public final Class cB;
    static final /* synthetic */ boolean s;

    private bu() {
        super(hpy.iuF);
        this.cB = null;
    }

    public bu(Class clazz) {
        super(cA);
        if (!s && clazz == null) {
            throw new AssertionError();
        }
        this.cB = clazz;
    }

    @Override
    protected lqt ay() {
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public final iya a(ezj ezj2, int n2) {
        return this.b(ezj2, n2);
    }

    @Override
    public final Class az() {
        return this.cB;
    }

    public final cuy b(ezj ezj2, int n2) {
        if (!s && this.cB == null) {
            throw new AssertionError();
        }
        if (!s && ezj2 == null) {
            throw new AssertionError();
        }
        if (!s && !this.cB.isAssignableFrom(ezj2.aKY().BS())) {
            throw new AssertionError();
        }
        return new cuy(this, ezj2, n2);
    }

    @Override
    protected final chz aA() {
        return hpy.iuF;
    }

    static {
        s = !cuy.class.desiredAssertionStatus();
        cA = new bu();
    }
}

