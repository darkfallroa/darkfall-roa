// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.TreeMap;
import spenefett.util.SFVector3;

public class idm {
    public static final SFVector3 iLe = new SFVector3(0.0f, 0.0f, 1.0f);
    public static final SFVector3 iLf = new SFVector3(0.0f, 0.0f, -1.0f);
    public static final int iLg = 1;
    public static final int iLh = 2;
    public static final int iLi = 3;
    public static final int iLj = 4;
    public static final int iLk = 5;
    private static boolean iLl = false;
    public static float iLm = -1.0f;
    public static float iLn = -1.0f;
    public static float iLo = -1.0f;
    public static float iLp = -1.0f;
    public static float iLq = -1.0f;
    public static float iLr = -1.0f;
    public static float iLs = -1.0f;
    public static float iLt = -1.0f;
    public static float iLu = -1.0f;
    public static float iLv = -1.0f;
    public static float iLw = -1.0f;
    public static float iLx = -1.0f;
    private static final float iLy = 1.5f;
    private static final boolean iLz = true;

    private idm() {
    }

    private static void bBC() {
        if (iLl) {
            return;
        }
        TreeMap treeMap = kvs.cgJ();
        treeMap.put(Float.valueOf(idm.BH(lft.kYQ)), lft.kYQ);
        treeMap.put(Float.valueOf(idm.BH(lft.kYP)), lft.kYP);
        treeMap.put(Float.valueOf(idm.BH(lft.kYW)), lft.kYW);
        treeMap.put(Float.valueOf(idm.BH(lft.kYV)), lft.kYV);
        treeMap.put(Float.valueOf(idm.BH(lft.kYV)), lft.kYV);
        treeMap.put(Float.valueOf(idm.BH(lft.kYO)), lft.kYO);
        treeMap.put(Float.valueOf(idm.BH(lft.kYN)), lft.kYN);
        treeMap.put(Float.valueOf(idm.BH(lft.kYS)), lft.kYS);
        treeMap.put(Float.valueOf(idm.BH(lft.kYR)), lft.kYR);
        treeMap.put(Float.valueOf(idm.BH(lft.kYU)), lft.kYU);
        treeMap.put(Float.valueOf(idm.BH(lft.kYT)), lft.kYT);
        treeMap.put(Float.valueOf(idm.BH(lft.kYM)), lft.kYM);
        treeMap.put(Float.valueOf(idm.BH(lft.kYL)), lft.kYL);
        float f2 = ((Float)treeMap.firstKey()).floatValue();
        for (Map.Entry entry : treeMap.entrySet()) {
            idm.c(f2, ((Float)entry.getKey()).floatValue(), (Integer)entry.getValue());
        }
        iLl = true;
    }

    private static void c(float f2, float f3, int n2) {
        float f4 = f3 - f2;
        assert (f4 >= 0.0f);
        f4 *= f4;
        f4 = izc.r(f4, 0.0f, Float.MAX_VALUE);
        if (n2 == lft.kYQ) {
            iLm = f4;
        }
        if (n2 == lft.kYP) {
            iLn = f4;
        }
        if (n2 == lft.kYW) {
            iLo = f4;
        }
        if (n2 == lft.kYV) {
            iLp = f4;
        }
        if (n2 == lft.kYO) {
            iLq = f4;
        }
        if (n2 == lft.kYN) {
            iLr = f4;
        }
        if (n2 == lft.kYS) {
            iLs = f4;
        }
        if (n2 == lft.kYR) {
            iLt = f4;
        }
        if (n2 == lft.kYU) {
            iLu = f4;
        }
        if (n2 == lft.kYT) {
            iLv = f4;
        }
        if (n2 == lft.kYM) {
            iLw = f4;
        }
        if (n2 == lft.kYL) {
            iLx = f4;
        }
    }

    public static float u(int n2, float f2) {
        if (!iLl) {
            idm.bBC();
        }
        if (f2 <= 0.0f) {
            return 0.0f;
        }
        float f3 = f2 * f2;
        if (n2 == lft.kYQ || n2 == lft.kYP) {
            return (float)Math.sqrt(f3 + iLm) - f2;
        }
        if (n2 == lft.kYW || n2 == lft.kYV) {
            return (float)Math.sqrt(f3 + iLo) - f2;
        }
        if (n2 == lft.kYO || n2 == lft.kYN) {
            return (float)Math.sqrt(f3 + iLq) - f2;
        }
        if (n2 == lft.kYS || n2 == lft.kYR) {
            return (float)Math.sqrt(f3 + iLs) - f2;
        }
        if (n2 == lft.kYU || n2 == lft.kYT) {
            return (float)Math.sqrt(f3 + iLu) - f2;
        }
        if (n2 == lft.kYM || n2 == lft.kYL) {
            return (float)Math.sqrt(f3 + iLw) - f2;
        }
        return 0.0f;
    }

    private static float BH(int n2) {
        cex cex2 = (cex)hsj.bvJ().pi(n2);
        if (cex2 == null) {
            assert (false);
            return 1.5f;
        }
        Map map2 = ezk.iG("animations/" + cex2.bv());
        if (map2 == null) {
            assert (false);
            return 1.5f;
        }
        dqc dqc2 = (dqc)map2.get("AttachPoint Character Eye Center");
        if (dqc2 == null) {
            assert (false);
            return 1.5f;
        }
        float f2 = dqc2.kD().y;
        return f2;
    }
}

