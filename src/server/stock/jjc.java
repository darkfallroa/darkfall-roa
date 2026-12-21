// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jjc
extends itl
implements hze {
    public static final jjc jCN;
    public final Class cB;
    static final /* synthetic */ boolean s;

    private jjc() {
        super(itl.jfX);
        this.cB = null;
    }

    public jjc(Class clazz) {
        super(jCN);
        if (!s && clazz == null) {
            throw new AssertionError();
        }
        this.cB = clazz;
    }

    @Override
    protected final iqv iq() {
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public final iya a(ezj ezj2, int n2) {
        return this.g(ezj2, n2);
    }

    @Override
    public final Class az() {
        return this.cB.getComponentType();
    }

    public final dhg g(ezj ezj2, int n2) {
        if (!s && this.cB == null) {
            throw new AssertionError();
        }
        if (!s && ezj2 == null) {
            throw new AssertionError();
        }
        if (!s && !this.cB.isAssignableFrom(ezj2.aKY().BS())) {
            throw new AssertionError();
        }
        return new dhg(this, ezj2, n2);
    }

    @Override
    protected final chz aA() {
        return itl.jfX;
    }

    static {
        s = !dhg.class.desiredAssertionStatus();
        jCN = new jjc();
    }
}

