// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo$TileRating;

public final class qbx {
    public static final int cdky = 0;
    public static final int cdkz = 1;
    public static final int cdla = 2;
    public static final int cdlb = 3;
    public static final int cpki = 4;
    public static final int cpkj = 5;
    public static final int cpkk = 6;
    public static final int cpkl = 7;
    private static final int cdlc = 8;
    public static final float cpkm = 1.0f;
    private static volatile qby cdld = qby.upg();
    private static volatile int bjaq = 0;

    private qbx() {
    }

    public static int qrp() {
        return bjaq;
    }

    public static void aac(qco qco2) {
        HashMap<Integer, Number> hashMap;
        int[] nArray;
        boolean bl;
        Set<SFGUID> set2;
        int n;
        int n2;
        int n3;
        int n4;
        if (qco2 == null) {
            nhv.aav(5, "SFTerritoryBonusTableCache", "applySnapshot() null message -- ignored, previous snapshot kept");
            return;
        }
        int n5 = 1024;
        if (!qbx.aac(qco2.cdle, n5) || !qbx.aac(qco2.cdlf, n5)) {
            nhv.aav(5, "SFTerritoryBonusTableCache", "applySnapshot() per-tile arrays missing or wrong length (expected " + n5 + ") -- rejected, previous snapshot kept");
            return;
        }
        int n6 = n4 = qco2.cdlg == null ? 0 : qco2.cdlg.length;
        if (!qbx.aac(qco2.cdlh, n4) || !qbx.aac(qco2.cdli, n4)) {
            nhv.aav(5, "SFTerritoryBonusTableCache", "applySnapshot() owner-table arrays inconsistent (kind=" + n4 + ") -- rejected, previous snapshot kept");
            return;
        }
        int n7 = n3 = qco2.cdre == null ? 0 : qco2.cdre.length;
        if (!qbx.aac(qco2.cdrf, n3)) {
            nhv.aav(5, "SFTerritoryBonusTableCache", "applySnapshot() ally edge arrays inconsistent -- rejected, previous snapshot kept");
            return;
        }
        HashMap<Integer, HashSet<SFGUID>> hashMap2 = new HashMap<Integer, HashSet<SFGUID>>();
        for (n2 = 0; n2 < n3; ++n2) {
            SFGUID sFGUID;
            n = qco2.cdre[n2];
            if (n < 0 || n >= n4 || (sFGUID = qco2.cdrf[n2]) == null) continue;
            set2 = (Set)hashMap2.get(n);
            if (set2 == null) {
                set2 = new HashSet<SFGUID>();
                hashMap2.put(n, (HashSet<SFGUID>)set2);
            }
            set2.add(sFGUID);
        }
        n2 = qco2.cjpd == null ? 0 : qco2.cjpd.length;
        n = qco2.cjpl == null ? 0 : qco2.cjpl.length;
        int n8 = qco2.cjpo == null ? 0 : qco2.cjpo.length;
        set2 = new HashMap();
        int[] nArray2 = new int[]{};
        int[][] nArrayArray = new int[][]{};
        float[][] fArrayArray = new float[][]{};
        boolean bl2 = bl = qbx.aac(qco2.cjpm, n) && qbx.aaa(qco2.cjpn, n) && qbx.aac(qco2.cjpp, n8);
        if (!bl) {
            nhv.aav(5, "SFTerritoryBonusTableCache", "applySnapshot() obelisk coverage arrays inconsistent -- coverage dropped, ownership tables kept");
        } else if (n2 > 0) {
            Integer n9;
            int n10;
            int n11;
            nArray2 = qco2.cjpd;
            nArray = new int[n2];
            for (n11 = 0; n11 < n; ++n11) {
                n10 = qco2.cjpl[n11];
                if (n10 < 0 || n10 >= n2) continue;
                int n12 = n10;
                nArray[n12] = nArray[n12] + 1;
            }
            nArrayArray = new int[n2][];
            fArrayArray = new float[n2][];
            for (n11 = 0; n11 < n2; ++n11) {
                nArrayArray[n11] = new int[nArray[n11]];
                fArrayArray[n11] = new float[nArray[n11]];
                nArray[n11] = 0;
            }
            for (n11 = 0; n11 < n; ++n11) {
                n10 = qco2.cjpl[n11];
                if (n10 < 0 || n10 >= n2) continue;
                int n13 = n10;
                nArray[n13] = nArray[n13] + 1;
                nArrayArray[n10][n15] = qco2.cjpm[n11];
                fArrayArray[n10][n15] = qco2.cjpn[n11];
            }
            hashMap = new HashMap();
            for (n10 = 0; n10 < n8; ++n10) {
                Integer n14;
                int n15 = qco2.cjpp[n10];
                int n16 = qco2.cjpo[n10];
                if (n15 < 0 || n15 >= n2 || n16 < 0 || n16 >= n5) continue;
                n9 = (Integer)hashMap.get(n14 = Integer.valueOf(n16));
                hashMap.put(n14, n9 == null ? 1 : n9 + 1);
            }
            HashMap<Integer, Integer> hashMap3 = new HashMap<Integer, Integer>();
            for (Map.Entry entry : hashMap.entrySet()) {
                set2.put((Integer)entry.getKey(), new int[((Integer)entry.getValue()).intValue()]);
                hashMap3.put((Integer)entry.getKey(), 0);
            }
            for (int i = 0; i < n8; ++i) {
                int n17 = qco2.cjpp[i];
                int n18 = qco2.cjpo[i];
                if (n17 < 0 || n17 >= n2 || n18 < 0 || n18 >= n5) continue;
                n9 = n18;
                int n19 = (Integer)hashMap3.get(n9);
                ((int[])set2.get((Object)n9))[n19] = n17;
                hashMap3.put(n9, n19 + 1);
            }
        }
        nArray = qco2.cdqd != null && qco2.cdqd.length == n5 ? (Object[])qco2.cdqd : null;
        hashMap = new HashMap<Integer, Number>();
        long l = System.currentTimeMillis();
        for (Map.Entry entry : rpb.aag(qco2).entrySet()) {
            int n20 = (Integer)entry.getKey();
            if (n20 < 0 || n20 >= n5) continue;
            hashMap.put((Integer)entry.getKey(), l + (long)((Integer)entry.getValue()).intValue() * 1000L);
        }
        cdld = new qby(qco2.cdle, qco2.cdlf, (byte[])nArray, qbx.adj(qco2.cdlg), qbx.abe(qco2.cdlh), qbx.adj(qco2.cdli), hashMap2, (Map)((Object)set2), nArray2, nArrayArray, fArrayArray, hashMap);
        ++bjaq;
    }

    private static boolean aaa(float[] fArray, int n) {
        if (fArray == null) {
            return n == 0;
        }
        return fArray.length == n;
    }

    private static boolean aac(int[] nArray, int n) {
        if (nArray == null) {
            return n == 0;
        }
        return nArray.length == n;
    }

    private static boolean aac(Object[] objectArray, int n) {
        if (objectArray == null) {
            return n == 0;
        }
        return objectArray.length == n;
    }

    private static int[] adj(int[] nArray) {
        return nArray == null ? new int[]{} : nArray;
    }

    private static SFGUID[] abe(SFGUID[] sFGUIDArray) {
        return sFGUIDArray == null ? new SFGUID[]{} : sFGUIDArray;
    }

    public static boolean fhs(int n) {
        qby qby2 = cdld;
        if (qby2.cdqd == null || n < 0 || n >= qby2.cdqd.length) {
            return false;
        }
        return rpo.aae(qby2.cdqd[n]);
    }

    public static boolean cmu(String string) {
        if (string == null) {
            return false;
        }
        return qbx.fhs(qci.akr(qcg.cbc(string), qcg.cbd(string)));
    }

    public static void clear() {
        cdld = qby.upg();
        ++bjaq;
    }

    public static boolean upe() {
        return qbx.cdld.cdle.length > 0;
    }

    public static int upf() {
        return qbx.cdld.cdlg.length;
    }

    public static int cmv(String string) {
        if (string == null) {
            return -1;
        }
        return qci.akr(qcg.cbc(string), qcg.cbd(string));
    }

    public static boolean apd(int n, int n2) {
        if (n2 <= 0) {
            return false;
        }
        qby qby2 = cdld;
        if (n < 0 || n >= qby2.cdle.length) {
            return false;
        }
        int n3 = qby2.cdle[n];
        if (n3 < 0 || n3 >= qby2.cdlg.length) {
            return false;
        }
        switch (qby2.cdlg[n3]) {
            case 0: {
                return true;
            }
            case 1: {
                int n4 = qby2.cdli[n3];
                return n4 > 0 && n4 != n2;
            }
        }
        return false;
    }

    public static float aaa(int n, String string, SFGUID sFGUID, int n2, Set set2) {
        return qbx.aaa(n, string, sFGUID, n2, set2, 1.0f);
    }

    public static float aaa(int n, String string, SFGUID sFGUID, int n2, Set set2, float f) {
        if (string == null) {
            return 1.0f;
        }
        return qbx.aaa(n, qbx.cmv(string), sFGUID, n2, set2, f);
    }

    public static float aaa(int n, int n2, SFGUID sFGUID, int n3, Set set2) {
        return qbx.aaa(n, n2, sFGUID, n3, set2, 1.0f);
    }

    public static float aaa(int n, int n2, SFGUID sFGUID, int n3, Set set2, float f) {
        int n4 = qbx.aab(n, n2, sFGUID, n3, set2, f);
        return n4 == 0 ? 1.0f : 1.0f + (float)n4 / 100.0f;
    }

    public static int aab(int n, int n2, SFGUID sFGUID, int n3, Set set2, float f) {
        int n4;
        if (n < 0 || n >= 8) {
            return 0;
        }
        qby qby2 = cdld;
        if (n2 < 0 || n2 >= qby2.cdle.length) {
            return 0;
        }
        int n5 = qby2.cdle[n2];
        if (n5 < 0 || n5 >= qby2.cdlg.length) {
            return 0;
        }
        int n6 = qby2.cdlf[n2];
        int n7 = n4 = n == 0 ? rpf.fhr(n6) : rpf.fhq(n6);
        if (n4 == 0) {
            return 0;
        }
        if (!qbx.aaa(qby2, n5, sFGUID, n3, set2)) {
            return 0;
        }
        return qbx.aak(n, n4, f);
    }

    public static int aak(int n, int n2, float f) {
        if (n2 <= 0) {
            return 0;
        }
        switch (n) {
            case 0: 
            case 3: {
                return qbx.acb(n2, f);
            }
            case 4: {
                return Math.min(7, Math.round((float)n2 * f * 5.0f / 100.0f));
            }
            case 5: {
                return Math.min(50, Math.round((float)n2 * f / 3.0f));
            }
            case 6: {
                return Math.min(50, Math.round((float)n2 * f / 3.0f));
            }
            case 7: {
                return Math.min(50, Math.round((float)n2 * f / 3.0f));
            }
        }
        return 0;
    }

    public static float fht(int n) {
        int n2 = Math.max(0, Math.min(50, n));
        return 1.0f - (float)n2 / 100.0f;
    }

    public static float fhu(int n) {
        int n2 = Math.max(0, Math.min(50, n));
        return 1.0f - (float)n2 / 100.0f;
    }

    public static int acb(int n, float f) {
        return Math.round((float)n * f);
    }

    public static float aak(SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating) {
        if (sFGamelogicInfo$TileRating == null) {
            return 1.0f;
        }
        if (sFGamelogicInfo$TileRating.isBlueZone()) {
            return 0.5f;
        }
        if (sFGamelogicInfo$TileRating.isRedZone()) {
            return 1.0f;
        }
        return 0.75f;
    }

    public static Map adu(SFGUID sFGUID, int n) {
        qby qby2 = cdld;
        TreeMap<Integer, Long> treeMap = new TreeMap<Integer, Long>();
        if (qby2.cpkn == null || qby2.cpkn.isEmpty()) {
            return treeMap;
        }
        for (Map.Entry entry : qby2.cpkn.entrySet()) {
            boolean bl;
            int n2;
            int n3 = (Integer)entry.getKey();
            if (n3 < 0 || n3 >= qby2.cdle.length || (n2 = qby2.cdle[n3]) < 0 || n2 >= qby2.cdlg.length) continue;
            if (qby2.cdlg[n2] == 1) {
                bl = qby2.cdli[n2] > 0 && qby2.cdli[n2] == n;
            } else {
                boolean bl2 = bl = qbx.bpe(sFGUID) && qbx.bpe(qby2.cdlh[n2]) && sFGUID.equals(qby2.cdlh[n2]);
            }
            if (!bl) continue;
            treeMap.put((Integer)entry.getKey(), (Long)entry.getValue());
        }
        return treeMap;
    }

    private static boolean aaa(qby qby2, int n, SFGUID sFGUID, int n2, Set set2) {
        if (qby2.cdlg[n] == 1) {
            int n3 = qby2.cdli[n];
            return n3 > 0 && n3 == n2;
        }
        if (!qbx.bpe(sFGUID)) {
            return false;
        }
        SFGUID sFGUID2 = qby2.cdlh[n];
        if (!qbx.bpe(sFGUID2)) {
            return false;
        }
        if (sFGUID.equals(sFGUID2)) {
            return true;
        }
        if (set2 != null && set2.contains(sFGUID2)) {
            return true;
        }
        Set set3 = (Set)qby2.cdlj.get(n);
        return set3 != null && set3.contains(sFGUID);
    }

    private static boolean bpe(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        if (sFGUID.equals(SFGUID.DUMMY_GUID)) {
            return false;
        }
        if (net.boys != null && sFGUID.equals(net.boys)) {
            return false;
        }
        return sFGUID.getNodeID() != 0 || sFGUID.getObjectSpaceGUID() != 0 || sFGUID.getObjectGUID() != 0;
    }

    public static Map aag(int n, SFGUID sFGUID, int n2) {
        qby qby2 = cdld;
        int[] nArray = (int[])qby2.cjpc.get(n);
        if (nArray == null) {
            return Collections.emptyMap();
        }
        HashMap<Integer, Float> hashMap = null;
        for (int i = 0; i < nArray.length; ++i) {
            int n3 = nArray[i];
            if (n3 < 0 || n3 >= qby2.cjpd.length || !qbx.aaa(qby2, qby2.cjpd[n3], sFGUID, n2)) continue;
            int[] nArray2 = qby2.cjpe[n3];
            float[] fArray = qby2.cjpf[n3];
            for (int j = 0; j < nArray2.length; ++j) {
                Integer n4;
                Float f;
                if (hashMap == null) {
                    hashMap = new HashMap<Integer, Float>();
                }
                if ((f = (Float)hashMap.get(n4 = Integer.valueOf(nArray2[j]))) != null && !(f.floatValue() < fArray[j])) continue;
                hashMap.put(n4, Float.valueOf(fArray[j]));
            }
        }
        return hashMap == null ? Collections.emptyMap() : hashMap;
    }

    private static boolean aaa(qby qby2, int n, SFGUID sFGUID, int n2) {
        if (n < 0 || n >= qby2.cdlg.length) {
            return false;
        }
        if (qby2.cdlg[n] == 1) {
            int n3 = qby2.cdli[n];
            return n3 > 0 && n3 == n2;
        }
        if (!qbx.bpe(sFGUID)) {
            return false;
        }
        SFGUID sFGUID2 = qby2.cdlh[n];
        return qbx.bpe(sFGUID2) && sFGUID.equals(sFGUID2);
    }
}

