// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;

public class fp
extends bnf {
    private Object jC;

    public fp(gmr gmr2, Object object) {
        super(gmr2);
        this.jC = object;
    }

    public fp(fp fp2) {
        super(fp2.dV());
    }

    public gmr dV() {
        return (gmr)this.bLE();
    }

    @Override
    protected final double dW() {
        double d2;
        Field field = this.dV().tE;
        boolean bl2 = field.isAccessible();
        if (!bl2) {
            field.setAccessible(true);
        }
        try {
            d2 = field.getDouble(this.jC);
        }
        catch (Exception exception) {
            assert (false);
            d2 = 0.0;
        }
        if (!bl2) {
            field.setAccessible(false);
        }
        return d2;
    }

    @Override
    protected final void h(double d2) {
        boolean bl2;
        Field field;
        block4: {
            field = this.dV().tE;
            bl2 = field.isAccessible();
            if (!bl2) {
                field.setAccessible(true);
            }
            try {
                field.setDouble(this.jC, d2);
            }
            catch (Exception exception) {
                if (s) break block4;
                throw new AssertionError();
            }
        }
        if (!bl2) {
            field.setAccessible(false);
        }
    }
}

