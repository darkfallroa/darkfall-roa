// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class kbt {
    public static final xr bK = xr.Xf;
    private final Map jYP = new HashMap();

    public final void cleanup() {
        for (dsp dsp2 : this.jYP.values()) {
            assert (dsp2.isEmpty());
        }
    }

    public final void a(boolean bl2, kii kii2, iw iw2) {
        dsp dsp2 = (dsp)this.jYP.get(iw2);
        if (dsp2 == null) {
            assert (bl2);
            dsp2 = new dsp();
            this.jYP.put(iw2, dsp2);
        }
        dsp2.a(bl2, kii2);
    }

    public final void a(boolean bl2, kii kii2, int n2, Set set) {
        iw iw2 = new iw(n2, set);
        this.a(bl2, kii2, iw2);
    }

    public final boolean a(int n2, Set set) {
        if (this.jYP == null) {
            return false;
        }
        iw iw2 = new iw(n2, set);
        dsp dsp2 = (dsp)this.jYP.get(iw2);
        if (dsp2 == null) {
            return false;
        }
        return dsp2.aud();
    }
}

