// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;

public class nrz
extends nrt {
    public final Object bvkk;

    public nrz(nsa nsa2, Object object) {
        super(nsa2);
        this.bvkk = object;
    }

    public nrz(nrz nrz2) {
        this(nrz2.suk(), nrz2.bvkk);
    }

    public final nsa suk() {
        return (nsa)this.sqv();
    }

    @Override
    protected final String sug() {
        String string;
        Field field = this.suk().bvkn;
        boolean bl = field.isAccessible();
        if (!bl) {
            field.setAccessible(true);
        }
        try {
            string = (String)field.get(this.bvkk);
        }
        catch (Exception exception) {
            assert (false);
            string = null;
        }
        if (!bl) {
            field.setAccessible(false);
        }
        return string;
    }

    @Override
    protected final void bud(String string) {
        boolean bl;
        Field field;
        block4: {
            field = this.suk().bvkn;
            bl = field.isAccessible();
            if (!bl) {
                field.setAccessible(true);
            }
            try {
                field.set(this.bvkk, string);
            }
            catch (Exception exception) {
                if (bvkl) break block4;
                throw new AssertionError();
            }
        }
        if (!bl) {
            field.setAccessible(false);
        }
    }
}

