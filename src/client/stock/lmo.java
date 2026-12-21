// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class lmo {
    protected static final llk bdki = llk.bdbh;
    final Map bdkj = new HashMap();
    final Map bdkk = new HashMap();
    public final ndf bdkl = new lmp(this);
    public final lmc bdkm = new lmq(this);

    boolean aaa(lmy lmy2) {
        List list = (List)this.bdkj.get(lmy2.bdlo);
        if (list == null) {
            return false;
        }
        for (lmh lmh2 : list) {
            lmh2.aaa(lmy2.bdlo, lmy2.bdlp);
        }
        return true;
    }

    boolean aaa(lmx lmx2) {
        if (lmx2.bdlm == 0.0f) {
            return false;
        }
        List list = (List)this.bdkk.get(lmx2.bdll);
        if (list == null) {
            return false;
        }
        for (lmg lmg2 : list) {
            lmg2.aaa(lmx2.bdll, lmx2.bdlm);
        }
        return true;
    }
}

