// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class aqy
extends erp {
    public static final aqy aPU;
    public final Class aPV;
    public final chz aPW;
    static final /* synthetic */ boolean s;

    private aqy() {
        super(erp.fza, null);
        this.aPV = null;
        this.aPW = null;
    }

    public aqy(Class clazz, bpt bpt2) {
        this(clazz, aqy.a(clazz.getComponentType(), bpt2));
    }

    private aqy(Class clazz, chz chz2) {
        super(aPU, chz2);
        if (!s && !clazz.isArray()) {
            throw new AssertionError();
        }
        this.aPV = clazz;
        this.aPW = chz2;
    }

    private static final chz a(Class clazz, bpt bpt2) {
        if (clazz == Boolean.TYPE) {
            return new bu(clazz);
        }
        if (clazz == Double.TYPE) {
            return new bxf(clazz);
        }
        if (clazz == Float.TYPE) {
            return new jjc(clazz);
        }
        if (clazz == Integer.TYPE) {
            return new hvn(clazz);
        }
        if (clazz == Long.TYPE) {
            return new jmc(clazz);
        }
        if (clazz == String.class) {
            return new cea(clazz);
        }
        if (Enum.class.isAssignableFrom(clazz)) {
            return new gcj(clazz);
        }
        return fdg.b(clazz, bpt2);
    }

    public final ezj x(Object object) {
        if (!s && this.aPV == null) {
            throw new AssertionError();
        }
        if (!s && object == null) {
            throw new AssertionError();
        }
        return this.y(object);
    }

    @Override
    protected gpg BQ() {
        if (!s && this.aPV == null) {
            throw new AssertionError();
        }
        Object object = this.BR();
        return this.x(object);
    }

    protected Object BR() {
        if (!s && this.aPV == null) {
            throw new AssertionError();
        }
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    protected ezj y(Object object) {
        if (!s && this.aPV == null) {
            throw new AssertionError();
        }
        return new ezj(this, object);
    }

    public final Class BS() {
        return this.aPV.getComponentType();
    }

    public static chz b(Class clazz, bpt bpt2) {
        if (bpt2 != null && iya.class.isAssignableFrom(clazz)) {
            return (chz)bpt2.get(clazz);
        }
        if (clazz.isArray()) {
            return new aqy(clazz, bpt2);
        }
        return new iww(clazz, bpt2);
    }

    @Override
    protected String BT() {
        return this.aPV.getSimpleName();
    }

    static {
        s = !ezj.class.desiredAssertionStatus();
        aPU = new aqy();
    }
}

