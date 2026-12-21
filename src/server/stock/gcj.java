// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gcj
extends gyb
implements hze {
    public static final gcj hdo;
    public final Class cB;
    static final /* synthetic */ boolean s;

    private gcj() {
        super(gyb.hNk, null);
        this.cB = null;
    }

    public gcj(Class clazz) {
        super(hdo, clazz);
        this.cB = clazz;
    }

    @Override
    protected final jt lP() {
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public final iya a(ezj ezj2, int n2) {
        return this.e(ezj2, n2);
    }

    @Override
    public final Class az() {
        return this.cB;
    }

    public final kzm e(ezj ezj2, int n2) {
        if (!s && this.cB == null) {
            throw new AssertionError();
        }
        if (!s && ezj2 == null) {
            throw new AssertionError();
        }
        if (!s && !this.cB.isAssignableFrom(ezj2.aKY().BS())) {
            throw new AssertionError();
        }
        return new kzm(this, ezj2, n2);
    }

    @Override
    protected final chz aA() {
        return gyb.hNk;
    }

    static {
        s = !kzm.class.desiredAssertionStatus();
        hdo = new gcj();
    }
}

