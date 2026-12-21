// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class npt
extends npr {
    public static final npt bvga;
    public final Class bvgb;
    public final nov bvgc;
    static final /* synthetic */ boolean bvgd;

    private npt() {
        super(npr.bvfv, null);
        this.bvgb = null;
        this.bvgc = null;
    }

    public npt(Class clazz, nou nou2) {
        this(clazz, npt.aac(clazz.getComponentType(), nou2));
    }

    private npt(Class clazz, nov nov2) {
        super(bvga, nov2);
        if (!bvgd && !clazz.isArray()) {
            throw new AssertionError();
        }
        this.bvgb = clazz;
        this.bvgc = nov2;
    }

    private static final nov aac(Class clazz, nou nou2) {
        if (clazz == Boolean.TYPE) {
            return new npz(clazz);
        }
        if (clazz == Double.TYPE) {
            return new nqh(clazz);
        }
        if (clazz == Float.TYPE) {
            return new nqx(clazz);
        }
        if (clazz == Integer.TYPE) {
            return new nrf(clazz);
        }
        if (clazz == Long.TYPE) {
            return new nrn(clazz);
        }
        if (clazz == String.class) {
            return new nry(clazz);
        }
        if (Enum.class.isAssignableFrom(clazz)) {
            return new nqp(clazz);
        }
        return npm.aaa(clazz, nou2);
    }

    public final nps acs(Object object) {
        if (!bvgd && this.bvgb == null) {
            throw new AssertionError();
        }
        if (!bvgd && object == null) {
            throw new AssertionError();
        }
        return this.act(object);
    }

    @Override
    protected npq ssa() {
        if (!bvgd && this.bvgb == null) {
            throw new AssertionError();
        }
        Object object = this.srv();
        return this.acs(object);
    }

    protected Object srv() {
        if (!bvgd && this.bvgb == null) {
            throw new AssertionError();
        }
        if (!bvgd) {
            throw new AssertionError();
        }
        return null;
    }

    protected nps act(Object object) {
        if (!bvgd && this.bvgb == null) {
            throw new AssertionError();
        }
        return new nps(this, object);
    }

    public final Class ssd() {
        return this.bvgb.getComponentType();
    }

    public static nov aaa(Class clazz, nou nou2) {
        if (nou2 != null && now.class.isAssignableFrom(clazz)) {
            return (nov)nou2.get(clazz);
        }
        if (clazz.isArray()) {
            return new npt(clazz, nou2);
        }
        return new npo(clazz, nou2);
    }

    @Override
    protected String mcv() {
        return this.bvgb.getSimpleName();
    }

    static {
        bvgd = !nps.class.desiredAssertionStatus();
        bvga = new npt();
    }
}

