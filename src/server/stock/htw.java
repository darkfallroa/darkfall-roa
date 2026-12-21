// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;

public class htw
extends blb
implements dvt {
    public static final htw izu;
    public final Field tE;
    static final /* synthetic */ boolean s;

    private htw() {
        super(blb.cCB);
        this.tE = null;
    }

    public htw(Field field) {
        super(izu);
        if (!s && field == null) {
            throw new AssertionError();
        }
        this.tE = field;
    }

    @Override
    protected final bk Rp() {
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public final iya m(Object object) {
        return this.ak(object);
    }

    @Override
    public final Class az() {
        return this.tE.getType();
    }

    public final lcw ak(Object object) {
        if (!s && this.tE == null) {
            throw new AssertionError();
        }
        if (!s && object == null) {
            throw new AssertionError();
        }
        if (!s && !this.tE.getDeclaringClass().isInstance(object)) {
            throw new AssertionError();
        }
        return new lcw(this, object);
    }

    @Override
    protected chz aA() {
        return blb.cCB;
    }

    static {
        s = !lcw.class.desiredAssertionStatus();
        izu = new htw();
    }
}

