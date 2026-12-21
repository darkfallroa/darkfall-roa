// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import spenefett.util.SFDarkfallConfig;

public class nfg {
    protected static final nhy bsyh = nhy.btjl;
    protected final Map bsyi = new HashMap();
    public final ndh bsyj = new nfh(this);

    public final boolean abs(Object object) {
        assert (object != null);
        ndf ndf2 = this.aae(object.getClass());
        if (ndf2 == null) {
            return false;
        }
        if (SFDarkfallConfig.bpim) {
            try {
                ndf2.aah(object);
            }
            catch (Error error) {}
        } else {
            ndf2.aah(object);
        }
        return true;
    }

    boolean aad(Class clazz) {
        for (Class clazz2 = clazz; clazz2 != null; clazz2 = clazz2.getSuperclass()) {
            if (!this.bsyi.containsKey(clazz2)) continue;
            return true;
        }
        return false;
    }

    private ndf aae(Class clazz) {
        return (ndf)this.bsyi.get(clazz);
    }
}

