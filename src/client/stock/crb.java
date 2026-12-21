// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;

public class crb {
    public static final int qxv = 1;
    public static final int qxw = 2;
    public static final int qxx = 3;
    public static final int qxy = 4;
    public static final int qxz = 5;
    public static final int qya = 6;
    public static final int qyb = 7;
    public static final int qyc = 8;

    public static boolean bhz(int n) {
        return SFGamelogicInfo.sby().adz(n, SFResourceConstants.usn);
    }

    public static boolean bia(int n) {
        return SFGamelogicInfo.sby().adz(n, SFResourceConstants.usu);
    }

    public static boolean bib(int n) {
        return SFGamelogicInfo.sby().adz(n, SFResourceConstants.usg);
    }

    public static boolean bic(int n) {
        return SFGamelogicInfo.sby().adz(n, SFResourceConstants.usd);
    }

    public static boolean bid(int n) {
        if (n == 1) {
            return true;
        }
        if (n == 5) {
            return true;
        }
        return n == 6;
    }

    public static boolean adg(int n, int n2) {
        if (!SFDarkfallConstants.aak(n2)) {
            assert (false);
            return false;
        }
        if (n == SFResourceConstants.uso || n == SFResourceConstants.usv || n == SFResourceConstants.ush) {
            return n2 == 1;
        }
        if (n == SFResourceConstants.usp || n == SFResourceConstants.usq || n == SFResourceConstants.uss || n == SFResourceConstants.usw || n == SFResourceConstants.usx || n == SFResourceConstants.usz || n == SFResourceConstants.usi || n == SFResourceConstants.usj || n == SFResourceConstants.usl) {
            return n2 == 2 || n2 == 3 || n2 == 5;
        }
        if (n == SFResourceConstants.ust || n == SFResourceConstants.usr || n == SFResourceConstants.uta || n == SFResourceConstants.usy || n == SFResourceConstants.usm || n == SFResourceConstants.usk) {
            return n2 == 6 || n2 == 4;
        }
        nhv.acz("SFBindStoneTypes", "canBindToGreaterStone() Unhandled npc-city bindstone resource type: " + n);
        assert (false) : "Should never be here!";
        return false;
    }
}

