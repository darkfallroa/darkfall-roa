// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import spenefett.gamelogic.framework.object.territory.SFTerritoryGlyphDef;
import spenefett.gamelogic.framework.object.territory.SFTerritoryHoldingDef;
import spenefett.gamelogic.framework.object.territory.SFTerritoryMapConfig;

public final class qda {
    public static final int cduo = -1;
    private static SFTerritoryMapConfig cdup = null;
    private static int[] cduq = null;
    private static String[] cdur = null;
    private static List cdus = null;
    private static List cdut = null;

    private qda() {
    }

    public static int[] aab(SFTerritoryMapConfig sFTerritoryMapConfig) {
        qda.aaf(sFTerritoryMapConfig);
        return cduq;
    }

    public static String[] aac(SFTerritoryMapConfig sFTerritoryMapConfig) {
        qda.aaf(sFTerritoryMapConfig);
        return cdur;
    }

    public static List aad(SFTerritoryMapConfig sFTerritoryMapConfig) {
        qda.aaf(sFTerritoryMapConfig);
        return cdus;
    }

    public static List aae(SFTerritoryMapConfig sFTerritoryMapConfig) {
        qda.aaf(sFTerritoryMapConfig);
        return cdut;
    }

    public static List aaa(SFTerritoryMapConfig sFTerritoryMapConfig, String[] stringArray) {
        return qda.aaa(sFTerritoryMapConfig, stringArray, null, null);
    }

    public static List aaa(SFTerritoryMapConfig sFTerritoryMapConfig, String[] stringArray, byte[] byArray, int[] nArray) {
        qda.aaf(sFTerritoryMapConfig);
        return qda.aaa(cduq, cdur, stringArray, byArray, nArray);
    }

    private static void aaf(SFTerritoryMapConfig sFTerritoryMapConfig) {
        if (sFTerritoryMapConfig == cdup && cduq != null) {
            return;
        }
        cduq = qda.aag(sFTerritoryMapConfig);
        cdur = qda.aah(sFTerritoryMapConfig);
        cdus = qda.adk(cduq);
        cdut = qda.aab(sFTerritoryMapConfig, cdur);
        cdup = sFTerritoryMapConfig;
    }

    public static int[] aag(SFTerritoryMapConfig sFTerritoryMapConfig) {
        int n;
        int[] nArray = new int[1024];
        for (n = 0; n < nArray.length; ++n) {
            nArray[n] = -1;
        }
        if (sFTerritoryMapConfig == null) {
            return nArray;
        }
        for (n = 0; n < 32; ++n) {
            for (int i = 0; i < 32; ++i) {
                int n2;
                int n3 = qci.akr(i, n);
                if (n3 < 0) continue;
                nArray[n3] = n2 = qda.cbj(sFTerritoryMapConfig.getOwningGlyphTileCode(i, n));
            }
        }
        return nArray;
    }

    public static String[] aah(SFTerritoryMapConfig sFTerritoryMapConfig) {
        String[] stringArray = new String[1024];
        if (sFTerritoryMapConfig == null) {
            return stringArray;
        }
        Collection collection = sFTerritoryMapConfig.getAllGlyphs();
        if (collection == null) {
            return stringArray;
        }
        for (SFTerritoryGlyphDef sFTerritoryGlyphDef : collection) {
            int n;
            if (sFTerritoryGlyphDef == null || (n = qda.cbj(sFTerritoryGlyphDef.TileCode)) == -1) continue;
            String string = sFTerritoryGlyphDef.Name == null ? "" : sFTerritoryGlyphDef.Name.trim();
            stringArray[n] = string.length() == 0 ? String.valueOf(sFTerritoryGlyphDef.TileCode) : string;
        }
        return stringArray;
    }

    public static List aaa(SFTerritoryMapConfig sFTerritoryMapConfig, byte[] byArray, int[] nArray) {
        return qda.aaa(sFTerritoryMapConfig, byArray, nArray, null);
    }

    public static List aaa(SFTerritoryMapConfig sFTerritoryMapConfig, byte[] byArray, int[] nArray, qcv qcv2) {
        qda.aaf(sFTerritoryMapConfig);
        ArrayList<qxm> arrayList = new ArrayList<qxm>();
        if (cdur == null || byArray == null) {
            return arrayList;
        }
        for (int i = 0; i < cdur.length; ++i) {
            int n;
            byte by;
            String string = cdur[i];
            if (string == null || i >= byArray.length || qcx.aab(by = byArray[i]) == null) continue;
            int n2 = n = nArray != null && i < nArray.length ? nArray[i] : 0;
            if (n <= 0) continue;
            arrayList.add(new qxm(string, i, i % 32, i / 32, by, n, qcv2 == null ? null : qcv2.fqk(i)));
        }
        return arrayList;
    }

    public static List adk(int[] nArray) {
        boolean bl;
        int n;
        int n2;
        int n3;
        ArrayList<qdd> arrayList = new ArrayList<qdd>();
        if (nArray == null || nArray.length != 1024) {
            return arrayList;
        }
        for (n3 = 0; n3 < 31; ++n3) {
            n2 = -1;
            for (n = 0; n < 32; ++n) {
                boolean bl2 = bl = nArray[qci.akr(n3, n)] != nArray[qci.akr(n3 + 1, n)];
                if (bl) {
                    if (n2 >= 0) continue;
                    n2 = n;
                    continue;
                }
                if (n2 < 0) continue;
                arrayList.add(new qdd(false, n3, n2, n - n2));
                n2 = -1;
            }
            if (n2 < 0) continue;
            arrayList.add(new qdd(false, n3, n2, 32 - n2));
        }
        for (n3 = 0; n3 < 31; ++n3) {
            n2 = -1;
            for (n = 0; n < 32; ++n) {
                boolean bl3 = bl = nArray[qci.akr(n, n3)] != nArray[qci.akr(n, n3 + 1)];
                if (bl) {
                    if (n2 >= 0) continue;
                    n2 = n;
                    continue;
                }
                if (n2 < 0) continue;
                arrayList.add(new qdd(true, n2, n3, n - n2));
                n2 = -1;
            }
            if (n2 < 0) continue;
            arrayList.add(new qdd(true, n2, n3, 32 - n2));
        }
        return arrayList;
    }

    public static List aaa(int[] nArray, String[] stringArray, String[] stringArray2) {
        return qda.aaa(nArray, stringArray, stringArray2, null, null);
    }

    public static List aaa(int[] nArray, String[] stringArray, String[] stringArray2, byte[] byArray, int[] nArray2) {
        int n;
        ArrayList<qdf> arrayList = new ArrayList<qdf>();
        if (nArray == null || nArray.length != 1024) {
            return arrayList;
        }
        if (stringArray == null || stringArray.length != 1024) {
            return arrayList;
        }
        int n2 = 1024;
        int[] nArray3 = new int[1024];
        double[] dArray = new double[1024];
        double[] dArray2 = new double[1024];
        boolean[] blArray = new boolean[1024];
        byte[] byArray2 = new byte[1024];
        int[] nArray4 = new int[1024];
        int[] nArray5 = new int[1024];
        for (n = 0; n < 1024; ++n) {
            int n3;
            int n4 = nArray[n];
            if (n4 < 0 || n4 >= 1024) continue;
            int n5 = n4;
            nArray3[n5] = nArray3[n5] + 1;
            int n6 = n4;
            dArray[n6] = dArray[n6] + ((double)(n % 32) + 0.5);
            int n7 = n4;
            dArray2[n7] = dArray2[n7] + ((double)(n / 32) + 0.5);
            if (qda.aac(stringArray2, n)) {
                blArray[n4] = true;
            }
            byte by = byArray != null && n < byArray.length ? byArray[n] : (byte)0;
            byArray2[n4] = qcx.aaa(byArray2[n4], by);
            int n8 = n3 = nArray2 != null && n < nArray2.length ? nArray2[n] : 0;
            if (n3 <= 0) continue;
            if (by == 1 && n3 > nArray4[n4]) {
                nArray4[n4] = n3;
                continue;
            }
            if (by != 2 || n3 <= nArray5[n4]) continue;
            nArray5[n4] = n3;
        }
        for (n = 0; n < 1024; ++n) {
            byte by;
            String string;
            if (nArray3[n] == 0 || blArray[n] || (string = stringArray[n]) == null || (string = string.trim()).length() == 0) continue;
            float f = (float)(dArray[n] / (double)nArray3[n]);
            float f2 = (float)(dArray2[n] / (double)nArray3[n]);
            if (!qda.aac(nArray, n, f, f2) && (by = qda.aad(nArray, n, f, f2)) >= 0) {
                f = (float)(by % 32) + 0.5f;
                f2 = (float)(by / 32) + 0.5f;
            }
            by = byArray2[n];
            int n9 = 0;
            if (by == 1) {
                n9 = nArray4[n];
            } else if (by == 2) {
                n9 = nArray5[n];
            }
            arrayList.add(new qdf(string, n, nArray3[n], f, f2, by, n9));
        }
        Collections.sort(arrayList, new qdb());
        return arrayList;
    }

    public static List aab(SFTerritoryMapConfig sFTerritoryMapConfig, String[] stringArray) {
        ArrayList<qde> arrayList = new ArrayList<qde>();
        if (sFTerritoryMapConfig == null) {
            return arrayList;
        }
        Collection collection = sFTerritoryMapConfig.getAllHoldings();
        if (collection == null) {
            return arrayList;
        }
        for (SFTerritoryHoldingDef sFTerritoryHoldingDef : collection) {
            int n;
            if (sFTerritoryHoldingDef == null) continue;
            int[] nArray = SFTerritoryMapConfig.gridFromTileCode(sFTerritoryHoldingDef.Tile);
            int[] nArray2 = SFTerritoryMapConfig.gridFromTileCode(sFTerritoryHoldingDef.Gateway);
            if (nArray == null || nArray2 == null || (n = qci.akr(nArray2[0], nArray2[1])) < 0) continue;
            String string = null;
            if (stringArray != null && n < stringArray.length) {
                string = stringArray[n];
            }
            if (string == null || string.trim().length() == 0) {
                string = String.valueOf(sFTerritoryHoldingDef.Gateway);
            }
            String string2 = sFTerritoryHoldingDef.Name == null ? "" : sFTerritoryHoldingDef.Name;
            arrayList.add(new qde(string2, string, n, nArray[0], nArray[1], nArray2[0], nArray2[1]));
        }
        Collections.sort(arrayList, new qdc());
        return arrayList;
    }

    public static List ahj(List list) {
        ArrayList<qde> arrayList = new ArrayList<qde>();
        if (list == null) {
            return arrayList;
        }
        HashSet<Integer> hashSet = new HashSet<Integer>();
        for (int i = 0; i < list.size(); ++i) {
            qde qde2 = (qde)list.get(i);
            if (qde2 == null || !hashSet.add(qde2.cdva)) continue;
            arrayList.add(qde2);
        }
        return arrayList;
    }

    public static List aah(List list, int n) {
        ArrayList<qde> arrayList = new ArrayList<qde>();
        if (list == null || n < 0) {
            return arrayList;
        }
        for (int i = 0; i < list.size(); ++i) {
            qde qde2 = (qde)list.get(i);
            if (qde2 == null || qde2.cdva != n) continue;
            arrayList.add(qde2);
        }
        return arrayList;
    }

    public static int aaa(List list, float f, float f2, float f3) {
        if (list == null || list.isEmpty()) {
            return -1;
        }
        float f4 = f3 > 0.0f ? f3 : 0.0f;
        int n = -1;
        double d = Double.MAX_VALUE;
        for (int i = 0; i < list.size(); ++i) {
            double d2;
            double d3;
            double d4;
            qde qde2 = (qde)list.get(i);
            if (qde2 == null || f < (float)qde2.cdvd - f4 || f > (float)qde2.cdvd + 1.0f + f4 || f2 < (float)qde2.cdve - f4 || f2 > (float)qde2.cdve + 1.0f + f4 || !((d4 = (d3 = (double)qde2.cdvd + 0.5 - (double)f) * d3 + (d2 = (double)qde2.cdve + 0.5 - (double)f2) * d2) < d)) continue;
            d = d4;
            n = i;
        }
        return n;
    }

    public static int[] aaa(int[] nArray, int[] nArray2, float[] fArray) {
        int n;
        if (nArray == null) {
            return new int[0];
        }
        int[] nArray3 = new int[nArray.length];
        for (int i = 0; i < nArray3.length; ++i) {
            nArray3[i] = -1;
        }
        if (nArray2 == null) {
            return nArray3;
        }
        float[] fArray2 = new float[nArray.length];
        for (n = 0; n < fArray2.length; ++n) {
            fArray2[n] = Float.MAX_VALUE;
        }
        for (n = 0; n < nArray2.length; ++n) {
            int n2 = nArray2[n];
            if (n2 < 0) continue;
            float f = fArray != null && n < fArray.length ? fArray[n] : 0.0f;
            for (int i = 0; i < nArray.length; ++i) {
                if (nArray[i] != n2 || nArray3[i] >= 0 && f >= fArray2[i]) continue;
                nArray3[i] = n;
                fArray2[i] = f;
            }
        }
        return nArray3;
    }

    private static int cbj(String string) {
        int[] nArray = SFTerritoryMapConfig.gridFromTileCode(string);
        if (nArray == null) {
            return -1;
        }
        int n = qci.akr(nArray[0], nArray[1]);
        return n < 0 ? -1 : n;
    }

    private static boolean aac(String[] stringArray, int n) {
        if (stringArray == null || n < 0 || n >= stringArray.length) {
            return false;
        }
        String string = stringArray[n];
        return string != null && string.trim().length() > 0;
    }

    private static boolean aac(int[] nArray, int n, float f, float f2) {
        int n2 = qci.akr((int)Math.floor(f), (int)Math.floor(f2));
        return n2 >= 0 && nArray[n2] == n;
    }

    private static int aad(int[] nArray, int n, float f, float f2) {
        int n2 = -1;
        double d = Double.MAX_VALUE;
        for (int i = 0; i < nArray.length; ++i) {
            double d2;
            double d3;
            double d4;
            if (nArray[i] != n || !((d4 = (d3 = (double)(i % 32) + 0.5 - (double)f) * d3 + (d2 = (double)(i / 32) + 0.5 - (double)f2) * d2) < d)) continue;
            d = d4;
            n2 = i;
        }
        return n2;
    }
}

