// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;

public class ino
extends dcd
implements dvt {
    public static final ino iZp;
    public final Field tE;
    static final /* synthetic */ boolean s;

    private ino() {
        super(dcd.eni);
        this.tE = null;
    }

    public ino(Field field) {
        super(iZp);
        if (!s && field == null) {
            throw new AssertionError();
        }
        this.tE = field;
    }

    @Override
    protected fcz ack() {
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public final iya m(Object object) {
        return this.al(object);
    }

    @Override
    public final Class az() {
        return this.tE.getType();
    }

    public final itb al(Object object) {
        if (!s && this.tE == null) {
            throw new AssertionError();
        }
        if (!s && object == null) {
            throw new AssertionError();
        }
        if (!s && !this.tE.getDeclaringClass().isInstance(object)) {
            throw new AssertionError();
        }
        return new itb(this, object);
    }

    @Override
    protected chz aA() {
        return dcd.eni;
    }

    static {
        s = !itb.class.desiredAssertionStatus();
        iZp = new ino();
    }
}

