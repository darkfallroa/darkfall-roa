// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;

public class nqb
extends npv
implements not {
    public static final nqb bvgo;
    public final Field bvgp;
    static final /* synthetic */ boolean bvgq;

    private nqb() {
        super(npv.bvge);
        this.bvgp = null;
    }

    public nqb(Field field) {
        super(bvgo);
        if (!bvgq && field == null) {
            throw new AssertionError();
        }
        this.bvgp = field;
    }

    @Override
    protected final npu ssh() {
        if (!bvgq) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public final now acn(Object object) {
        return this.acu(object);
    }

    @Override
    public final Class sqo() {
        return this.bvgp.getType();
    }

    public final nqa acu(Object object) {
        if (!bvgq && this.bvgp == null) {
            throw new AssertionError();
        }
        if (!bvgq && object == null) {
            throw new AssertionError();
        }
        if (!bvgq && !this.bvgp.getDeclaringClass().isInstance(object)) {
            throw new AssertionError();
        }
        return new nqa(this, object);
    }

    @Override
    protected nov sqt() {
        return npv.bvge;
    }

    static {
        bvgq = !nqa.class.desiredAssertionStatus();
        bvgo = new nqb();
    }
}

