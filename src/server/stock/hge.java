// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;

public class hge
extends lqt {
    public final Object jC;

    public hge(alg alg2, Object object) {
        super(alg2);
        this.jC = object;
    }

    public hge(hge hge2) {
        this(hge2.bpz(), hge2.jC);
    }

    public final alg bpz() {
        return (alg)this.bLE();
    }

    @Override
    protected final boolean ajN() {
        boolean bl2;
        Field field = this.bpz().tE;
        boolean bl3 = field.isAccessible();
        if (!bl3) {
            field.setAccessible(true);
        }
        try {
            bl2 = field.getBoolean(this.jC);
        }
        catch (Exception exception) {
            assert (false);
            bl2 = false;
        }
        if (!bl3) {
            field.setAccessible(false);
        }
        return bl2;
    }

    @Override
    protected final void eT(boolean bl2) {
        boolean bl3;
        Field field;
        block4: {
            field = this.bpz().tE;
            bl3 = field.isAccessible();
            if (!bl3) {
                field.setAccessible(true);
            }
            try {
                field.setBoolean(this.jC, bl2);
            }
            catch (Exception exception) {
                if (s) break block4;
                throw new AssertionError();
            }
        }
        if (!bl3) {
            field.setAccessible(false);
        }
    }
}

