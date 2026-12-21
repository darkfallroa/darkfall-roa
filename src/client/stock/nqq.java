// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;

public class nqq
extends nqk {
    private Object bvfl;

    public nqq(nqr nqr2, Object object) {
        super(nqr2);
        this.bvfl = object;
    }

    public nqq(nqq nqq2) {
        super(nqq2.ssz());
    }

    public nqr ssz() {
        return (nqr)this.sqv();
    }

    @Override
    protected final ndw ssu() {
        ndw ndw2;
        Field field = this.ssz().bvhu;
        boolean bl = field.isAccessible();
        if (!bl) {
            field.setAccessible(true);
        }
        try {
            ndw2 = (ndw)field.get(this.bvfl);
        }
        catch (Exception exception) {
            assert (false);
            ndw2 = null;
        }
        if (!bl) {
            field.setAccessible(false);
        }
        return ndw2;
    }

    @Override
    protected final void aab(ndw ndw2) {
        boolean bl;
        Field field;
        block4: {
            field = this.ssz().bvhu;
            bl = field.isAccessible();
            if (!bl) {
                field.setAccessible(true);
            }
            try {
                field.set(this.bvfl, ndw2);
            }
            catch (Exception exception) {
                if (bvhs) break block4;
                throw new AssertionError();
            }
        }
        if (!bl) {
            field.setAccessible(false);
        }
    }
}

