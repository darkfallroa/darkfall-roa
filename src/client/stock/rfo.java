// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class rfo {
    private final rfr cmmh;
    private final Map cmmi = new HashMap();
    private boolean cmmj = false;
    private boolean jcl = false;
    private boolean cdpl = false;

    public rfo(rfr rfr2) {
        this.cmmh = rfr2;
    }

    private static String civ(String string) {
        return string == null ? "" : string.toLowerCase(Locale.ROOT);
    }

    public boolean dme() {
        return this.jcl;
    }

    public boolean blf() {
        return this.cmmj;
    }

    public int afe(String string, String string2) {
        Map map2 = (Map)this.cmmi.get(rfo.civ(string));
        Integer n = map2 == null ? null : (Integer)map2.get(string2);
        return n == null ? 0 : n;
    }

    public Map ciz(String string) {
        Map map2 = (Map)this.cmmi.get(rfo.civ(string));
        return map2 == null ? new HashMap() : new HashMap(map2);
    }

    public int aff(String string, String string2) {
        return rfo.aak(this.afe(string, string2), this.cmmh.cie(rfo.civ(string)));
    }

    public static int aak(int n, int[] nArray) {
        if (nArray == null) {
            return 0;
        }
        return n >= nArray[1] ? 2 : (n >= nArray[0] ? 1 : 0);
    }

    private static void aaa(Map map2, String string, String string2, int n) {
        Integer n2;
        HashMap<String, Integer> hashMap = (HashMap<String, Integer>)map2.get(string);
        if (hashMap == null) {
            hashMap = new HashMap<String, Integer>();
            map2.put(string, hashMap);
        }
        hashMap.put(string2, ((n2 = (Integer)hashMap.get(string2)) == null ? 0 : n2) + n);
    }

    public rfq afg(String string, String string2) {
        String string3 = rfo.civ(string);
        int[] nArray = this.cmmh.cie(string3);
        if (nArray == null || string2 == null) {
            return null;
        }
        int n = this.afe(string3, string2);
        rfo.aaa(this.cmmi, string3, string2, 1);
        this.cdpl = true;
        if (!this.jcl) {
            return null;
        }
        int n2 = rfo.aak(n, nArray);
        int n3 = rfo.aak(n + 1, nArray);
        return n3 > n2 ? new rfq(string3, string2, n3) : null;
    }

    public void wpl() {
        if (!this.jcl) {
            this.cmmj = true;
        }
    }

    public void wpm() {
        this.cmmj = false;
    }

    public List acd(Map map2) {
        Object object;
        ArrayList<rfq> arrayList = new ArrayList<rfq>();
        if (this.jcl) {
            return arrayList;
        }
        this.jcl = true;
        this.cmmj = false;
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : this.cmmi.entrySet()) {
            hashMap.put((String)entry.getKey(), new HashMap((Map)entry.getValue()));
        }
        this.cmmi.clear();
        if (map2 != null) {
            for (Map.Entry entry : map2.entrySet()) {
                object = rfo.civ((String)entry.getKey());
                if (this.cmmh.cie((String)object) == null || entry.getValue() == null) continue;
                for (Map.Entry entry2 : ((Map)entry.getValue()).entrySet()) {
                    if (entry2.getValue() == null || (Integer)entry2.getValue() <= 0) continue;
                    rfo.aaa(this.cmmi, (String)object, (String)entry2.getKey(), (Integer)entry2.getValue());
                }
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            object = this.cmmh.cie((String)entry.getKey());
            for (Map.Entry entry2 : ((Map)entry.getValue()).entrySet()) {
                int n = this.afe((String)entry.getKey(), (String)entry2.getKey());
                rfo.aaa(this.cmmi, (String)entry.getKey(), (String)entry2.getKey(), (Integer)entry2.getValue());
                int n2 = rfo.aak(n + (Integer)entry2.getValue(), (int[])object);
                if (n2 <= rfo.aak(n, (int[])object)) continue;
                arrayList.add(new rfq((String)entry.getKey(), (String)entry2.getKey(), n2));
            }
        }
        return arrayList;
    }

    public static boolean abm(String string, boolean bl) {
        if (string == null) {
            return false;
        }
        if ("MALEDICTION".equals(string) || "MENTAL".equals(string)) {
            return true;
        }
        return bl;
    }

    public boolean vqk() {
        return this.cdpl;
    }

    public Map wpn() {
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : this.cmmi.entrySet()) {
            hashMap.put((String)entry.getKey(), new HashMap((Map)entry.getValue()));
        }
        return hashMap;
    }

    public void wpo() {
        this.cdpl = false;
    }
}

