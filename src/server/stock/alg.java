// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;

public class alg
extends hpy
implements dvt {
    public static final alg aGg;
    public final Field tE;
    static final /* synthetic */ boolean s;

    private alg() {
        super(hpy.iuF);
        this.tE = null;
    }

    public alg(Field field) {
        super(aGg);
        if (!s && field == null) {
            throw new AssertionError();
        }
        this.tE = field;
    }

    @Override
    protected final lqt ay() {
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public final iya m(Object object) {
        return this.p(object);
    }

    @Override
    public final Class az() {
        return this.tE.getType();
    }

    public final hge p(Object object) {
        if (!s && this.tE == null) {
            throw new AssertionError();
        }
        if (!s && object == null) {
            throw new AssertionError();
        }
        if (!s && !this.tE.getDeclaringClass().isInstance(object)) {
            throw new AssertionError();
        }
        return new hge(this, object);
    }

    @Override
    protected chz aA() {
        return hpy.iuF;
    }

    static {
        s = !hge.class.desiredAssertionStatus();
        aGg = new alg();
    }
}

