// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class qyr {
    private final Map clez = new LinkedHashMap();
    private final Map clfb = new TreeMap(String.CASE_INSENSITIVE_ORDER);
    private boolean clfd = false;
    public static final String clfe = "";
    public static final int clgf = -1;
    public static final int clgg = 36;

    public void aaa(String string, int n, String[] stringArray) {
        if (string == null || n <= 0) {
            return;
        }
        LinkedHashMap<String, reh> linkedHashMap = (LinkedHashMap<String, reh>)this.clez.get(string);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<String, reh>();
            this.clez.put(string, linkedHashMap);
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        if (stringArray != null) {
            for (String string2 : stringArray) {
                if (string2 == null || string2.trim().isEmpty() || arrayList.contains(string2.trim())) continue;
                arrayList.add(string2.trim());
            }
        }
        for (String string3 : arrayList) {
            this.clfb.put(string3, Boolean.TRUE);
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        Collections.sort(arrayList2, String.CASE_INSENSITIVE_ORDER);
        String string4 = String.join((CharSequence)"\u0001", arrayList2).toLowerCase();
        reh reh2 = (reh)linkedHashMap.get(string4);
        if (reh2 == null) {
            reh2 = new reh(arrayList2);
            linkedHashMap.put(string4, reh2);
        }
        reh2.clih += n;
    }

    public List wlq() {
        return new ArrayList(this.clfb.keySet());
    }

    public List wlr() {
        return new ArrayList(this.clez.keySet());
    }

    public void bmi(boolean bl) {
        this.clfd = bl;
    }

    public int aew(String string, String string2) {
        Map map2 = (Map)this.clez.get(string2);
        if (map2 == null || string == null) {
            return 0;
        }
        int n = 0;
        int n2 = 0;
        int n3 = new ArrayList(this.clez.keySet()).indexOf(string2);
        for (reh reh2 : map2.values()) {
            int n4 = reh2.clhl.size();
            for (int i = 0; i < n4; ++i) {
                if (!((String)reh2.clhl.get(i)).equalsIgnoreCase(string)) continue;
                n += reh2.clih / n4;
                if (!this.clfd) continue;
                n += qyr.aaa(reh2.clih % n4, n4, true, n3 + n2)[i];
            }
            ++n2;
        }
        return n;
    }

    public int cif(String string) {
        Map map2 = (Map)this.clez.get(string);
        if (map2 == null) {
            return 0;
        }
        int n = 0;
        for (reh reh2 : map2.values()) {
            n += reh2.clhl.isEmpty() ? reh2.clih : (this.clfd ? 0 : reh2.clih % reh2.clhl.size());
        }
        return n;
    }

    public static int[] aaa(int n, int n2, boolean bl, int n3) {
        int n4;
        if (n2 <= 0) {
            return new int[0];
        }
        int[] nArray = new int[n2];
        int n5 = Math.max(0, n) / n2;
        for (n4 = 0; n4 < n2; ++n4) {
            nArray[n4] = n5;
        }
        if (bl) {
            n4 = Math.max(0, n) % n2;
            int n6 = (n3 % n2 + n2) % n2;
            for (int i = 0; i < n4; ++i) {
                int n7 = (n6 + i) % n2;
                nArray[n7] = nArray[n7] + 1;
            }
        }
        return nArray;
    }

    public static rcc aaa(Map map2, int n, boolean bl) {
        ArrayList<String> arrayList = new ArrayList<String>();
        ArrayList<Integer> arrayList2 = new ArrayList<Integer>();
        ArrayList<Integer> arrayList3 = new ArrayList<Integer>();
        if (n > 0 && map2 != null) {
            int n2 = 0;
            for (Map.Entry entry : map2.entrySet()) {
                int n3 = entry.getValue() == null ? 0 : (Integer)entry.getValue();
                int[] nArray = qyr.aaa(n3, n, bl, n2);
                if (bl) {
                    n2 = (n2 + Math.max(0, n3) % n) % n;
                }
                for (int i = 0; i < n; ++i) {
                    if (nArray[i] <= 0) continue;
                    arrayList.add((String)entry.getKey());
                    arrayList2.add(i);
                    arrayList3.add(nArray[i]);
                }
            }
        }
        return new rcc(arrayList, arrayList2, arrayList3);
    }

    public static boolean aaa(String[] stringArray, int[] nArray) {
        for (int i = 0; stringArray != null && nArray != null && i < stringArray.length && i < nArray.length; ++i) {
            if (!clfe.equals(stringArray[i]) || nArray[i] != -1) continue;
            return true;
        }
        return false;
    }

    public static rcc aaa(String[] stringArray, int[] nArray, int[] nArray2, Map map2, int n, boolean bl) {
        Object object;
        ArrayList<String> arrayList = new ArrayList<String>();
        ArrayList<Integer> arrayList2 = new ArrayList<Integer>();
        ArrayList<Integer> arrayList3 = new ArrayList<Integer>();
        HashMap<String, Integer> hashMap = new HashMap<String, Integer>();
        for (int i = 0; stringArray != null && nArray != null && nArray2 != null && i < stringArray.length && i < nArray.length && i < nArray2.length; ++i) {
            arrayList.add(stringArray[i]);
            arrayList2.add(nArray[i]);
            arrayList3.add(nArray2[i]);
            if (stringArray[i] == null || stringArray[i].isEmpty() || nArray[i] < 0 || nArray2[i] <= 0) continue;
            object = (Integer)hashMap.get(stringArray[i]);
            hashMap.put(stringArray[i], (object == null ? 0 : (Integer)object) + nArray2[i]);
        }
        if (n > 0 && map2 != null) {
            LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<String, Integer>();
            for (Map.Entry entry : map2.entrySet()) {
                Integer n2;
                int n3 = entry.getValue() == null ? 0 : (Integer)entry.getValue();
                int n4 = n3 - ((n2 = (Integer)hashMap.get(entry.getKey())) == null ? 0 : n2);
                if (n4 <= 0) continue;
                linkedHashMap.put((String)entry.getKey(), n4);
            }
            object = qyr.aaa(linkedHashMap, n, bl);
            for (int i = 0; i < ((rcc)object).clgh.length; ++i) {
                arrayList.add(((rcc)object).clgh[i]);
                arrayList2.add(((rcc)object).clhk[i]);
                arrayList3.add(((rcc)object).btpr[i]);
            }
        }
        return new rcc(arrayList, arrayList2, arrayList3);
    }

    public static String aex(String string, String string2) {
        String string3;
        StringBuilder stringBuilder = new StringBuilder();
        if (string != null) {
            for (int i = 0; i < string.length(); ++i) {
                char c = string.charAt(i);
                if (c < ' ' || c > '~' || c == ' ' && (stringBuilder.length() == 0 || stringBuilder.charAt(stringBuilder.length() - 1) == ' ')) continue;
                stringBuilder.append(c);
            }
        }
        if ((string3 = stringBuilder.toString().trim()).length() > 36) {
            string3 = string3.substring(0, 36).trim();
        }
        return string3.isEmpty() ? string2 : string3;
    }

    public boolean isEmpty() {
        return this.clfb.isEmpty();
    }

    public static int[] aag(int[] nArray, int n) {
        int[] nArray2 = new int[nArray.length];
        long l = 0L;
        for (int n2 : nArray) {
            l += (long)Math.max(0, n2);
        }
        if (l == 0L || n <= 0) {
            return nArray2;
        }
        if ((long)n >= l) {
            for (int i = 0; i < nArray.length; ++i) {
                nArray2[i] = Math.max(0, nArray[i]);
            }
            return nArray2;
        }
        for (int i = 0; i < nArray.length; ++i) {
            nArray2[i] = (int)((long)Math.max(0, nArray[i]) * (long)n / l);
        }
        return nArray2;
    }

    public static int[] aah(int[] nArray, int n) {
        int[] nArray2 = new int[nArray.length];
        int n2 = Math.max(0, n);
        for (int i = 0; i < nArray.length && n2 > 0; ++i) {
            int n3 = Math.min(nArray[i], n2);
            if (n3 <= 0) continue;
            nArray2[i] = n3;
            int n4 = i;
            nArray[n4] = nArray[n4] - n3;
            n2 -= n3;
        }
        return nArray2;
    }
}

