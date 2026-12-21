// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.IPersistable;
import spenefett.util.IPersistor;
import spenefett.util.SFPersistence;

public abstract class huf
implements IPersistable {
    protected static final hhq aook = hhq.akxy;
    private static final int aool = 0;
    private static final int aoom = 1;
    public static final IPersistor aoon = new hug();

    protected abstract void aaj(SFPersistence var1);

    public abstract boolean aaa(huf var1);

    public final boolean equals(Object object) {
        if (object == null) {
            return false;
        }
        if (object instanceof huf) {
            return this.aaa((huf)object);
        }
        assert (false);
        return false;
    }

    public abstract String moi();

    public abstract boolean moj();

    public final String toString() {
        return null;
    }
}

