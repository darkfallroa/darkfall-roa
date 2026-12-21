// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;

public class jcj {
    public static final int jve = 1;
    public static final int jvf = 2;
    public static final int jvg = 4;
    public static final int jvh = 8;
    public static final int jvi = 16;
    public static final int jvj = 32;
    public static final int jvk = 64;
    public static final int jvl = 128;
    public static final int jvm = 256;
    public static final int jvn = 512;
    public static final int jvo = 1024;
    public static final int jvp = 2048;
    public static final int jvq = 4096;
    public static final int jvr = 8192;
    public static final int jvs = 16384;
    public static final int jvt = 32768;
    public static final int jvu = 65536;
    public static final int jvv = 131072;
    public static final int jvw = 262144;
    public static final int jvx = 524288;
    public static final int jvy = 0x100000;
    public static final int jvz = -1;
    public static final int jvA = -1966273;
    public static final int jvB = 2015168;
    public static final int jvC = 40480;
    public static final int jvD = 14;
    public static final int jvE = 786496;
    public static final int jvF = 2040030;
    public static final int jvG = 0;
    public static final int jvH = 1;
    public static final int jvI = 2;
    public static final int jvJ = 3;
    public static final int jvK = 4;
    private static Map jvL = kvs.cgz();
    private static boolean jvM = true;

    public static final int EO(int n2) {
        if (jvM) {
            Integer n3 = (Integer)jvL.get(n2);
            if (n3 != null) {
                return n3;
            }
            int n4 = jcj.EP(n2);
            jvL.put(n2, n4);
            return n4;
        }
        return jcj.EP(n2);
    }

    private static final int EP(int n2) {
        if (hsj.bvJ().isDescendant(n2, lft.lcY)) {
            return 2;
        }
        if (hsj.bvJ().isDescendant(n2, lft.ldi)) {
            return 3;
        }
        if (hsj.bvJ().isDescendant(n2, lft.kYe)) {
            return 1;
        }
        if (hsj.bvJ().isDescendant(n2, lft.kXX)) {
            return 1;
        }
        if (hsj.bvJ().isDescendant(n2, lft.kXT)) {
            return 1;
        }
        if (hsj.bvJ().isDescendant(n2, lft.kYk)) {
            return 4;
        }
        if (hsj.bvJ().isDescendant(n2, lft.kXW)) {
            return 0;
        }
        assert (false) : "Unknown ResourceType for enums: " + hsj.bvJ().getName(n2);
        return 1;
    }
}

