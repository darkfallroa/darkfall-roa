// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.structure.SFStructureStatus;
import spenefett.gamelogic.framework.object.territory.SFTerritoryMapConfig;
import spenefett.util.SFGUID;

public final class rou {
    public static final int cphj = -1;
    public static final int cphk = -2;

    private rou() {
    }

    public static boolean bww(SFGUID sFGUID) {
        return sFGUID != null && sFGUID.getNodeID() < 1024;
    }

    public static boolean fhe(int n) {
        return n > SFRaceAlliance.UNKNOWN.ordinal() && n < SFRaceAlliance.values().length;
    }

    public static int[] aaa(ros ros2, int n, String string, long l) {
        if (ros2 == null || !rou.fhe(n) || string == null || string.trim().length() == 0) {
            return new int[]{2, 0};
        }
        int n2 = ros2.aaa(n, string, l);
        if (n2 == 0) {
            return new int[]{n2, 0};
        }
        return new int[]{n2, Math.max(0, ros2.aal(n, l))};
    }

    public static int aaa(ros ros2, long l) {
        if (ros2 == null || !ros2.afh(l)) {
            return 0;
        }
        return Math.max(1, ros2.aal(-1, l));
    }

    public static int aaa(ros ros2, int n, long l) {
        if (ros2 == null || !rou.fhe(n)) {
            return -1;
        }
        if (ros2.afh(l)) {
            return -2;
        }
        int n2 = Math.max(0, ros2.aal(n, l));
        ros2.fhb(n);
        return n2;
    }

    public static String aaa(ros ros2, int n, int n2, long l) {
        if (ros2 == null) {
            return "faction siege cooldowns are not started yet on the stats node - try again in a moment";
        }
        if (n2 == -2) {
            return "stats node still rebuilding faction siege cooldowns after a restart - nothing cleared, try again in " + rou.aaa(ros2, l) + " s";
        }
        if (n2 < 0 || !rou.fhe(n)) {
            return "no such faction (" + n + ") - nothing cleared";
        }
        String string = SFRaceAlliance.getRaceAllianceFromOrdinal(n).name();
        if (n2 == 0) {
            return "faction siege cooldown for " + string + " was already free - nothing to clear";
        }
        return "faction siege cooldown cleared for " + string + " (" + rou.fhh(n2) + " was left); heartbeats of that declaration or anything older are ignored from now on, and a stats-node restart forgets this clear";
    }

    public static boolean aab(ros ros2, int n, long l) {
        if (ros2 == null || l <= 0L) {
            return false;
        }
        long l2 = ros2.fhc(n);
        return l2 > 0L && l2 / 1000L == l / 1000L;
    }

    public static String fhf(int n) {
        if (n == 0) {
            return "GRANTED";
        }
        if (n == 1) {
            return "ON_COOLDOWN";
        }
        if (n == 2) {
            return "WARMING_UP";
        }
        return "UNKNOWN(" + n + ")";
    }

    public static String aaa(qcg qcg2, String string) {
        if (qcg2 == null || string == null) {
            return null;
        }
        qch qch2 = qcg2.cay(string);
        return qch2 == null ? null : qcg.normalizeTileCode(qch2.cdpo);
    }

    public static boolean fhg(int n) {
        if (n < 0 || n >= SFStructureStatus.values().length) {
            return false;
        }
        return SFStructureStatus.fromOrdinal(n).isFactionSiege();
    }

    public static boolean aaa(row row2, String string, int n, long l) {
        if (row2 == null || string == null) {
            return false;
        }
        return row2.aaa(string, rou.fhg(n), l);
    }

    public static int aaa(byte[] byArray, row row2, Collection collection, long l) {
        if (byArray == null || row2 == null || collection == null) {
            return 0;
        }
        int n = 0;
        for (qch qch2 : collection) {
            int n2;
            int[] nArray;
            if (qch2 == null || qch2.cdpo == null || !row2.aai(qch2.cdpo, l) || (nArray = SFTerritoryMapConfig.gridFromTileCode(qch2.cdpo)) == null || (n2 = qci.akr(nArray[0], nArray[1])) < 0 || n2 >= byArray.length) continue;
            byArray[n2] = rpo.aaa(byArray[n2], true);
            ++n;
        }
        return n;
    }

    public static String fhh(int n) {
        if (n <= 0) {
            return "0:00:00";
        }
        int n2 = n / 3600;
        int n3 = n / 60 % 60;
        int n4 = n % 60;
        return n2 + ":" + (n3 < 10 ? "0" : "") + n3 + ":" + (n4 < 10 ? "0" : "") + n4;
    }
}

