// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;

public class nqr
extends nql
implements not {
    public static final nqr bvht;
    public final Field bvhu;
    static final /* synthetic */ boolean bvhv;

    private nqr() {
        super(nql.bvhh, null);
        this.bvhu = null;
    }

    public nqr(Field field) {
        super(bvht, field.getType());
        this.bvhu = field;
    }

    @Override
    protected final nqk ssv() {
        if (!bvhv) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public final now acn(Object object) {
        return this.acw(object);
    }

    @Override
    public final Class sqo() {
        return this.bvhu.getType();
    }

    public final nqq acw(Object object) {
        if (!bvhv && this.bvhu == null) {
            throw new AssertionError();
        }
        if (!bvhv && object == null) {
            throw new AssertionError();
        }
        if (!bvhv && !this.bvhu.getDeclaringClass().isInstance(object)) {
            throw new AssertionError();
        }
        return new nqq(this, object);
    }

    @Override
    protected nov sqt() {
        return nql.bvhh;
    }

    static {
        bvhv = !nqq.class.desiredAssertionStatus();
        bvht = new nqr();
    }
}

