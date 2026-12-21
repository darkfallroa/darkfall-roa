// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;

public class nqj
extends nqd
implements not {
    public static final nqj bvhd;
    public final Field bvhe;
    static final /* synthetic */ boolean bvhf;

    private nqj() {
        super(nqd.bvgs);
        this.bvhe = null;
    }

    public nqj(Field field) {
        super(bvhd);
        if (!bvhf && field == null) {
            throw new AssertionError();
        }
        this.bvhe = field;
    }

    @Override
    protected final nqc sso() {
        if (!bvhf) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public final now acn(Object object) {
        if (!bvhf && this.bvhe == null) {
            throw new AssertionError();
        }
        if (!bvhf && object == null) {
            throw new AssertionError();
        }
        if (!bvhf && !this.bvhe.getDeclaringClass().isInstance(object)) {
            throw new AssertionError();
        }
        return this.acv(object);
    }

    @Override
    public final Class sqo() {
        return this.bvhe.getType();
    }

    public final nqi acv(Object object) {
        if (!bvhf && this.bvhe == null) {
            throw new AssertionError();
        }
        return new nqi(this, object);
    }

    @Override
    protected nov sqt() {
        return nqd.bvgs;
    }

    static {
        bvhf = !nqi.class.desiredAssertionStatus();
        bvhd = new nqj();
    }
}

