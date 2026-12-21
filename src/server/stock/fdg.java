// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class fdg
extends mm {
    public static final fdg fXo;
    public final Class cB;
    static final /* synthetic */ boolean s;

    private fdg() {
        this(chz.dFy, null);
    }

    public fdg(Class clazz) {
        this(fXo, clazz);
    }

    public fdg(chz chz2, Class clazz) {
        super(chz2);
        this.cB = clazz;
    }

    public final kee Z(Object object) {
        if (!s && this.cB == null) {
            throw new AssertionError();
        }
        if (!s && object == null) {
            throw new AssertionError();
        }
        return this.aa(object);
    }

    @Override
    protected dvn ix() {
        if (!s && this.cB == null) {
            throw new AssertionError();
        }
        Object object = this.BR();
        return this.Z(object);
    }

    protected Object BR() {
        if (!s && this.cB == null) {
            throw new AssertionError();
        }
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    protected kee aa(Object object) {
        if (!s && !kax.bz(object)) {
            throw new AssertionError();
        }
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    protected List ab(Object object) {
        if (!s && !kax.bz(object)) {
            throw new AssertionError();
        }
        if (!s) {
            throw new AssertionError();
        }
        return null;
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
        return this.cB.getSimpleName();
    }

    static {
        s = !kee.class.desiredAssertionStatus();
        fXo = new fdg();
    }
}

