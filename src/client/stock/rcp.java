// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedHashMap;
import java.util.Map;

public final class rcp {
    private final Map cljd = new LinkedHashMap();

    public void aaj(int n, int[] nArray) {
        if (n <= 0) {
            return;
        }
        this.cljd.put(n, nArray == null ? new int[]{} : (int[])nArray.clone());
        if (this.cljd.size() > 256) {
            this.cljd.remove(this.cljd.keySet().iterator().next());
        }
    }

    public int[] esr(int n) {
        int[] nArray = (int[])this.cljd.get(n);
        return nArray == null ? new int[]{} : (int[])nArray.clone();
    }

    public void ess(int n) {
        this.cljd.remove(n);
    }
}

