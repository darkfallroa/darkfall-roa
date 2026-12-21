// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

public final class rpi {
    public static final double cpkp = 30.0;
    private static final int cpkq = 24;
    private static final int[] cpkr = new int[]{25, 26, 27};
    private static final int[] cpks = new int[]{12, 6, 18, 3, 9, 15, 21, 1, 2, 4, 5, 7, 8, 10, 11, 13, 14, 16, 17, 19, 20, 22, 23};
    private static final double[][] cpkt = rpi.aaa(rpk.cpkx);
    private final Map cpku = new HashMap();
    private final Map cpkv = new HashMap();

    public int abn(Collection collection) {
        Object object222;
        HashSet hashSet = new HashSet();
        if (collection != null) {
            for (Object object222 : collection) {
                if (object222 == null || ((String)object222).length() <= 0) continue;
                hashSet.add(object222);
            }
        }
        this.cpku.keySet().retainAll(hashSet);
        Object object3 = new int[24];
        for (Object object4 : this.cpku.values()) {
            Object object = object3;
            int n = (Integer)object4;
            object[n] = object[n] + true;
        }
        object222 = new ArrayList<String>();
        for (String object6 : hashSet) {
            if (this.cpku.containsKey(object6)) continue;
            object222.add(object6);
        }
        Collections.sort(object222);
        int n = 0;
        Iterator iterator = object222.iterator();
        while (iterator.hasNext()) {
            int n2;
            String string = (String)iterator.next();
            Integer n3 = (Integer)this.cpkv.get(string);
            int n4 = n2 = n3 != null && rpi.aao(n3, (int[])object3) ? n3 : rpi.aan(rpi.cmx(string), (int[])object3);
            if (object3[n2] > 0) {
                ++n;
            }
            Object object = object3;
            int n5 = n2;
            object[n5] = object[n5] + true;
            this.cpku.put(string, n2);
            this.cpkv.put(string, n2);
        }
        return n;
    }

    public int cmw(String string) {
        Integer n = string == null ? null : (Integer)this.cpku.get(string);
        return n != null ? n : qci.cbf(string);
    }

    public Map xjw() {
        return new HashMap(this.cpku);
    }

    public static int aan(int n, int[] nArray) {
        int n2;
        int n32;
        if (n < 0 || n >= 24) {
            n = 0;
        }
        if (rpi.aao(n, nArray)) {
            return n;
        }
        for (int n32 : cpks) {
            n2 = (n + n32) % 24;
            if (!rpi.aao(n2, nArray)) continue;
            return n2;
        }
        int n4 = -1;
        double d = -1.0;
        for (n32 = 0; n32 <= cpks.length; ++n32) {
            double d2;
            int n5 = n2 = n32 == 0 ? n : (n + cpks[n32 - 1]) % 24;
            if (nArray[n2] != 0 || !((d2 = rpi.aap(n2, nArray)) > d)) continue;
            n4 = n2;
            d = d2;
        }
        if (n4 >= 0) {
            return n4;
        }
        n4 = n;
        for (n32 = 0; n32 < 24; ++n32) {
            if (nArray[n32] >= nArray[n4]) continue;
            n4 = n32;
        }
        return n4;
    }

    public static double apf(int n, int n2) {
        return cpkt[n][n2];
    }

    private static int cmx(String string) {
        int n = qci.cbf(string);
        return n < 0 ? 0 : n;
    }

    public static boolean aao(int n, int[] nArray) {
        return n >= 0 && n < 24 && nArray[n] == 0 && rpi.aap(n, nArray) >= 30.0;
    }

    private static double aap(int n, int[] nArray) {
        double d = Double.MAX_VALUE;
        for (int i = 0; i < 24; ++i) {
            if (nArray[i] == 0) continue;
            d = Math.min(d, cpkt[n][i]);
        }
        for (int n2 : cpkr) {
            d = Math.min(d, cpkt[n][n2]);
        }
        return d;
    }

    private static double[][] aaa(float[][] fArray) {
        double[][] dArrayArray = new double[fArray.length][];
        for (int i = 0; i < fArray.length; ++i) {
            dArrayArray[i] = rpi.aaq(fArray[i]);
        }
        double[][] dArray = new double[fArray.length][fArray.length];
        for (int i = 0; i < fArray.length; ++i) {
            for (int j = 0; j < fArray.length; ++j) {
                double d = dArrayArray[i][0] - dArrayArray[j][0];
                double d2 = dArrayArray[i][1] - dArrayArray[j][1];
                double d3 = dArrayArray[i][2] - dArrayArray[j][2];
                dArray[i][j] = StrictMath.sqrt(d * d + d2 * d2 + d3 * d3);
            }
        }
        return dArray;
    }

    private static double[] aaq(float[] fArray) {
        double d = rpi.anf(fArray[0]);
        double d2 = rpi.anf(fArray[1]);
        double d3 = rpi.anf(fArray[2]);
        double d4 = (0.4124 * d + 0.3576 * d2 + 0.1805 * d3) / 0.95047;
        double d5 = 0.2126 * d + 0.7152 * d2 + 0.0722 * d3;
        double d6 = (0.0193 * d + 0.1192 * d2 + 0.9505 * d3) / 1.08883;
        double d7 = rpi.ang(d4);
        double d8 = rpi.ang(d5);
        double d9 = rpi.ang(d6);
        return new double[]{116.0 * d8 - 16.0, 500.0 * (d7 - d8), 200.0 * (d8 - d9)};
    }

    private static double anf(double d) {
        return d <= 0.04045 ? d / 12.92 : StrictMath.pow((d + 0.055) / 1.055, 2.4);
    }

    private static double ang(double d) {
        return d > 0.008856 ? StrictMath.cbrt(d) : 7.787 * d + 0.13793103448275862;
    }
}

