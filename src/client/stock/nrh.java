// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;

public class nrh
extends nrb
implements not {
    public static final nrh bvja;
    public final Field bvjb;
    static final /* synthetic */ boolean bvjc;

    private nrh() {
        super(nrb.bvin);
        this.bvjb = null;
    }

    public nrh(Field field) {
        super(bvja);
        if (!bvjc && field == null) {
            throw new AssertionError();
        }
        this.bvjb = field;
    }

    @Override
    protected final nra sto() {
        if (!bvjc) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public final now acn(Object object) {
        return this.acy(object);
    }

    @Override
    public final Class sqo() {
        return this.bvjb.getType();
    }

    public final nrg acy(Object object) {
        if (!bvjc && this.bvjb == null) {
            throw new AssertionError();
        }
        if (!bvjc && object == null) {
            throw new AssertionError();
        }
        if (!bvjc && !this.bvjb.getDeclaringClass().isInstance(object)) {
            throw new AssertionError();
        }
        return new nrg(this, object);
    }

    @Override
    protected nov sqt() {
        return nrb.bvin;
    }

    static {
        bvjc = !nrg.class.desiredAssertionStatus();
        bvja = new nrh();
    }
}

