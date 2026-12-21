// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;

public class bbd
extends bwk {
    private Object jC;

    public bbd(jeo jeo2, Object object) {
        super(jeo2);
        this.jC = object;
    }

    public bbd(bbd bbd2) {
        super(bbd2.HM());
    }

    public jeo HM() {
        return (jeo)this.bLE();
    }

    @Override
    protected final long HN() {
        long l2;
        Field field = this.HM().tE;
        boolean bl2 = field.isAccessible();
        if (!bl2) {
            field.setAccessible(true);
        }
        try {
            l2 = field.getLong(this.jC);
        }
        catch (Exception exception) {
            assert (false);
            l2 = 0L;
        }
        if (!bl2) {
            field.setAccessible(false);
        }
        return l2;
    }

    @Override
    protected final void f(long l2) {
        boolean bl2;
        Field field;
        block4: {
            field = this.HM().tE;
            bl2 = field.isAccessible();
            if (!bl2) {
                field.setAccessible(true);
            }
            try {
                field.setLong(this.jC, l2);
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

