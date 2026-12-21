// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;

public class nrg
extends nra {
    private Object bvfl;

    public nrg(nrh nrh2, Object object) {
        super(nrh2);
        this.bvfl = object;
    }

    public nrg(nrg nrg2) {
        super(nrg2.sts());
    }

    public nrh sts() {
        return (nrh)this.sqv();
    }

    @Override
    protected final int stm() {
        int n;
        Field field = this.sts().bvjb;
        boolean bl = field.isAccessible();
        if (!bl) {
            field.setAccessible(true);
        }
        try {
            n = field.getInt(this.bvfl);
        }
        catch (Exception exception) {
            assert (false);
            n = 0;
        }
        if (!bl) {
            field.setAccessible(false);
        }
        return n;
    }

    @Override
    protected final void eai(int n) {
        boolean bl;
        Field field;
        block4: {
            field = this.sts().bvjb;
            bl = field.isAccessible();
            if (!bl) {
                field.setAccessible(true);
            }
            try {
                field.setInt(this.bvfl, n);
            }
            catch (Exception exception) {
                if (bviz) break block4;
                throw new AssertionError();
            }
        }
        if (!bl) {
            field.setAccessible(false);
        }
    }
}

