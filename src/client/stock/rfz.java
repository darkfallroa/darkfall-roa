// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public final class rfz {
    private final Map cmnf = new HashMap();
    private boolean jcl = false;
    private boolean cdpl = false;

    private static String civ(String string) {
        return string == null ? "" : string.toLowerCase(Locale.ROOT);
    }

    public boolean aab(String string, int n, String string2, int n2) {
        if (string == null || n <= 0 || string2 == null || string2.isEmpty() || n2 <= 0) {
            return false;
        }
        boolean bl = this.aaa(rfz.civ(string), n, string2, n2, n2);
        this.cdpl |= bl;
        return bl;
    }

    private boolean aaa(String string, Integer n, String string2, int n2, int n3) {
        int[] nArray;
        HashMap<String, int[]> hashMap;
        HashMap hashMap2 = (HashMap)this.cmnf.get(string);
        if (hashMap2 == null) {
            hashMap2 = new HashMap();
            this.cmnf.put(string, hashMap2);
        }
        if ((hashMap = (HashMap<String, int[]>)hashMap2.get(n)) == null) {
            hashMap = new HashMap<String, int[]>();
            hashMap2.put(n, hashMap);
        }
        if ((nArray = (int[])hashMap.get(string2)) == null) {
            hashMap.put(string2, new int[]{n2, n3});
            return true;
        }
        boolean bl = n2 < nArray[0] || n3 > nArray[1];
        nArray[0] = Math.min(nArray[0], n2);
        nArray[1] = Math.max(nArray[1], n3);
        return bl;
    }

    public boolean dme() {
        return this.jcl;
    }

    public void ach(Map map2) {
        if (this.jcl) {
            return;
        }
        this.jcl = true;
        if (map2 == null) {
            return;
        }
        for (Map.Entry entry : map2.entrySet()) {
            for (Map.Entry entry2 : ((Map)entry.getValue()).entrySet()) {
                for (Map.Entry entry3 : ((Map)entry2.getValue()).entrySet()) {
                    this.aaa(rfz.civ((String)entry.getKey()), (Integer)entry2.getKey(), (String)entry3.getKey(), ((int[])entry3.getValue())[0], ((int[])entry3.getValue())[1]);
                }
            }
        }
    }

    public Map cjf(String string) {
        return (Map)this.cmnf.get(rfz.civ(string));
    }

    public boolean vqk() {
        return this.cdpl;
    }

    public Map wpn() {
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : this.cmnf.entrySet()) {
            HashMap hashMap2 = new HashMap();
            for (Map.Entry entry2 : ((Map)entry.getValue()).entrySet()) {
                HashMap<String, int[]> hashMap3 = new HashMap<String, int[]>();
                for (Map.Entry entry3 : ((Map)entry2.getValue()).entrySet()) {
                    hashMap3.put((String)entry3.getKey(), (int[])((int[])entry3.getValue()).clone());
                }
                hashMap2.put((Integer)entry2.getKey(), hashMap3);
            }
            hashMap.put((String)entry.getKey(), hashMap2);
        }
        return hashMap;
    }

    public void wpo() {
        this.cdpl = false;
    }
}

