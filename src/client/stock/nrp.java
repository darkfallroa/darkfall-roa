// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;

public class nrp
extends nrj
implements not {
    public static final nrp bvjq;
    public final Field bvjr;
    static final /* synthetic */ boolean bvjs;

    private nrp() {
        super(nrj.bvje);
        this.bvjr = null;
    }

    public nrp(Field field) {
        super(bvjq);
        if (!bvjs && field == null) {
            throw new AssertionError();
        }
        this.bvjr = field;
    }

    @Override
    protected final nri stx() {
        if (!bvjs) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public final now acn(Object object) {
        return this.acz(object);
    }

    @Override
    public final Class sqo() {
        return this.bvjr.getType();
    }

    public final nro acz(Object object) {
        if (!bvjs && this.bvjr == null) {
            throw new AssertionError();
        }
        if (!bvjs && object == null) {
            throw new AssertionError();
        }
        if (!bvjs && !this.bvjr.getDeclaringClass().isInstance(object)) {
            throw new AssertionError();
        }
        return new nro(this, object);
    }

    @Override
    protected nov sqt() {
        return nrj.bvje;
    }

    static {
        bvjs = !nro.class.desiredAssertionStatus();
        bvjq = new nrp();
    }
}

