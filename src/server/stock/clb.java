// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;

public class clb {
    protected static final djs Out = djs.esX;
    protected final Map dIG = new HashMap();
    public final apl dIH = new aau(this);

    public final boolean G(Object object) {
        assert (object != null);
        aps aps2 = this.b(object.getClass());
        if (aps2 == null) {
            return false;
        }
        if (hip.icW) {
            try {
                aps2.l(object);
            }
            catch (Error error) {}
        } else {
            aps2.l(object);
        }
        return true;
    }

    private boolean a(Class clazz) {
        for (Class clazz2 = clazz; clazz2 != null; clazz2 = clazz2.getSuperclass()) {
            if (!this.dIG.containsKey(clazz2)) continue;
            return true;
        }
        return false;
    }

    private aps b(Class clazz) {
        return (aps)this.dIG.get(clazz);
    }

    static /* synthetic */ boolean a(clb clb2, Class clazz) {
        return clb2.a(clazz);
    }
}

