// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hvn
extends blb
implements hze {
    public static final hvn iCa;
    public final Class cB;
    static final /* synthetic */ boolean s;

    private hvn() {
        super(blb.cCB);
        this.cB = null;
    }

    public hvn(Class clazz) {
        super(iCa);
        if (!s && clazz == null) {
            throw new AssertionError();
        }
        this.cB = clazz;
    }

    @Override
    protected final bk Rp() {
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public final iya a(ezj ezj2, int n2) {
        return this.f(ezj2, n2);
    }

    @Override
    public final Class az() {
        return this.cB;
    }

    public final dhd f(ezj ezj2, int n2) {
        if (!s && this.cB == null) {
            throw new AssertionError();
        }
        if (!s && ezj2 == null) {
            throw new AssertionError();
        }
        if (!s && !this.cB.isAssignableFrom(ezj2.aKY().BS())) {
            throw new AssertionError();
        }
        return new dhd(this, ezj2, n2);
    }

    @Override
    protected final chz aA() {
        return blb.cCB;
    }

    static {
        s = !dhd.class.desiredAssertionStatus();
        iCa = new hvn();
    }
}

