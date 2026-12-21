// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;

public class fqg
extends iqv {
    private Object jC;

    public fqg(me me2, Object object) {
        super(me2);
        this.jC = object;
    }

    public fqg(fqg fqg2) {
        super(fqg2.aST());
    }

    public me aST() {
        return (me)this.bLE();
    }

    @Override
    protected final float apL() {
        float f2;
        Field field = this.aST().tE;
        boolean bl2 = field.isAccessible();
        if (!bl2) {
            field.setAccessible(true);
        }
        try {
            f2 = field.getFloat(this.jC);
        }
        catch (Exception exception) {
            assert (false);
            f2 = 0.0f;
        }
        if (!bl2) {
            field.setAccessible(false);
        }
        return f2;
    }

    @Override
    protected final void eP(float f2) {
        boolean bl2;
        Field field;
        block4: {
            field = this.aST().tE;
            bl2 = field.isAccessible();
            if (!bl2) {
                field.setAccessible(true);
            }
            try {
                field.setFloat(this.jC, f2);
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

