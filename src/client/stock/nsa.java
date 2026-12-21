// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;

public class nsa
extends nru
implements not {
    public static final nsa bvkm;
    public final Field bvkn;
    static final /* synthetic */ boolean bvko;

    private nsa() {
        super(nru.bvkc);
        this.bvkn = null;
    }

    public nsa(Field field) {
        super(bvkm);
        if (!bvko && field == null) {
            throw new AssertionError();
        }
        this.bvkn = field;
    }

    @Override
    protected nrt suh() {
        if (!bvko) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public final now acn(Object object) {
        return this.ada(object);
    }

    @Override
    public final Class sqo() {
        return this.bvkn.getType();
    }

    public final nrz ada(Object object) {
        if (!bvko && this.bvkn == null) {
            throw new AssertionError();
        }
        if (!bvko && object == null) {
            throw new AssertionError();
        }
        if (!bvko && !this.bvkn.getDeclaringClass().isInstance(object)) {
            throw new AssertionError();
        }
        return new nrz(this, object);
    }

    @Override
    protected nov sqt() {
        return nru.bvkc;
    }

    static {
        bvko = !nrz.class.desiredAssertionStatus();
        bvkm = new nsa();
    }
}

