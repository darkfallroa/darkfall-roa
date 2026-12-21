// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;

public class nqy
extends nqs {
    private Object bvfl;

    public nqy(nqz nqz2, Object object) {
        super(nqz2);
        this.bvfl = object;
    }

    public nqy(nqy nqy2) {
        super(nqy2.sth());
    }

    public nqz sth() {
        return (nqz)this.sqv();
    }

    @Override
    protected final float stc() {
        float f;
        Field field = this.sth().bvik;
        boolean bl = field.isAccessible();
        if (!bl) {
            field.setAccessible(true);
        }
        try {
            f = field.getFloat(this.bvfl);
        }
        catch (Exception exception) {
            assert (false);
            f = 0.0f;
        }
        if (!bl) {
            field.setAccessible(false);
        }
        return f;
    }

    @Override
    protected final void ays(float f) {
        boolean bl;
        Field field;
        block4: {
            field = this.sth().bvik;
            bl = field.isAccessible();
            if (!bl) {
                field.setAccessible(true);
            }
            try {
                field.setFloat(this.bvfl, f);
            }
            catch (Exception exception) {
                if (bvii) break block4;
                throw new AssertionError();
            }
        }
        if (!bl) {
            field.setAccessible(false);
        }
    }
}

