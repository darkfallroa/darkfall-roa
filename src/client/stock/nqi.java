// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;

public class nqi
extends nqc {
    private Object bvfl;

    public nqi(nqj nqj2, Object object) {
        super(nqj2);
        this.bvfl = object;
    }

    public nqi(nqi nqi2) {
        super(nqi2.ssr());
    }

    public nqj ssr() {
        return (nqj)this.sqv();
    }

    @Override
    protected final double ssn() {
        double d;
        Field field = this.ssr().bvhe;
        boolean bl = field.isAccessible();
        if (!bl) {
            field.setAccessible(true);
        }
        try {
            d = field.getDouble(this.bvfl);
        }
        catch (Exception exception) {
            assert (false);
            d = 0.0;
        }
        if (!bl) {
            field.setAccessible(false);
        }
        return d;
    }

    @Override
    protected final void ajl(double d) {
        boolean bl;
        Field field;
        block4: {
            field = this.ssr().bvhe;
            bl = field.isAccessible();
            if (!bl) {
                field.setAccessible(true);
            }
            try {
                field.setDouble(this.bvfl, d);
            }
            catch (Exception exception) {
                if (bvhc) break block4;
                throw new AssertionError();
            }
        }
        if (!bl) {
            field.setAccessible(false);
        }
    }
}

