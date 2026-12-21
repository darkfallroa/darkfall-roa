// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import spenefett.util.SFGUID;

public final class rpk {
    public static final float[][] cpkx = new float[][]{{0.94f, 0.27f, 0.16f}, {0.97f, 0.52f, 0.43f}, {0.98f, 0.64f, 0.0f}, {0.81f, 0.63f, 0.28f}, {0.8f, 0.73f, 0.19f}, {0.91f, 0.88f, 0.15f}, {0.7f, 0.8f, 0.0f}, {0.87f, 1.0f, 0.45f}, {0.71f, 1.0f, 0.19f}, {0.53f, 0.87f, 0.3f}, {0.06f, 0.97f, 0.49f}, {0.45f, 1.0f, 0.75f}, {0.24f, 0.6f, 0.8f}, {0.0f, 0.48f, 0.8f}, {0.44f, 0.73f, 1.0f}, {0.25f, 0.43f, 0.85f}, {0.45f, 0.62f, 1.0f}, {0.09f, 0.32f, 0.97f}, {0.45f, 0.47f, 1.0f}, {0.31f, 0.0f, 0.84f}, {0.38f, 0.11f, 0.8f}, {0.51f, 0.0f, 1.0f}, {0.86f, 0.39f, 0.77f}, {0.8f, 0.03f, 0.4f}, {0.5f, 0.5f, 0.5f}, {0.63f, 0.21f, 0.72f}, {0.59f, 0.37f, 0.23f}, {0.04f, 0.73f, 0.04f}};
    public static final float[] cpky = new float[]{0.8f, 0.88f, 1.0f};
    private static volatile rpl cpkz = new rpl(Collections.emptyMap());

    private rpk() {
    }

    public static float[] fhw(int n) {
        if (n < 0 || n >= cpkx.length) {
            return (float[])cpky.clone();
        }
        return (float[])cpkx[n].clone();
    }

    public static int aaa(rrq rrq2) {
        if (rrq2 == null) {
            return -1;
        }
        if (!rrq2.isClan()) {
            return qci.egs(rrq2.xqe());
        }
        return rpk.cmy(rpk.cmz(rrq2.xqf()));
    }

    public static int cmy(String string) {
        int n = qci.cbf(string);
        if (n < 0) {
            return n;
        }
        rpl rpl2 = cpkz;
        Integer n2 = (Integer)rpl2.cpla.get(string);
        if (n2 != null) {
            return n2;
        }
        return rpi.aan(n, rpl2.cplb);
    }

    public static void acl(Map map2) {
        cpkz = new rpl(map2 == null ? Collections.emptyMap() : map2);
    }

    public static Map aah(qco qco2) {
        HashMap<String, Integer> hashMap = new HashMap<String, Integer>();
        if (qco2 == null || qco2.cdle == null || qco2.cdqc == null || qco2.cdlg == null || qco2.cdlh == null) {
            return hashMap;
        }
        int n = Math.min(qco2.cdle.length, qco2.cdqc.length);
        for (int i = 0; i < n; ++i) {
            String string;
            SFGUID sFGUID;
            int n2 = qco2.cdle[i];
            if (n2 < 0 || n2 >= qco2.cdlg.length || n2 >= qco2.cdlh.length || qco2.cdlg[n2] != 0 || (sFGUID = qco2.cdlh[n2]) == null || sFGUID.equals(SFGUID.DUMMY_GUID) || hashMap.containsKey(string = sFGUID.toOutString())) continue;
            hashMap.put(string, qco2.cdqc[i]);
        }
        return hashMap;
    }

    public static float[] aab(rrq rrq2) {
        return rpk.fhw(rpk.aaa(rrq2));
    }

    public static String cmz(String string) {
        if (string == null) {
            return null;
        }
        try {
            return SFGUID.fromLong(Long.parseLong(string)).toOutString();
        }
        catch (NumberFormatException numberFormatException) {
            return string;
        }
    }
}

