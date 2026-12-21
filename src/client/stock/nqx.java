// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nqx
extends nqt
implements nos {
    public static final nqx bvif;
    public final Class bvig;
    static final /* synthetic */ boolean bvih;

    private nqx() {
        super(nqt.bvhx);
        this.bvig = null;
    }

    public nqx(Class clazz) {
        super(bvif);
        if (!bvih && clazz == null) {
            throw new AssertionError();
        }
        this.bvig = clazz;
    }

    @Override
    protected final nqs ste() {
        if (!bvih) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public final now aaa(nps nps2, int n) {
        return this.aae(nps2, n);
    }

    @Override
    public final Class sqo() {
        return this.bvig.getComponentType();
    }

    public final nqw aae(nps nps2, int n) {
        if (!bvih && this.bvig == null) {
            throw new AssertionError();
        }
        if (!bvih && nps2 == null) {
            throw new AssertionError();
        }
        if (!bvih && !this.bvig.isAssignableFrom(nps2.ssb().ssd())) {
            throw new AssertionError();
        }
        return new nqw(this, nps2, n);
    }

    @Override
    protected final nov sqt() {
        return nqt.bvhx;
    }

    static {
        bvih = !nqw.class.desiredAssertionStatus();
        bvif = new nqx();
    }
}

