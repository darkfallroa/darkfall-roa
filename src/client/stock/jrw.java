// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public final class jrw {
    public static final int asqx = 0;
    public static final int asrb = 1;
    public static final int asrc = 2;
    public static final int asrn = 3;
    public static final int asro = 4;
    public static final int asrp = 5;
    public static final int asrx = 6;
    private static final int[] asry = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 11, 12, 13};

    private jrw() {
    }

    public static int aae(cce cce2) {
        return jrw.aaa(cce2.ID, cce2.AvailabilityTimeWindow, jrw.aaf(cce2), jrw.adr(cce2.ofp), cce2.ofk);
    }

    public static boolean aab(cce cce2, int n) {
        return jrw.aad(jrw.aae(cce2), jrw.adr(cce2.ofp), n);
    }

    public static boolean aad(int n, boolean bl, int n2) {
        if (n == n2) {
            return true;
        }
        if (n != 2) {
            return false;
        }
        return n2 == (bl ? 3 : 1);
    }

    public static int aaa(int n, long l, boolean bl, boolean bl2, int n2) {
        if (l > 0L) {
            return l <= 86400000L ? 4 : 5;
        }
        if (bl) {
            return 2;
        }
        if (jrw.enn(n)) {
            return 0;
        }
        if (bl2) {
            return n2 <= 1 ? 0 : 3;
        }
        return 1;
    }

    public static boolean aaf(cce cce2) {
        return cce2.ofu.length > 0 || cce2.ofv.length > 0;
    }

    public static boolean enn(int n) {
        for (int i = 0; i < asry.length; ++i) {
            if (asry[i] != n) continue;
            return true;
        }
        return false;
    }

    public static boolean adr(int[] nArray) {
        if (nArray == null) {
            return false;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (sFListItemTree == null) {
            return false;
        }
        for (int i = 0; i < nArray.length; ++i) {
            int n = nArray[i];
            if (n <= 0 || !sFListItemTree.adz(n, SFResourceConstants.ucn)) continue;
            return true;
        }
        return false;
    }
}

