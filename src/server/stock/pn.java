// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;

public class pn
extends gyb
implements dvt {
    public static final pn KA;
    public final Field tE;
    static final /* synthetic */ boolean s;

    private pn() {
        super(gyb.hNk, null);
        this.tE = null;
    }

    public pn(Field field) {
        super(KA, field.getType());
        this.tE = field;
    }

    @Override
    protected final jt lP() {
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public final iya m(Object object) {
        return this.o(object);
    }

    @Override
    public final Class az() {
        return this.tE.getType();
    }

    public final lzb o(Object object) {
        if (!s && this.tE == null) {
            throw new AssertionError();
        }
        if (!s && object == null) {
            throw new AssertionError();
        }
        if (!s && !this.tE.getDeclaringClass().isInstance(object)) {
            throw new AssertionError();
        }
        return new lzb(this, object);
    }

    @Override
    protected chz aA() {
        return gyb.hNk;
    }

    static {
        s = !lzb.class.desiredAssertionStatus();
        KA = new pn();
    }
}

