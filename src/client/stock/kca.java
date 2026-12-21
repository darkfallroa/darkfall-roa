// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class kca {
    public static final hhq axmy = hhq.akxy;
    private final Map axmz = new HashMap();

    public final void pbf() {
        for (nfq nfq2 : this.axmz.values()) {
            assert (nfq2.saz());
        }
    }

    public final void aaa(boolean bl, ndn ndn2, kcb kcb2) {
        nfq nfq2 = (nfq)this.axmz.get(kcb2);
        if (nfq2 == null) {
            assert (bl);
            nfq2 = new nfq();
            this.axmz.put(kcb2, nfq2);
        }
        nfq2.aaa(bl, ndn2);
    }

    public final void aab(boolean bl, ndn ndn2, int n, Set set2) {
        kcb kcb2 = new kcb(n, set2);
        this.aaa(bl, ndn2, kcb2);
    }

    public final boolean aab(int n, Set set2) {
        if (this.axmz == null) {
            return false;
        }
        kcb kcb2 = new kcb(n, set2);
        nfq nfq2 = (nfq)this.axmz.get(kcb2);
        if (nfq2 == null) {
            return false;
        }
        return nfq2.sbd();
    }
}

