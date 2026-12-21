// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public final class rpp {
    public static final int cpmz = 0;
    public static final int cpna = 1;
    public static final int cpnb = 2;
    private static final int cpnc = Integer.MIN_VALUE;
    private static final String cpnd = "SFRuneAltarMeshRegistry";
    private static volatile boolean cpne = false;
    private static volatile int cpnf = Integer.MIN_VALUE;
    private static volatile int cpng = Integer.MIN_VALUE;
    private static volatile rpq[] cpnh = new rpq[0];
    private static volatile int cmjr = 0;

    private rpp() {
    }

    public static int fih(int n) {
        if (!cpne) {
            rpp.xkc();
        }
        return rpp.ace(n, cpnf, cpng);
    }

    public static int ace(int n, int n2, int n3) {
        if (((long)n - (long)n2) * ((long)n - (long)n3) != 0L) {
            return 0;
        }
        return n == n2 ? 1 : 2;
    }

    private static synchronized void xkc() {
        if (cpne) {
            return;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (sFListItemTree == null) {
            return;
        }
        cpnf = rpp.aag(sFListItemTree, "r_Rune Altar Placeholder");
        cpng = rpp.aag(sFListItemTree, "r_Rune Glyph Ring");
        cpne = true;
    }

    private static int aag(SFListItemTree sFListItemTree, String string) {
        int n = sFListItemTree.arm(string);
        if (n > 0) {
            return n;
        }
        nhv.aav(4, cpnd, "resource '" + string + "' is not in the client's resourcetree.xml: those rune models are never tinted (client data older than the jar?)");
        return Integer.MIN_VALUE;
    }

    public static synchronized void aaa(cjc cjc2, int n) {
        rpq[] rpqArray;
        if (cjc2 == null || n != 1 && n != 2) {
            return;
        }
        rpq[] rpqArray2 = cpnh;
        int n2 = rpp.aaa(rpqArray2, cjc2);
        if (n2 >= 0) {
            if (rpqArray2[n2].cpnj == n) {
                return;
            }
            rpqArray = (rpq[])rpqArray2.clone();
            rpqArray[n2] = new rpq(cjc2, n);
        } else {
            rpqArray = Arrays.copyOf(rpqArray2, rpqArray2.length + 1);
            rpqArray[rpqArray2.length] = new rpq(cjc2, n);
        }
        cpnh = rpqArray;
        ++cmjr;
    }

    public static synchronized void aah(cjc cjc2) {
        if (cjc2 == null) {
            return;
        }
        rpq[] rpqArray = cpnh;
        int n = rpp.aaa(rpqArray, cjc2);
        if (n < 0) {
            return;
        }
        rpq[] rpqArray2 = new rpq[rpqArray.length - 1];
        System.arraycopy(rpqArray, 0, rpqArray2, 0, n);
        System.arraycopy(rpqArray, n + 1, rpqArray2, n, rpqArray.length - n - 1);
        cpnh = rpqArray2;
        ++cmjr;
    }

    private static int aaa(rpq[] rpqArray, cjc cjc2) {
        for (int i = 0; i < rpqArray.length; ++i) {
            if (rpqArray[i].cpni != cjc2) continue;
            return i;
        }
        return -1;
    }

    public static int xkd() {
        return cmjr;
    }

    public static int size() {
        return cpnh.length;
    }

    public static rpq aaa(int n, float f, float f2, float f3, float f4) {
        rpq[] rpqArray = cpnh;
        rpq rpq2 = null;
        float f5 = f4 * f4;
        for (int i = 0; i < rpqArray.length; ++i) {
            float f6;
            rpq rpq3 = rpqArray[i];
            if (rpq3.cpnj != n || !((f6 = rpq3.abt(f, f2, f3)) <= f5)) continue;
            rpq2 = rpq3;
            f5 = f6;
        }
        return rpq2;
    }

    public static synchronized void clear() {
        if (cpnh.length == 0) {
            return;
        }
        cpnh = new rpq[0];
        ++cmjr;
    }
}

