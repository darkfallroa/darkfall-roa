// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;

public class bry {
    private Map cOk = kvs.cgz();

    public boolean ja(int n2) {
        return this.cOk.containsKey(n2);
    }

    public int jb(int n2) {
        for (Map.Entry entry : this.cOk.entrySet()) {
            for (Integer n3 : (List)entry.getValue()) {
                if (n3 != n2) continue;
                return (Integer)entry.getKey();
            }
        }
        return -1;
    }

    public int jc(int n2) {
        assert (this.ja(n2));
        if (!this.ja(n2)) {
            return -1;
        }
        List list = (List)this.cOk.get(n2);
        double d2 = Math.random();
        double d3 = list.size();
        double d4 = d2 * d3;
        int n3 = (int)d4;
        n3 = izc.w(n3, 0, list.size() - 1);
        return (Integer)list.get(n3);
    }

    public void c(int n2, List list) {
        assert (!this.cOk.containsKey(n2));
        this.cOk.put(n2, list);
    }

    public final Map VM() {
        return this.cOk;
    }

    public final void f(Map map2) {
        this.cOk = map2;
    }
}

