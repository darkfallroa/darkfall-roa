// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;

public class gmr
extends lhs
implements dvt {
    public static final gmr htb;
    public final Field tE;
    static final /* synthetic */ boolean s;

    private gmr() {
        super(lhs.ljE);
        this.tE = null;
    }

    public gmr(Field field) {
        super(htb);
        if (!s && field == null) {
            throw new AssertionError();
        }
        this.tE = field;
    }

    @Override
    protected final bnf Yt() {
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
        return this.ae(object);
    }

    @Override
    public final Class az() {
        return this.tE.getType();
    }

    public final fp ae(Object object) {
        if (!s && this.tE == null) {
            throw new AssertionError();
        }
        return new fp(this, object);
    }

    @Override
    protected chz aA() {
        return lhs.ljE;
    }

    static {
        s = !fp.class.desiredAssertionStatus();
        htb = new gmr();
    }
}

