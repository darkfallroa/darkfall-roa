// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class qcx {
    private static final int[] cdue = new int[]{1, -1, 0, 0};
    private static final int[] cduf = new int[]{0, 0, 1, -1};

    private qcx() {
    }

    public static List aaa(String[] stringArray, int[] nArray, int[] nArray2, byte[] byArray) {
        return qcx.aaa(stringArray, nArray, nArray2, byArray, null);
    }

    public static List aaa(String[] stringArray, int[] nArray, int[] nArray2, byte[] byArray, int[] nArray3) {
        ArrayList<qcz> arrayList = new ArrayList<qcz>();
        if (stringArray == null || stringArray.length != 1024) {
            return arrayList;
        }
        boolean[] blArray = new boolean[1024];
        int[] nArray4 = new int[1024];
        for (int i = 0; i < 32; ++i) {
            for (int j = 0; j < 32; ++j) {
                int n = qci.akr(j, i);
                if (n < 0 || blArray[n]) continue;
                blArray[n] = true;
                String string = qcx.aab(stringArray, n);
                if (string == null) continue;
                int n2 = qcx.aaa(nArray, n, -1);
                int n3 = qcx.aaa(nArray2, n, 0);
                int n4 = 0;
                int n5 = 0;
                nArray4[n5++] = n;
                while (n4 < n5) {
                    int n6 = nArray4[n4++];
                    int n7 = n6 % 32;
                    int n8 = n6 / 32;
                    for (int k = 0; k < cdue.length; ++k) {
                        int n9 = qci.akr(n7 + cdue[k], n8 + cduf[k]);
                        if (n9 < 0 || blArray[n9] || !string.equals(qcx.aab(stringArray, n9)) || qcx.aaa(nArray, n9, -1) != n2 || qcx.aaa(nArray2, n9, 0) != n3) continue;
                        blArray[n9] = true;
                        nArray4[n5++] = n9;
                    }
                }
                arrayList.add(qcx.aaa(string, n2, nArray4, n5, nArray2, byArray, nArray3));
            }
        }
        Collections.sort(arrayList, new qcy());
        return arrayList;
    }

    public static byte aaa(byte by, byte by2) {
        if (by == 1 || by2 == 1) {
            return 1;
        }
        if (by == 2 || by2 == 2) {
            return 2;
        }
        return 0;
    }

    public static String aab(byte by) {
        if (by == 1) {
            return "contested";
        }
        if (by == 2) {
            return "immune";
        }
        return null;
    }

    public static String ehd(int n) {
        if (n < 0) {
            n = 0;
        }
        int n2 = n / 3600;
        int n3 = n % 3600 / 60;
        int n4 = n % 60;
        StringBuilder stringBuilder = new StringBuilder();
        if (n2 > 0) {
            stringBuilder.append(n2).append(':');
            if (n3 < 10) {
                stringBuilder.append('0');
            }
        }
        stringBuilder.append(n3).append(':');
        if (n4 < 10) {
            stringBuilder.append('0');
        }
        stringBuilder.append(n4);
        return stringBuilder.toString();
    }

    private static qcz aaa(String string, int n, int[] nArray, int n2, int[] nArray2, byte[] byArray, int[] nArray3) {
        int n3;
        int n4;
        double d = 0.0;
        double d2 = 0.0;
        int n5 = Integer.MIN_VALUE;
        byte by = 0;
        int n6 = 0;
        int n7 = 0;
        for (int i = 0; i < n2; ++i) {
            int n8 = nArray[i];
            d += (double)(n8 % 32) + 0.5;
            d2 += (double)(n8 / 32) + 0.5;
            n4 = qcx.aaa(nArray2, n8, 0);
            if (n4 > n5) {
                n5 = n4;
            }
            n3 = qcx.aaa(byArray, n8, (byte)0);
            by = qcx.aaa(by, (byte)n3);
            int n9 = qcx.aaa(nArray3, n8, 0);
            if (n9 <= 0) continue;
            if (n3 == 1 && n9 > n6) {
                n6 = n9;
                continue;
            }
            if (n3 != 2 || n9 <= n7) continue;
            n7 = n9;
        }
        float f = (float)(d / (double)n2);
        float f2 = (float)(d2 / (double)n2);
        if (!qcx.aaa(nArray, n2, f, f2)) {
            n4 = qcx.aab(nArray, n2, f, f2);
            f = (float)(n4 % 32) + 0.5f;
            f2 = (float)(n4 / 32) + 0.5f;
        }
        n4 = 0;
        if (by == 1) {
            n4 = n6;
        } else if (by == 2) {
            n4 = n7;
        }
        n3 = n5 == Integer.MIN_VALUE ? 0 : n5;
        return new qcz(string, n, rpf.fhq(n3), rpf.fhr(n3), by, n2, f, f2, n4);
    }

    private static boolean aaa(int[] nArray, int n, float f, float f2) {
        int n2 = qci.akr((int)Math.floor(f), (int)Math.floor(f2));
        if (n2 < 0) {
            return false;
        }
        for (int i = 0; i < n; ++i) {
            if (nArray[i] != n2) continue;
            return true;
        }
        return false;
    }

    private static int aab(int[] nArray, int n, float f, float f2) {
        int n2 = nArray[0];
        double d = Double.MAX_VALUE;
        for (int i = 0; i < n; ++i) {
            int n3 = nArray[i];
            double d2 = (double)(n3 % 32) + 0.5 - (double)f;
            double d3 = (double)(n3 / 32) + 0.5 - (double)f2;
            double d4 = d2 * d2 + d3 * d3;
            if (!(d4 < d)) continue;
            d = d4;
            n2 = n3;
        }
        return n2;
    }

    private static String aab(String[] stringArray, int n) {
        if (n < 0 || n >= stringArray.length) {
            return null;
        }
        String string = stringArray[n];
        if (string == null) {
            return null;
        }
        return (string = string.trim()).length() == 0 ? null : string;
    }

    private static int aaa(int[] nArray, int n, int n2) {
        if (nArray == null || n < 0 || n >= nArray.length) {
            return n2;
        }
        return nArray[n];
    }

    private static byte aaa(byte[] byArray, int n, byte by) {
        if (byArray == null || n < 0 || n >= byArray.length) {
            return by;
        }
        return byArray[n];
    }
}

