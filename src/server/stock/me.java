// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;

public class me
extends itl
implements dvt {
    public static final me tD;
    public final Field tE;
    static final /* synthetic */ boolean s;

    private me() {
        super(itl.jfX);
        this.tE = null;
    }

    public me(Field field) {
        super(tD);
        if (!s && field == null) {
            throw new AssertionError();
        }
        this.tE = field;
    }

    @Override
    protected final iqv iq() {
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public final iya m(Object object) {
        if (!s && this.tE == null) {
            throw new AssertionError();
        }
        if (!s && object == null) {
            throw new AssertionError();
        }
        if (!s && !this.tE.getDeclaringClass().isInstance(object)) {
            throw new AssertionError();
        }
        return this.n(object);
    }

    @Override
    public final Class az() {
        return this.tE.getType();
    }

    public final fqg n(Object object) {
        if (!s && this.tE == null) {
            throw new AssertionError();
        }
        return new fqg(this, object);
    }

    @Override
    protected chz aA() {
        return itl.jfX;
    }

    static {
        s = !fqg.class.desiredAssertionStatus();
        tD = new me();
    }
}

