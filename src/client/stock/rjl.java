// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rjl {
    public static final String cnee = "faction_war_points_purchase";

    private rjl() {
    }

    public static String aaa(int n, int n2, int n3, String string, int n4, String string2, int n5, int n6, long l, int n7, int n8) {
        String string3 = "faction_war_score_period";
        String string4 = " AND p.period_type=3 AND p.period_key=0";
        String string5 = "FLOOR(COALESCE((SELECT SUM(p.points) FROM " + string3 + " p WHERE p.game_id=" + n + " AND p.world_id=" + n2 + string4 + " AND p.character_id=" + n3 + "), 0) / " + Math.max(1, n7) + ")";
        String string6 = "COALESCE((SELECT SUM(b.cost) FROM faction_war_points_purchase b WHERE b.game_id=" + n + " AND b.world_id=" + n2 + " AND b.character_id=" + n3 + " AND b.refunded=0), 0) + " + n6;
        StringBuilder stringBuilder = new StringBuilder(string5 + " >= " + string6);
        if (n8 > 0) {
            stringBuilder.append(" AND COALESCE((SELECT MAX(s.points) FROM ").append(string3).append(" s WHERE s.game_id=").append(n).append(" AND s.world_id=").append(n2).append(" AND s.period_type=").append(3).append(" AND s.period_key=0 AND s.character_id=").append(n3).append(" AND s.race_alliance=").append(n4).append("), 0) >= ").append(n8);
        }
        String string7 = string == null ? "" : string;
        return "INSERT INTO faction_war_points_purchase (game_id, world_id, purchase_time, purchase_token, character_id, character_name, race_alliance, resource, quantity, cost, refunded) SELECT " + n + ", " + n2 + ", UTC_TIMESTAMP(), " + l + ", " + n3 + ", '" + dzm.atb(string7) + "', " + n4 + ", '" + dzm.atb(string2) + "', " + n5 + ", " + n6 + ", 0 FROM DUAL WHERE " + String.valueOf(stringBuilder);
    }

    public static String aaa(int n, int n2, int n3, long l) {
        return "UPDATE faction_war_points_purchase SET refunded=1 WHERE game_id=" + n + " AND world_id=" + n2 + " AND character_id=" + n3 + " AND purchase_token=" + l + " AND refunded=0";
    }

    public static String abs(int n, int n2, int n3) {
        return "SELECT CAST(COALESCE(SUM(cost), 0) AS SIGNED) FROM faction_war_points_purchase WHERE game_id=" + n + " AND world_id=" + n2 + " AND character_id=" + n3 + " AND refunded=0";
    }
}

