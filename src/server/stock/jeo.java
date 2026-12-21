// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;

public class jeo
extends ibc
implements dvt {
    public static final jeo jxo;
    public final Field tE;
    static final /* synthetic */ boolean s;

    private jeo() {
        super(ibc.iIw);
        this.tE = null;
    }

    public jeo(Field field) {
        super(jxo);
        if (!s && field == null) {
            throw new AssertionError();
        }
        this.tE = field;
    }

    @Override
    protected final bwk aV() {
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public final iya m(Object object) {
        return this.as(object);
    }

    @Override
    public final Class az() {
        return this.tE.getType();
    }

    public final bbd as(Object object) {
        if (!s && this.tE == null) {
            throw new AssertionError();
        }
        if (!s && object == null) {
            throw new AssertionError();
        }
        if (!s && !this.tE.getDeclaringClass().isInstance(object)) {
            throw new AssertionError();
        }
        return new bbd(this, object);
    }

    @Override
    protected chz aA() {
        return ibc.iIw;
    }

    static {
        s = !bbd.class.desiredAssertionStatus();
        jxo = new jeo();
    }
}

