// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;

public class nqa
extends npu {
    public final Object bvgm;

    public nqa(nqb nqb2, Object object) {
        super(nqb2);
        this.bvgm = object;
    }

    public nqa(nqa nqa2) {
        this(nqa2.ssk(), nqa2.bvgm);
    }

    public final nqb ssk() {
        return (nqb)this.sqv();
    }

    @Override
    protected final boolean ssg() {
        boolean bl;
        Field field = this.ssk().bvgp;
        boolean bl2 = field.isAccessible();
        if (!bl2) {
            field.setAccessible(true);
        }
        try {
            bl = field.getBoolean(this.bvgm);
        }
        catch (Exception exception) {
            assert (false);
            bl = false;
        }
        if (!bl2) {
            field.setAccessible(false);
        }
        return bl;
    }

    @Override
    protected final void bqf(boolean bl) {
        boolean bl2;
        Field field;
        block4: {
            field = this.ssk().bvgp;
            bl2 = field.isAccessible();
            if (!bl2) {
                field.setAccessible(true);
            }
            try {
                field.setBoolean(this.bvgm, bl);
            }
            catch (Exception exception) {
                if (bvgn) break block4;
                throw new AssertionError();
            }
        }
        if (!bl2) {
            field.setAccessible(false);
        }
    }
}

