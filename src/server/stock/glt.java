// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.IPersistable;
import spenefett.util.IPersistor;
import spenefett.util.SFPersistence;

public abstract class glt
implements IPersistable {
    protected static final xr bK = xr.Xf;
    private static final int hss = 0;
    private static final int hst = 1;
    public static final IPersistor Persistor = new cqc();

    protected abstract void h(SFPersistence var1);

    public abstract boolean a(glt var1);

    public final boolean equals(Object object) {
        if (object == null) {
            return false;
        }
        if (object instanceof glt) {
            return this.a((glt)object);
        }
        assert (false);
        return false;
    }

    public abstract String aqY();

    public abstract boolean aqX();

    public final String toString() {
        return null;
    }
}

