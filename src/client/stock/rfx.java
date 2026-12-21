// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

public final class rfx {
    private static final int cmnb = 3;
    private static final int cmnc = 4;
    private static final int cmnd = 5;
    public static final int cmne = -1;

    private rfx() {
    }

    public static Map aaa(List list, float f, float f2, rfy rfy2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list != null) {
            for (Object e : list) {
                if (e instanceof dea) {
                    rfx.aaa(linkedHashMap, (dea)e, rfy2, f2);
                    continue;
                }
                if (!(e instanceof List)) continue;
                for (Map.Entry entry : (List)e) {
                    if (!(entry instanceof dea)) continue;
                    rfx.aaa(linkedHashMap, (dea)((Object)entry), rfy2, f2);
                }
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        float f3 = Math.max(0.0f, Math.min(1.0f, f));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            float f4 = (1.0f - ((Float)entry.getValue()).floatValue()) * f3;
            if (!(f4 > 0.0f)) continue;
            linkedHashMap2.put((Integer)entry.getKey(), Float.valueOf(f4));
        }
        return linkedHashMap2;
    }

    private static void aaa(Map map2, dea dea2, rfy rfy2, float f) {
        rfx.aaa(map2, dea2, -1.0f, rfy2, f);
    }

    private static void aaa(Map map2, dea dea2, float f, rfy rfy2, float f2) {
        float f3;
        int n = dea2.ResourceType;
        if (n <= 0 || f < 0.0f && !(dea2.Probability > 0.0f)) {
            return;
        }
        float f4 = f3 = f < 0.0f ? Math.min(1.0f, dea2.Probability) : f;
        if (!rfy2.egc(n)) {
            float f5 = rfy2.dkm(n) ? f3 * f2 : f3;
            Float f6 = (Float)map2.get(n);
            map2.put(n, Float.valueOf((f6 == null ? 1.0f : f6.floatValue()) * (1.0f - f5)));
        }
        if (dea2.uaq != null) {
            for (dea dea3 : dea2.uaq) {
                if (dea3 == null) continue;
                rfx.aaa(map2, dea3, f3, rfy2, f2);
            }
        }
    }

    public static Map aaf(Map map2, Map map3) {
        LinkedHashMap<Integer, Float> linkedHashMap = new LinkedHashMap<Integer, Float>(map2);
        for (Map.Entry entry : map3.entrySet()) {
            Float f = (Float)linkedHashMap.get(entry.getKey());
            float f2 = f == null ? ((Float)entry.getValue()).floatValue() : 1.0f - (1.0f - f.floatValue()) * (1.0f - ((Float)entry.getValue()).floatValue());
            linkedHashMap.put((Integer)entry.getKey(), Float.valueOf(f2));
        }
        return linkedHashMap;
    }

    public static int aaa(float f, boolean bl, float f2, float f3, float f4) {
        if (bl || f < f2) {
            return 0;
        }
        if (f >= f3) {
            return 3;
        }
        if (f >= f4) {
            return 4;
        }
        return 5;
    }

    public static int ewa(int n) {
        return n >= 3 ? n - 3 + 1 : 0;
    }

    public static List aae(Map map2, int n) {
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (Map.Entry entry : map2.entrySet()) {
            if ((Integer)entry.getValue() <= 0) continue;
            arrayList.add((Integer)entry.getKey());
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static String aaf(Map map2, int n) {
        StringBuilder stringBuilder = new StringBuilder();
        for (Integer n2 : rfx.aae(map2, n)) {
            int n3 = n >= 3 ? rfx.ewa((Integer)map2.get(n2)) : 0;
            stringBuilder.append(stringBuilder.length() == 0 ? "" : ";").append(n2).append(":-1:-1:").append(n3);
        }
        return stringBuilder.toString();
    }

    public static Map aaj(List list, List list2) {
        HashMap hashMap = new HashMap();
        rfx.aaa(list, "c", hashMap);
        rfx.aaa(list2, "p", hashMap);
        HashMap<Integer, String> hashMap2 = new HashMap<Integer, String>();
        for (Map.Entry entry : hashMap.entrySet()) {
            Collections.sort((List)entry.getValue());
            hashMap2.put((Integer)entry.getKey(), Integer.toHexString(String.join((CharSequence)";", (Iterable)entry.getValue()).hashCode()));
        }
        return hashMap2;
    }

    private static void aaa(List list, String string, Map map2) {
        if (list == null) {
            return;
        }
        for (Object e : list) {
            if (e instanceof dea) {
                rfx.aaa((dea)e, string, map2);
                continue;
            }
            if (!(e instanceof List)) continue;
            rfx.aaa((List)e, string, map2);
        }
    }

    /*
     * WARNING - void declaration
     */
    private static void aaa(dea dea2, String string, Map map2) {
        if (dea2.ResourceType > 0) {
            void var3_5;
            List object = (List)map2.get(dea2.ResourceType);
            if (object == null) {
                ArrayList arrayList = new ArrayList();
                map2.put(dea2.ResourceType, arrayList);
            }
            var3_5.add(string + ":" + dea2.gjm + ":" + dea2.ngo + ":" + dea2.ngp);
        }
        if (dea2.uaq != null) {
            for (dea dea3 : dea2.uaq) {
                if (dea3 == null) continue;
                rfx.aaa(dea3, string, map2);
            }
        }
    }

    public static Map aag(Map map2, Map map3) {
        LinkedHashMap<Integer, int[]> linkedHashMap = new LinkedHashMap<Integer, int[]>();
        for (Map.Entry entry : map2.entrySet()) {
            linkedHashMap.put((Integer)entry.getKey(), (int[])((int[])entry.getValue()).clone());
        }
        if (map3 == null) {
            return linkedHashMap;
        }
        for (Map.Entry entry : map3.entrySet()) {
            int[] nArray = (int[])linkedHashMap.get(entry.getKey());
            if (nArray == null) {
                nArray = new int[]{-1, -1, -1};
                linkedHashMap.put((Integer)entry.getKey(), nArray);
            }
            nArray[0] = ((int[])entry.getValue())[0];
            nArray[1] = ((int[])entry.getValue())[1];
        }
        return linkedHashMap;
    }

    public static List aak(List list, List list2) {
        LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet<Integer>();
        for (List list3 : Arrays.asList(list, list2)) {
            if (list3 == null) continue;
            for (Object e : list3) {
                if (!(e instanceof rng) || ((rng)e).cond <= 0) continue;
                linkedHashSet.add(((rng)e).cond);
            }
        }
        return new ArrayList(linkedHashSet);
    }

    public static Map aaa(Map map2, List list) {
        LinkedHashMap<Integer, int[]> linkedHashMap = new LinkedHashMap<Integer, int[]>(map2);
        for (Integer n : list) {
            if (linkedHashMap.containsKey(n)) continue;
            linkedHashMap.put(n, new int[]{-1, -1, -1});
        }
        return linkedHashMap;
    }

    public static String acf(Map map2) {
        StringBuilder stringBuilder = new StringBuilder();
        for (Map.Entry entry : map2.entrySet()) {
            stringBuilder.append(stringBuilder.length() == 0 ? "" : ";").append(entry.getKey()).append(':').append(((int[])entry.getValue())[0]).append(':').append(((int[])entry.getValue())[1]).append(':').append(((int[])entry.getValue())[2]);
        }
        return stringBuilder.toString();
    }

    public static String acg(Map map2) {
        StringBuilder stringBuilder = new StringBuilder();
        for (Map.Entry entry : map2.entrySet()) {
            stringBuilder.append(stringBuilder.length() == 0 ? "" : ",").append(entry.getKey());
            if (((int[])entry.getValue())[0] < 0) continue;
            stringBuilder.append(':').append(((int[])entry.getValue())[0]).append(':').append(((int[])entry.getValue())[1]);
        }
        return stringBuilder.toString();
    }

    public static Map cjd(String string) {
        LinkedHashMap<Integer, int[]> linkedHashMap = new LinkedHashMap<Integer, int[]>();
        if (string == null || string.isEmpty()) {
            return linkedHashMap;
        }
        for (String string2 : string.split(",")) {
            String[] stringArray = string2.split(":");
            try {
                int n = Integer.parseInt(stringArray[0].trim());
                if (n <= 0) continue;
                if (stringArray.length == 3) {
                    linkedHashMap.put(n, new int[]{Integer.parseInt(stringArray[1]), Integer.parseInt(stringArray[2])});
                    continue;
                }
                if (stringArray.length != 1) continue;
                linkedHashMap.put(n, new int[]{-1, -1});
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        return linkedHashMap;
    }

    public static int aac(int[] nArray, int[] nArray2) {
        boolean bl;
        boolean bl2 = nArray[0] < 0;
        boolean bl3 = bl = nArray2[0] < 0;
        if (bl2 || bl) {
            return bl2 == bl ? 0 : (bl2 ? 1 : -1);
        }
        if (nArray[1] != nArray2[1]) {
            return nArray2[1] - nArray[1];
        }
        return nArray2[0] - nArray[0];
    }

    public static Map cje(String string) {
        LinkedHashMap<Integer, int[]> linkedHashMap = new LinkedHashMap<Integer, int[]>();
        if (string == null || string.isEmpty()) {
            return linkedHashMap;
        }
        for (String string2 : string.split(";")) {
            String[] stringArray = string2.split(":");
            if (stringArray.length != 4) continue;
            try {
                int n = Integer.parseInt(stringArray[0]);
                if (n <= 0) continue;
                linkedHashMap.put(n, new int[]{Integer.parseInt(stringArray[1]), Integer.parseInt(stringArray[2]), Integer.parseInt(stringArray[3])});
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        return linkedHashMap;
    }
}

