// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public final class qbc {
    public static final int aawn = 0;
    public static final int asrw = 1;
    public static final int asrz = 2;
    public static final int assp = 3;
    public static final int assq = 4;
    public static final int cckm = 5;
    public static final int ccme = -1;
    private static final Map ccmf = ner.rzk();

    private qbc() {
    }

    public static int efn(int n) {
        if (n == SFResourceConstants.uph || n == SFResourceConstants.upi) {
            return 0;
        }
        if (n == SFResourceConstants.upj) {
            return 1;
        }
        if (n == SFResourceConstants.upk || n == SFResourceConstants.upl) {
            return 2;
        }
        if (n == SFResourceConstants.upm) {
            return 3;
        }
        if (n == SFResourceConstants.upo) {
            return 4;
        }
        return -1;
    }

    public static int aai(int n, int[] nArray) {
        Integer n2 = (Integer)ccmf.get(n);
        if (n2 != null) {
            return n2;
        }
        int n3 = -1;
        if (nArray != null) {
            SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
            for (int i = 0; i < nArray.length; ++i) {
                int n4;
                int n5 = nArray[i];
                if (n5 <= 0 || sFListItemTree == null || !sFListItemTree.adz(n5, SFResourceConstants.ucn) || (n4 = qbc.efn(SFResourceConstants.bsg(n5))) <= n3) continue;
                n3 = n4;
            }
        }
        return n3 != -1 ? n3 : 0;
    }

    public static boolean acq(long l) {
        return l == 86400000L;
    }

    public static boolean acv(long l) {
        return l == 604800000L;
    }

    static {
        ccmf.put(185, 0);
        ccmf.put(187, 0);
        ccmf.put(194, 0);
        ccmf.put(197, 0);
        ccmf.put(203, 0);
        ccmf.put(259, 1);
        ccmf.put(261, 1);
        ccmf.put(267, 1);
        ccmf.put(269, 1);
        ccmf.put(270, 1);
    }
}

