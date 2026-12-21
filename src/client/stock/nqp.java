// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nqp
extends nql
implements nos {
    public static final nqp bvhp;
    public final Class bvhq;
    static final /* synthetic */ boolean bvhr;

    private nqp() {
        super(nql.bvhh, null);
        this.bvhq = null;
    }

    public nqp(Class clazz) {
        super(bvhp, clazz);
        this.bvhq = clazz;
    }

    @Override
    protected final nqk ssv() {
        if (!bvhr) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public final now aaa(nps nps2, int n) {
        return this.aad(nps2, n);
    }

    @Override
    public final Class sqo() {
        return this.bvhq;
    }

    public final nqo aad(nps nps2, int n) {
        if (!bvhr && this.bvhq == null) {
            throw new AssertionError();
        }
        if (!bvhr && nps2 == null) {
            throw new AssertionError();
        }
        if (!bvhr && !this.bvhq.isAssignableFrom(nps2.ssb().ssd())) {
            throw new AssertionError();
        }
        return new nqo(this, nps2, n);
    }

    @Override
    protected final nov sqt() {
        return nql.bvhh;
    }

    static {
        bvhr = !nqo.class.desiredAssertionStatus();
        bvhp = new nqp();
    }
}

