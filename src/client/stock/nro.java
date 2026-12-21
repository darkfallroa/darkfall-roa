// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;

public class nro
extends nri {
    private Object bvfl;

    public nro(nrp nrp2, Object object) {
        super(nrp2);
        this.bvfl = object;
    }

    public nro(nro nro2) {
        super(nro2.sub());
    }

    public nrp sub() {
        return (nrp)this.sqv();
    }

    @Override
    protected final long stv() {
        long l;
        Field field = this.sub().bvjr;
        boolean bl = field.isAccessible();
        if (!bl) {
            field.setAccessible(true);
        }
        try {
            l = field.getLong(this.bvfl);
        }
        catch (Exception exception) {
            assert (false);
            l = 0L;
        }
        if (!bl) {
            field.setAccessible(false);
        }
        return l;
    }

    @Override
    protected final void acf(long l) {
        boolean bl;
        Field field;
        block4: {
            field = this.sub().bvjr;
            bl = field.isAccessible();
            if (!bl) {
                field.setAccessible(true);
            }
            try {
                field.setLong(this.bvfl, l);
            }
            catch (Exception exception) {
                if (bvjp) break block4;
                throw new AssertionError();
            }
        }
        if (!bl) {
            field.setAccessible(false);
        }
    }
}

