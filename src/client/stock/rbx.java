// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedHashMap;
import java.util.Map;

public final class rbx {
    public static final int cldu = 8;
    public static final int cldv = -1;
    private static final int cldw = -10;
    private static final int cldx = -1000;
    public static final int cpkf = -500;
    public static final int cpkg = -501;

    private rbx() {
    }

    public static int esa(int n) {
        return -10 - n;
    }

    public static int esb(int n) {
        int n2 = -10 - n;
        return n2 >= 0 && n2 < 8 ? n2 : -1;
    }

    public static int esc(int n) {
        return -1000 - n;
    }

    public static int esd(int n) {
        return n <= -1000 ? -1000 - n : -1;
    }

    public static boolean ese(int n) {
        return n < 0;
    }

    public static boolean adv(int[] nArray) {
        if (nArray == null) {
            return false;
        }
        for (int i = 0; i < nArray.length; ++i) {
            if (nArray[i] != -1) continue;
            return true;
        }
        return false;
    }

    public static rby aaa(int n, int[] nArray, Map map2) {
        return rbx.aaa(n, nArray, map2, null);
    }

    public static rby aaa(int n, int[] nArray, Map map2, Map map3) {
        Map.Entry entry22;
        int n2;
        int n3 = 0;
        if (nArray != null) {
            for (n2 = 0; n2 < nArray.length && n2 < 8; ++n2) {
                if (nArray[n2] == 0) continue;
                ++n3;
            }
        }
        n2 = 0;
        if (map2 != null) {
            for (Map.Entry entry22 : map2.entrySet()) {
                if (entry22.getKey() == null || entry22.getValue() == null || ((Float)entry22.getValue()).floatValue() == 0.0f) continue;
                ++n2;
            }
        }
        int n4 = 0;
        if (map3 != null) {
            for (Map.Entry object2 : map3.entrySet()) {
                if (object2.getKey() == null || object2.getValue() == null) continue;
                n4 += 2;
            }
        }
        entry22 = (Map.Entry)new int[1 + n3 + n2 + n4];
        float[] fArray = new float[((Object)entry22).length];
        int n5 = 0;
        entry22[n5] = -1;
        fArray[n5] = n;
        ++n5;
        if (nArray != null) {
            for (int i = 0; i < nArray.length && i < 8; ++i) {
                if (nArray[i] == 0) continue;
                entry22[n5] = rbx.esa(i);
                fArray[n5] = nArray[i];
                ++n5;
            }
        }
        if (map2 != null) {
            for (Map.Entry entry : map2.entrySet()) {
                if (entry.getKey() == null || entry.getValue() == null || ((Float)entry.getValue()).floatValue() == 0.0f) continue;
                entry22[n5] = rbx.esc((Integer)entry.getKey());
                fArray[n5] = ((Float)entry.getValue()).floatValue();
                ++n5;
            }
        }
        if (map3 != null) {
            for (Map.Entry entry : map3.entrySet()) {
                if (entry.getKey() == null || entry.getValue() == null) continue;
                entry22[n5] = -500;
                fArray[n5] = ((Integer)entry.getKey()).intValue();
                entry22[++n5] = -501;
                fArray[n5] = Math.max(0, (Integer)entry.getValue());
                ++n5;
            }
        }
        return new rby((int[])entry22, fArray);
    }

    public static rbz aab(int[] nArray, float[] fArray) {
        if (nArray == null || fArray == null || nArray.length != fArray.length) {
            return null;
        }
        if (!rbx.adv(nArray)) {
            return null;
        }
        int n = -1;
        int[] nArray2 = new int[8];
        LinkedHashMap<Integer, Float> linkedHashMap = new LinkedHashMap<Integer, Float>();
        LinkedHashMap<Integer, Integer> linkedHashMap2 = new LinkedHashMap<Integer, Integer>();
        int n2 = -1;
        for (int i = 0; i < nArray.length; ++i) {
            int n3 = nArray[i];
            if (n3 == -1) {
                n = Math.round(fArray[i]);
                continue;
            }
            if (n3 == -500) {
                n2 = Math.round(fArray[i]);
                continue;
            }
            if (n3 == -501) {
                if (n2 >= 0) {
                    linkedHashMap2.put(n2, Math.round(fArray[i]));
                }
                n2 = -1;
                continue;
            }
            int n4 = rbx.esb(n3);
            if (n4 >= 0) {
                nArray2[n4] = Math.round(fArray[i]);
                continue;
            }
            int n5 = rbx.esd(n3);
            if (n5 < 0) continue;
            linkedHashMap.put(n5, Float.valueOf(fArray[i]));
        }
        return new rbz(n, nArray2, linkedHashMap, linkedHashMap2);
    }

    public static String esf(int n) {
        if (n < 0 || n >= 1024) {
            return "";
        }
        String string = qcg.akq(n % 32, n / 32);
        return string == null ? "" : string;
    }
}

