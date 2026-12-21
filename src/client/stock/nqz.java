// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;

public class nqz
extends nqt
implements not {
    public static final nqz bvij;
    public final Field bvik;
    static final /* synthetic */ boolean bvil;

    private nqz() {
        super(nqt.bvhx);
        this.bvik = null;
    }

    public nqz(Field field) {
        super(bvij);
        if (!bvil && field == null) {
            throw new AssertionError();
        }
        this.bvik = field;
    }

    @Override
    protected final nqs ste() {
        if (!bvil) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public final now acn(Object object) {
        if (!bvil && this.bvik == null) {
            throw new AssertionError();
        }
        if (!bvil && object == null) {
            throw new AssertionError();
        }
        if (!bvil && !this.bvik.getDeclaringClass().isInstance(object)) {
            throw new AssertionError();
        }
        return this.acx(object);
    }

    @Override
    public final Class sqo() {
        return this.bvik.getType();
    }

    public final nqy acx(Object object) {
        if (!bvil && this.bvik == null) {
            throw new AssertionError();
        }
        return new nqy(this, object);
    }

    @Override
    protected nov sqt() {
        return nqt.bvhx;
    }

    static {
        bvil = !nqy.class.desiredAssertionStatus();
        bvij = new nqz();
    }
}

