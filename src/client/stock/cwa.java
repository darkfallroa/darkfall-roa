// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;

public class cwa {
    private Map rzn = ner.rzk();

    public boolean bkr(int n) {
        return this.rzn.containsKey(n);
    }

    public int bkp(int n) {
        for (Map.Entry entry : this.rzn.entrySet()) {
            for (Integer n2 : (List)entry.getValue()) {
                if (n2 != n) continue;
                return (Integer)entry.getKey();
            }
        }
        return -1;
    }

    public int bks(int n) {
        assert (this.bkr(n));
        if (!this.bkr(n)) {
            return -1;
        }
        List list = (List)this.rzn.get(n);
        double d = Math.random();
        double d2 = list.size();
        double d3 = d * d2;
        int n2 = (int)d3;
        n2 = nhd.aad(n2, 0, list.size() - 1);
        return (Integer)list.get(n2);
    }

    public void aai(int n, List list) {
        assert (!this.rzn.containsKey(n));
        this.rzn.put(n, list);
    }

    public final Map hkf() {
        return this.rzn;
    }

    public final void aas(Map map2) {
        this.rzn = map2;
    }
}

