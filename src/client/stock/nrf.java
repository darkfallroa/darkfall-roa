// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nrf
extends nrb
implements nos {
    public static final nrf bviw;
    public final Class bvix;
    static final /* synthetic */ boolean bviy;

    private nrf() {
        super(nrb.bvin);
        this.bvix = null;
    }

    public nrf(Class clazz) {
        super(bviw);
        if (!bviy && clazz == null) {
            throw new AssertionError();
        }
        this.bvix = clazz;
    }

    @Override
    protected final nra sto() {
        if (!bviy) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public final now aaa(nps nps2, int n) {
        return this.aaf(nps2, n);
    }

    @Override
    public final Class sqo() {
        return this.bvix;
    }

    public final nre aaf(nps nps2, int n) {
        if (!bviy && this.bvix == null) {
            throw new AssertionError();
        }
        if (!bviy && nps2 == null) {
            throw new AssertionError();
        }
        if (!bviy && !this.bvix.isAssignableFrom(nps2.ssb().ssd())) {
            throw new AssertionError();
        }
        return new nre(this, nps2, n);
    }

    @Override
    protected final nov sqt() {
        return nrb.bvin;
    }

    static {
        bviy = !nre.class.desiredAssertionStatus();
        bviw = new nrf();
    }
}

