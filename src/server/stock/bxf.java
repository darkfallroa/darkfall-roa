// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bxf
extends lhs
implements hze {
    public static final bxf ddG;
    public final Class cB;
    static final /* synthetic */ boolean s;

    private bxf() {
        super(lhs.ljE);
        this.cB = null;
    }

    public bxf(Class clazz) {
        super(ddG);
        if (!s && clazz == null) {
            throw new AssertionError();
        }
        this.cB = clazz;
    }

    @Override
    protected final bnf Yt() {
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public final iya a(ezj ezj2, int n2) {
        return this.c(ezj2, n2);
    }

    public final gje c(ezj ezj2, int n2) {
        if (!s && this.cB == null) {
            throw new AssertionError();
        }
        if (!s && ezj2 == null) {
            throw new AssertionError();
        }
        if (!s && !this.cB.isAssignableFrom(ezj2.aKY().BS())) {
            throw new AssertionError();
        }
        return new gje(this, ezj2, n2);
    }

    @Override
    public final Class az() {
        return this.cB;
    }

    @Override
    protected final chz aA() {
        return lhs.ljE;
    }

    static {
        s = !gje.class.desiredAssertionStatus();
        ddG = new bxf();
    }
}

