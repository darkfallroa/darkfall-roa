// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;

public class lzb
extends jt {
    private Object jC;

    public lzb(pn pn2, Object object) {
        super(pn2);
        this.jC = object;
    }

    public lzb(lzb lzb2) {
        super(lzb2.csj());
    }

    public pn csj() {
        return (pn)this.bLE();
    }

    @Override
    protected final Enum gN() {
        Enum enum_;
        Field field = this.csj().tE;
        boolean bl2 = field.isAccessible();
        if (!bl2) {
            field.setAccessible(true);
        }
        try {
            enum_ = (Enum)field.get(this.jC);
        }
        catch (Exception exception) {
            assert (false);
            enum_ = null;
        }
        if (!bl2) {
            field.setAccessible(false);
        }
        return enum_;
    }

    @Override
    protected final void b(Enum enum_) {
        boolean bl2;
        Field field;
        block4: {
            field = this.csj().tE;
            bl2 = field.isAccessible();
            if (!bl2) {
                field.setAccessible(true);
            }
            try {
                field.set(this.jC, enum_);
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

