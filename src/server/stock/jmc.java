// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jmc
extends ibc
implements hze {
    public static final jmc jKs;
    public final Class cB;
    static final /* synthetic */ boolean s;

    private jmc() {
        super(ibc.iIw);
        this.cB = null;
    }

    public jmc(Class clazz) {
        super(jKs);
        if (!s && clazz == null) {
            throw new AssertionError();
        }
        this.cB = clazz;
    }

    @Override
    protected final bwk aV() {
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public final iya a(ezj ezj2, int n2) {
        return this.h(ezj2, n2);
    }

    @Override
    public final Class az() {
        return this.cB;
    }

    public final cnx h(ezj ezj2, int n2) {
        if (!s && this.cB == null) {
            throw new AssertionError();
        }
        if (!s && ezj2 == null) {
            throw new AssertionError();
        }
        if (!s && !this.cB.isAssignableFrom(ezj2.aKY().BS())) {
            throw new AssertionError();
        }
        return new cnx(this, ezj2, n2);
    }

    @Override
    protected final chz aA() {
        return ibc.iIw;
    }

    static {
        s = !cnx.class.desiredAssertionStatus();
        jKs = new jmc();
    }
}

