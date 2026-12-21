// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;

public final class riz {
    public static final String cnby = "faction_war_col_rank";
    public static final String cnbz = "faction_war_col_player";
    public static final String cnca = "faction_war_col_alliance";
    public static final String cncb = "faction_war_col_score";
    public static final String cncc = "faction_war_col_kills";
    public static final String cncd = "faction_war_col_assists";
    public static final String cnce = "faction_war_col_captures";
    public static final String cncf = "faction_war_col_defences";
    public static final String cncg = "faction_war_col_players";
    public static final String cnch = "-";
    public static final int cnci = 7;
    public static final int cncj = -1;
    public static final int cnck = 0;
    public static final int cncl = 1;
    public static final int cncm = 2;
    public static final int cncn = 3;
    public static final int cnco = -1;
    private static final SFRaceAlliance[] cncp = new SFRaceAlliance[]{SFRaceAlliance.ALFAR, SFRaceAlliance.WOLF, SFRaceAlliance.HUMAN};

    private riz() {
    }

    public static boolean exk(int n) {
        return n == 16 || n == 17 || n == 18 || n == 21;
    }

    public static String anc(int n, int n2) {
        return n + "|" + n2;
    }

    public static rja act(String string, int n) {
        String[] stringArray;
        int n2 = 1;
        int n3 = n;
        if (string != null && (stringArray = string.trim().split("\\|", -1)).length == 2) {
            int n4 = riz.acu(stringArray[0], -1);
            int n5 = riz.acu(stringArray[1], -1);
            if (rjj.exq(n4)) {
                n2 = n4;
            }
            if (riz.exl(n5)) {
                n3 = n5;
            }
        }
        return new rja(n2, n3);
    }

    private static boolean exl(int n) {
        for (SFRaceAlliance sFRaceAlliance : cncp) {
            if (sFRaceAlliance.ordinal() != n) continue;
            return true;
        }
        return false;
    }

    public static String[] exm(int n) {
        switch (n) {
            case 16: {
                return new String[]{cnca, cncb, cncc, cncd, cnce, cncf, cncg};
            }
            case 17: {
                return new String[]{cnby, cnbz, cncb, cncc, cncd, cnce, cncf};
            }
            case 18: {
                return new String[]{cncb, cncc, cncd, cnce, cncf, cnby};
            }
            case 21: {
                Object[] objectArray = new String[7];
                Arrays.fill(objectArray, "");
                return objectArray;
            }
        }
        return new String[]{""};
    }

    public static String aaa(int n, rja rja2, int n2, int n3, int n4, int n5, long l, int n6, int n7) {
        int n8 = rjj.aag(rja2.cncq, l);
        String string = "game_id=" + n6 + " AND world_id=" + n7 + " AND period_type=" + rja2.cncq + " AND period_key=" + n8;
        String string2 = "faction_war_score_period";
        switch (n) {
            case 21: {
                return "SELECT race_alliance, points FROM faction_war_score_period WHERE game_id=" + n6 + " AND world_id=" + n7 + " AND period_type=3 AND period_key=0 AND character_id=" + n2 + " UNION ALL SELECT -1, CAST(COALESCE(SUM(cost), 0) AS SIGNED) FROM faction_war_points_purchase WHERE game_id=" + n6 + " AND world_id=" + n7 + " AND character_id=" + n2 + " AND refunded=0";
            }
            case 16: {
                return "SELECT a.race_alliance, a.points, a.kills, a.assists, a.captures, a.defences, (SELECT COUNT(*) FROM faction_war_score_period p WHERE p." + string.replace(" AND ", " AND p.") + " AND p.race_alliance=a.race_alliance) AS scorers FROM faction_war_alliance_period a WHERE a." + string.replace(" AND ", " AND a.") + " ORDER BY a.points DESC, a.race_alliance ASC";
            }
            case 17: {
                String string3 = string + " AND race_alliance=" + rja2.cncr;
                return "SELECT character_name, points, kills, assists, captures, defences, (SELECT COUNT(*) FROM faction_war_score_period WHERE " + string3 + ") AS total_entries FROM faction_war_score_period WHERE " + string3 + " ORDER BY points DESC, character_id ASC LIMIT " + n4 + "," + n5;
            }
            case 18: {
                return "SELECT me.points, me.kills, me.assists, me.captures, me.defences, (SELECT COUNT(*) + 1 FROM faction_war_score_period o WHERE o." + string.replace(" AND ", " AND o.") + " AND o.race_alliance=me.race_alliance AND o.points > me.points) AS standing FROM faction_war_score_period me WHERE me." + string.replace(" AND ", " AND me.") + " AND me.race_alliance=" + n3 + " AND me.character_id=" + n2;
            }
        }
        return null;
    }

    public static String[][] aaa(int n, String[][] stringArray, int n2) {
        switch (n) {
            case 16: {
                return riz.aaa(stringArray);
            }
            case 17: {
                String[][] stringArray2 = new String[stringArray.length][];
                for (int i = 0; i < stringArray.length; ++i) {
                    String[] stringArray3 = stringArray[i];
                    String string = riz.aae(stringArray3, 0);
                    stringArray2[i] = new String[]{String.valueOf(n2 + i + 1), string.length() == 0 ? cnch : string, riz.aae(stringArray3, 1), riz.aae(stringArray3, 2), riz.aae(stringArray3, 3), riz.aae(stringArray3, 4), riz.aae(stringArray3, 5)};
                }
                return stringArray2;
            }
            case 18: {
                if (stringArray.length == 0) {
                    return new String[0][];
                }
                String[] stringArray4 = stringArray[0];
                return new String[][]{{riz.aae(stringArray4, 0), riz.aae(stringArray4, 1), riz.aae(stringArray4, 2), riz.aae(stringArray4, 3), riz.aae(stringArray4, 4), riz.aae(stringArray4, 5)}};
            }
            case 21: {
                return new String[0][];
            }
        }
        return new String[0][];
    }

    public static String[][] aaa(String[][] stringArray, int n, rjr rjr2) {
        if (rjr2 == null || !rjr2.isValid()) {
            return new String[0][];
        }
        int n2 = 0;
        long l = 0L;
        long l2 = 0L;
        for (String[] stringArray2 : stringArray) {
            int n3 = riz.acu(riz.aae(stringArray2, 0), -2);
            int n4 = Math.max(0, riz.acu(riz.aae(stringArray2, 1), 0));
            if (n3 == -1) {
                l2 += (long)n4;
                continue;
            }
            l += (long)n4;
            if (n3 != n) continue;
            n2 = n4;
        }
        SFRaceAlliance sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromOrdinal(n);
        int n5 = rjr2.exu(n2);
        String string = rjr2.aaa(sFRaceAlliance, n5);
        String string2 = rjr2.aaa(sFRaceAlliance, n5 + 1);
        return new String[][]{{String.valueOf(n5), String.valueOf(rjr2.wuh()), string == null ? "" : string, String.valueOf(n2), String.valueOf(rjr2.exv(n5)), string2 == null ? "" : string2, String.valueOf(Math.max(0L, (long)rjr2.aeq(l) - l2))}};
    }

    public static int aco(String[] stringArray) {
        if (stringArray == null || stringArray.length < 7) {
            return 0;
        }
        int n = riz.acu(riz.aae(stringArray, 0), -1);
        int n2 = riz.acu(riz.aae(stringArray, 1), 0);
        if (n2 <= 0 || n < 0) {
            return 0;
        }
        if (n == 0) {
            return 1;
        }
        return n >= n2 ? 3 : 2;
    }

    private static String[][] aaa(String[][] stringArray) {
        String[][] stringArray2 = new String[cncp.length][];
        boolean[] blArray = new boolean[SFRaceAlliance.values().length];
        int n = 0;
        for (int i = 0; i < stringArray.length && n < stringArray2.length; ++i) {
            String[] stringArray3 = stringArray[i];
            int n2 = riz.acu(riz.aae(stringArray3, 0), -1);
            if (!riz.exl(n2) || blArray[n2]) continue;
            blArray[n2] = true;
            stringArray2[n++] = new String[]{String.valueOf(n2), riz.aae(stringArray3, 1), riz.aae(stringArray3, 2), riz.aae(stringArray3, 3), riz.aae(stringArray3, 4), riz.aae(stringArray3, 5), riz.aae(stringArray3, 6)};
        }
        for (SFRaceAlliance sFRaceAlliance : cncp) {
            if (blArray[sFRaceAlliance.ordinal()]) continue;
            stringArray2[n++] = new String[]{String.valueOf(sFRaceAlliance.ordinal()), "0", "0", "0", "0", "0", "0"};
        }
        return stringArray2;
    }

    public static int aaa(int n, String[][] stringArray) {
        switch (n) {
            case 16: {
                return cncp.length;
            }
            case 17: {
                return stringArray.length == 0 ? 0 : riz.acu(riz.aae(stringArray[0], stringArray[0].length - 1), stringArray.length);
            }
        }
        return stringArray.length;
    }

    private static String aae(String[] stringArray, int n) {
        if (stringArray == null || n < 0 || n >= stringArray.length || stringArray[n] == null) {
            return "";
        }
        return stringArray[n];
    }

    private static int acu(String string, int n) {
        try {
            return Integer.parseInt(string.trim());
        }
        catch (RuntimeException runtimeException) {
            try {
                double d = Double.parseDouble(string.trim());
                return d >= 2.147483647E9 ? Integer.MAX_VALUE : (d <= -2.147483648E9 ? Integer.MIN_VALUE : (int)d);
            }
            catch (RuntimeException runtimeException2) {
                return n;
            }
        }
    }
}

