// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestOperationsResult;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class rqh {
    public static final String cpun = "r_Rune Altar Placeholder";
    public static final String cpuo = "r_Rune Glyph Ring";
    public static final String cpup = "r_Rune Altar Platform";
    public static final String cpuq = "r_Rune Altar Ladder";
    public static final boolean cpur = false;
    public static final double cpus = 30.0;
    public static final double cput = 60.0;
    public static final double cpuu = 10.0;
    public static final double cpuv = 10.0;
    public static final int cpuw = 3;
    public static final int cpux = 40;
    public static final int cpuy = 0;
    public static final int cpuz = 1;
    public static final int cpva = 2;
    public static final int cpvb = 0;
    public static final int cpvc = 1;
    public static final int cpvd = 2;
    public static final int cpve = 0;
    public static final int cpvf = 1;
    public static final int cpvg = 2;
    public static final int cpvh = 3;
    public static final int cpvi = 4;

    public static boolean cnh(String string) {
        return cpun.equals(string) || cpuo.equals(string) || cpup.equals(string) || cpuq.equals(string);
    }

    private rqh() {
    }

    public static SFClanConquestOperationsResult acv(int n, boolean bl) {
        switch (n) {
            case 0: {
                return SFClanConquestOperationsResult.OPERATION_SUCCESSFULL;
            }
            case 1: 
            case 10: {
                return SFClanConquestOperationsResult.RUNE_GLYPH_UNAVAILABLE;
            }
            case 2: 
            case 4: {
                return SFClanConquestOperationsResult.RUNE_BATTLE_ALREADY_RUNNING;
            }
            case 3: {
                return SFClanConquestOperationsResult.RUNE_GLYPH_PROTECTED;
            }
            case 5: {
                return SFClanConquestOperationsResult.RUNE_WINDOW_CLOSED;
            }
            case 6: {
                return bl ? SFClanConquestOperationsResult.GLYPH_CHALLENGE_RACE_UNKNOWN : SFClanConquestOperationsResult.PLAYER_NOT_CLANMEMBER_GLYPH;
            }
            case 7: {
                return bl ? SFClanConquestOperationsResult.RACE_ALLIANCE_ALREADY_CONTROLS_GLYPH : SFClanConquestOperationsResult.CLAN_ALREADY_CONTROLS_GLYPH;
            }
            case 8: {
                return SFClanConquestOperationsResult.GLYPH_OWNED_BY_ALLIED_CLAN;
            }
            case 9: {
                return SFClanConquestOperationsResult.RUNE_NOT_ENOUGH_PLAYERS;
            }
        }
        return SFClanConquestOperationsResult.GENERIC_ERROR;
    }

    public static boolean aaa(SFClanConquestOperationsResult sFClanConquestOperationsResult) {
        return sFClanConquestOperationsResult == SFClanConquestOperationsResult.RUNE_BATTLE_ALREADY_RUNNING || sFClanConquestOperationsResult == SFClanConquestOperationsResult.RUNE_GLYPH_PROTECTED || sFClanConquestOperationsResult == SFClanConquestOperationsResult.RUNE_WINDOW_CLOSED || sFClanConquestOperationsResult == SFClanConquestOperationsResult.RUNE_NOT_ENOUGH_PLAYERS || sFClanConquestOperationsResult == SFClanConquestOperationsResult.RUNE_GLYPH_UNAVAILABLE;
    }

    public static rrq aaa(boolean bl, SFGUID sFGUID, int n, String string) {
        if (bl) {
            return rrr.aat(SFRaceAlliance.getRaceAllianceFromOrdinal(n));
        }
        return rrr.abw(sFGUID, string);
    }

    public static rrq aaa(boolean bl, SFRaceAlliance sFRaceAlliance, SFGUID sFGUID, String string) {
        if (bl) {
            return rrr.aat(sFRaceAlliance);
        }
        return rrr.abw(sFGUID, string);
    }

    public static int aaa(Map map2, rrq rrq2) {
        if (map2 == null || rrq2 == null) {
            return 0;
        }
        Integer n = (Integer)map2.get(rrq2);
        return n == null ? 0 : Math.max(0, n);
    }

    public static SFGUID aaa(boolean bl, rrq rrq2, rrr rrr2, boolean bl2, List list, Map map2) {
        if (!bl || rrq2 == null || rrq2.isClan() || rrr2 == null || list == null || map2 == null) {
            return null;
        }
        for (SFGUID sFGUID : list) {
            rrk rrk2 = sFGUID == null ? null : (rrk)map2.get(sFGUID);
            if (rrk2 == null || !rrk2.bxu(bl2) || !rrq2.equals(rrr2.aaa(rrk2))) continue;
            return sFGUID;
        }
        return null;
    }

    public static boolean aab(long l, long l2, long l3) {
        if (l <= 0L) {
            return true;
        }
        long l4 = l2 - l;
        return l4 >= 0L && l4 >= l3;
    }

    public static int aaq(boolean bl, int n) {
        if (bl) {
            return 0;
        }
        return n == 0 ? 1 : 2;
    }

    public static long aac(long l, long l2, long l3) {
        if (rqh.aab(l, l2, l3)) {
            return 0L;
        }
        return Math.max(0L, l + l3 - Math.max(l2, l));
    }

    public static String afr(long l) {
        long l2 = Math.max(1L, (l + 59999L) / 60000L);
        long l3 = l2 / 60L;
        long l4 = l2 % 60L;
        String string = l3 > 0L ? l3 + " h " + l4 + " min" : l4 + " min";
        return "No faction points for this defence: this glyph already paid for an overcharge defence recently - it pays again in " + string + ".";
    }

    public static int aaa(rrq rrq2, int n, boolean bl, boolean bl2, rrq[] rrqArray, rrr rrr2, boolean bl3, Map map2, Set set2) {
        if (n == 0) {
            return 1;
        }
        if (rrq2 == null) {
            return 2;
        }
        if (!bl) {
            return 4;
        }
        int n2 = 0;
        for (int i = 0; i < 3; ++i) {
            rrq object;
            if ((n & 1 << i) == 0) continue;
            rrq rrq3 = object = rrqArray != null && i < rrqArray.length ? rrqArray[i] : null;
            if (object != null && rrq2.equals(object)) continue;
            ++n2;
        }
        if (n2 > bl2) {
            return 2;
        }
        if (map2 != null && rrr2 != null && set2 != null) {
            for (Map.Entry entry : map2.entrySet()) {
                rrq rrq4;
                rrk rrk2 = (rrk)entry.getValue();
                if (!set2.contains(entry.getKey()) || rrk2 == null || !rrk2.cqhy || !rrk2.fnf() || bl3 && rrk2.xpy() || (rrq4 = rrr2.aaa(rrk2)) == null || rrq4.equals(rrq2)) continue;
                return 3;
            }
        }
        return 0;
    }

    public static String apk(int n, int n2) {
        switch (n) {
            case 1: {
                return "No faction points for this defence: the attackers never took an altar.";
            }
            case 4: {
                return "No faction points for this defence: the attackers never drained the glyph below " + n2 + "% stability.";
            }
            case 2: {
                return "No faction points for this defence: an altar the attackers took was not won back.";
            }
            case 3: {
                return "No faction points for this defence: attackers were still at the glyph when the battle ended.";
            }
        }
        return null;
    }

    public static List aaa(SFGUID sFGUID3, rrq rrq2, rrr rrr2, boolean bl, Map map2) {
        ArrayList<SFGUID> arrayList = new ArrayList<SFGUID>();
        if (sFGUID3 == null) {
            return arrayList;
        }
        arrayList.add(sFGUID3);
        if (rrq2 == null || rrr2 == null || map2 == null) {
            return arrayList;
        }
        ArrayList<SFGUID> arrayList2 = new ArrayList<SFGUID>();
        for (Map.Entry entry : map2.entrySet()) {
            SFGUID sFGUID4 = (SFGUID)entry.getKey();
            rrk rrk2 = (rrk)entry.getValue();
            if (sFGUID4 == null || sFGUID4.equals(sFGUID3) || rrk2 == null || !rrk2.cqhy || bl && rrk2.xpy() || !rrq2.equals(rrr2.aaa(rrk2))) continue;
            arrayList2.add(sFGUID4);
        }
        arrayList2.sort((sFGUID, sFGUID2) -> Long.compare(sFGUID.getGUID(), sFGUID2.getGUID()));
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    public static List aaa(boolean bl, rrq rrq2, rrq rrq3, SFGUID sFGUID, rrr rrr2, boolean bl2, List list, Map map2) {
        if (!bl || rrq2 == null) {
            return new ArrayList();
        }
        SFGUID sFGUID2 = rrq2.equals(rrq3) && sFGUID != null ? sFGUID : rqh.aaa(bl, rrq2, rrr2, bl2, list, map2);
        return rqh.aaa(sFGUID2, rrq2, rrr2, bl2, map2);
    }

    public static int acw(int n, boolean bl) {
        if (n == 0 && bl) {
            return 4;
        }
        return n;
    }

    public static long aaa(int n, long l, long l2, double d) {
        if (n == 4) {
            return Math.max(0L, l - l2);
        }
        if (d > 0.0) {
            return (long)Math.ceil(d * 1000.0);
        }
        return 0L;
    }

    public static boolean aaa(int n, long l, long l2, boolean bl, boolean bl2) {
        return bl2 && n == 4 && l > l2 && !bl;
    }

    public static int afq(String string, String string2) {
        rrq rrq2;
        if (string == null ? string2 == null : string.equals(string2)) {
            return 0;
        }
        if (string2 == null && (rrq2 = rrq.aft(string, "")) != null && rrq2.isClan()) {
            return 1;
        }
        return 2;
    }

    public static boolean abl(boolean bl, boolean bl2) {
        return bl && bl2;
    }

    public static boolean acx(int n, boolean bl) {
        return !bl && (n == 1 || n == 2 || n == 3);
    }

    public static rrd aab(rrd rrd2) {
        rrd rrd3 = rpv.aaa(rrd2);
        if (rrd3 == null) {
            return null;
        }
        rrd3.cdkn = rqr.aaa(rqr.fjb(rrd3.cdkn), rqr.fjc(rrd3.cdkn), true, rqr.fje(rrd3.cdkn), rqr.fjg(rrd3.cdkn), rqr.fjf(rrd3.cdkn));
        rrd3.cqge = rqr.anv(0.0);
        return rrd3;
    }

    public static boolean aaa(boolean bl, boolean[] blArray) {
        if (!bl || blArray == null || blArray.length != 3) {
            return false;
        }
        for (int i = 0; i < blArray.length; ++i) {
            if (blArray[i]) continue;
            return false;
        }
        return true;
    }

    public static boolean aad(boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        return bl && bl2 && bl3 && bl4;
    }

    public static SFVector3 aaa(rpn rpn2, int n) {
        return new SFVector3(rpn2.fib(n), rpn2.fic(n), rpn2.fid(n));
    }

    public static SFVector3[] aaa(rpn rpn2) {
        SFVector3[] sFVector3Array = new SFVector3[3];
        for (int i = 0; i < sFVector3Array.length; ++i) {
            sFVector3Array[i] = rqh.aaa(rpn2, i);
        }
        return sFVector3Array;
    }

    public static nir bgd(float f) {
        return new nir(new SFVector3(0.0f, 1.0f, 0.0f), (float)Math.toRadians(rqh.bge(f)));
    }

    private static float bge(float f) {
        return Float.isNaN(f) || Float.isInfinite(f) ? 0.0f : f;
    }

    public static SFVector3 aab(rpn rpn2, int n) {
        return rqh.aan(rpn2.fib(n), rpn2.fic(n), rpn2.fid(n), rpn2.fie(n));
    }

    public static SFVector3 aan(float f, float f2, float f3, float f4) {
        double[] dArray = rqh.aaa(-0.2, -0.1, f4);
        return new SFVector3((float)((double)f - dArray[0]), (float)((double)f2 - 6.734), (float)((double)f3 - dArray[1]));
    }

    public static nir bgf(float f) {
        return rqh.bgd(f);
    }

    public static SFVector3 aaa(rpn rpn2, int n, int n2) {
        return rqh.aaa(rpn2.fib(n), rpn2.fic(n), rpn2.fid(n), rpn2.fie(n), n2);
    }

    public static SFVector3 aaa(float f, float f2, float f3, float f4, int n) {
        double[] dArray = rqj.fiv(n);
        double[] dArray2 = rqh.aaa(-0.2, -0.1, f4);
        double[] dArray3 = rqh.aaa(dArray[0], dArray[2], f4);
        return new SFVector3((float)((double)f - dArray2[0] + dArray3[0]), (float)((double)f2 - 6.734 + dArray[1]), (float)((double)f3 - dArray2[1] + dArray3[1]));
    }

    public static nir bgg(float f) {
        return rqh.bgd(rqh.bge(f) + 0.0f);
    }

    private static double[] aaa(double d, double d2, float f) {
        double d3 = Math.toRadians(rqh.bge(f));
        double d4 = Math.cos(d3);
        double d5 = Math.sin(d3);
        return new double[]{d * d4 + d2 * d5, -d * d5 + d2 * d4};
    }

    public static boolean afr(String string, String string2) {
        if (string == null || string2 == null) {
            return false;
        }
        String string3 = string.trim();
        return !string3.isEmpty() && string3.equalsIgnoreCase(string2.trim());
    }

    public static long aar(double d, double d2) {
        if (Double.isNaN(d) || Double.isNaN(d2) || d2 <= d) {
            return 0L;
        }
        return Math.round((d2 - d) * 1000.0);
    }

    public static List adb(String string, int n) {
        ArrayList<String> arrayList = new ArrayList<String>();
        if (string != null) {
            for (String string2 : string.split("\n", -1)) {
                String string3;
                String string4 = string3 = string2.endsWith("\r") ? string2.substring(0, string2.length() - 1) : string2;
                if (string3.trim().isEmpty()) continue;
                arrayList.add(string3);
            }
        }
        int n2 = Math.max(0, n);
        if (arrayList.size() <= n2) {
            return arrayList;
        }
        ArrayList<CallSite> arrayList2 = new ArrayList<CallSite>(arrayList.subList(0, n2));
        arrayList2.add((CallSite)((Object)("... " + (arrayList.size() - n2) + " more line(s) suppressed")));
        return arrayList2;
    }
}

