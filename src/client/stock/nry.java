// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nry
extends nru
implements nos {
    public static final nry bvkh;
    public final Class bvki;
    static final /* synthetic */ boolean bvkj;

    private nry() {
        super(nru.bvkc);
        this.bvki = null;
    }

    public nry(Class clazz) {
        super(bvkh);
        if (!bvkj && clazz == null) {
            throw new AssertionError();
        }
        this.bvki = clazz;
    }

    @Override
    protected final nrt suh() {
        if (!bvkj) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public final now aaa(nps nps2, int n) {
        return this.aah(nps2, n);
    }

    @Override
    public final Class sqo() {
        return this.bvki.getComponentType();
    }

    public final nrx aah(nps nps2, int n) {
        if (!bvkj && this.bvki == null) {
            throw new AssertionError();
        }
        if (!bvkj && nps2 == null) {
            throw new AssertionError();
        }
        if (!bvkj && !this.bvki.isAssignableFrom(nps2.ssb().ssd())) {
            throw new AssertionError();
        }
        return new nrx(this, nps2, n);
    }

    @Override
    protected final nov sqt() {
        return nru.bvkc;
    }

    static {
        bvkj = !nrx.class.desiredAssertionStatus();
        bvkh = new nry();
    }
}

