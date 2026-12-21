// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;

public class lcw
extends bk {
    private Object jC;

    public lcw(htw htw2, Object object) {
        super(htw2);
        this.jC = object;
    }

    public lcw(lcw lcw2) {
        super(lcw2.cku());
    }

    public htw cku() {
        return (htw)this.bLE();
    }

    @Override
    protected final int aw() {
        int n2;
        Field field = this.cku().tE;
        boolean bl2 = field.isAccessible();
        if (!bl2) {
            field.setAccessible(true);
        }
        try {
            n2 = field.getInt(this.jC);
        }
        catch (Exception exception) {
            assert (false);
            n2 = 0;
        }
        if (!bl2) {
            field.setAccessible(false);
        }
        return n2;
    }

    @Override
    protected final void n(int n2) {
        boolean bl2;
        Field field;
        block4: {
            field = this.cku().tE;
            bl2 = field.isAccessible();
            if (!bl2) {
                field.setAccessible(true);
            }
            try {
                field.setInt(this.jC, n2);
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

