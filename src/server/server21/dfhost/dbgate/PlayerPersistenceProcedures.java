package dfhost.dbgate;

import java.util.List;

















public final class PlayerPersistenceProcedures {
    private PlayerPersistenceProcedures() { }

    private static final String[] MED_COLS = {"GameID", "WorldID", "CharacterID", "CurrentMeditationPoints", "SkillProgressList",
            "OfflineSkillingEnabled", "ContinueSkilling"};
    private static final String[] KEY = {"GameID", "WorldID", "CharacterID"};

    public static void register(SqlEngine sql) {
        StoreCharacterChanges.register(sql);
        sql.register("loadPlayerDBPersistence", new SqlEngine.Procedure() {
            public SqlEngine.Result call(SqlEngine e, List<Object> a) {
                return load(e, a);
            }
        });

        sql.declare("meditation_poll GameID:INT WorldID:INT CharacterID:INT Points:INT key=GameID,WorldID,CharacterID");
        sql.register("scanMeditationPollTable", new SqlEngine.Procedure() {
            public SqlEngine.Result call(SqlEngine e, List<Object> a) {
                return poll(e, a);
            }
        });
        sql.register("updatePlayerName", new SqlEngine.Procedure() {
            public SqlEngine.Result call(SqlEngine e, List<Object> a) {
                return rename(e, a);
            }
        });
    }









    static SqlEngine.Result poll(SqlEngine e, List<Object> a) {
        SqlEngine.Result out = new SqlEngine.Result();
        out.names = new String[] {"CharacterID", "Points"};
        out.types = new SqlEngine.Type[] {SqlEngine.Type.INT, SqlEngine.Type.INT};
        if (a == null || a.size() < 2) return out;
        String where = " WHERE GameID=" + num(a.get(0)) + " AND WorldID=" + num(a.get(1));
        SqlEngine.Result r = e.execute("SELECT CharacterID, Points FROM meditation_poll" + where);
        if (r.rows.isEmpty()) {
            out.summary = "scanMeditationPollTable: nothing pending";
            return out;
        }
        java.util.Map<Long, Long> sum = new java.util.LinkedHashMap<Long, Long>();
        for (Object[] row : r.rows) {
            long m = num(row[0]), p = num(row[1]);
            if (m <= 0 || p <= 0) continue;
            Long had = sum.get(m);
            sum.put(m, Math.min(100000L, (had == null ? 0L : had) + p));
        }
        e.execute("DELETE FROM meditation_poll" + where);
        for (java.util.Map.Entry<Long, Long> en : sum.entrySet()) {
            out.rows.add(new Object[] {en.getKey(), en.getValue()});
        }
        out.summary = "scanMeditationPollTable: " + out.rows.size() + " character(s) get meditation points";
        return out;
    }






    static SqlEngine.Result rename(SqlEngine e, List<Object> a) {
        SqlEngine.Result out = new SqlEngine.Result();
        if (a == null || a.size() < 6) {
            throw new SqlEngine.Unsupported("procedure expects 6 arguments, got " + (a == null ? 0 : a.size()));
        }
        long m = num(a.get(2));
        SqlEngine.Result r = e.execute("UPDATE login_characters SET FirstName=" + ClanProcedures.str(a, 4) + ", LastName=" + ClanProcedures.str(a, 5)
                + " WHERE GameID=" + num(a.get(0)) + " AND WorldID=" + num(a.get(1)) + " AND CharacterID=" + m);
        out.rowsAffected = r.rowsAffected;
        out.errorCode = r.errorCode != 0 ? r.errorCode : r.rowsAffected == 0 ? 1105 : 0;
        out.summary = "updatePlayerName " + m + " -> " + a.get(4) + " " + a.get(5) + ": " + r.rowsAffected + " row(s)";
        return out;
    }

    private static long num(Object o) {
        if (o instanceof Number) return ((Number) o).longValue();
        try { return (long) Double.parseDouble(String.valueOf(o).trim()); } catch (Exception x) { return 0L; }
    }

    static SqlEngine.Result load(SqlEngine e, List<Object> a) {
        SqlEngine.Result out = new SqlEngine.Result();
        if (a == null || a.size() < 3) {
            return out;
        }
        long g = num(a.get(0)), w = num(a.get(1)), m = num(a.get(2));
        String where = " WHERE GameID=" + g + " AND WorldID=" + w + " AND CharacterID=" + m;
        SqlEngine.Result med = e.execute("SELECT CurrentMeditationPoints, SkillProgressList, OfflineSkillingEnabled, ContinueSkilling FROM meditation_player" + where);
        SqlEngine.Result info = e.execute("SELECT LastTimePrayed FROM player_info" + where);
        Object[] last = med.rows.isEmpty() ? null : med.rows.get(med.rows.size() - 1);
        Object prayed = info.rows.isEmpty() ? null : info.rows.get(0)[0];
        if (last == null && prayed == null) {
            return out;
        }
        if (med.rows.size() > 1) {
            e.execute("DELETE FROM meditation_player" + where);
            e.upsertRow("meditation_player", MED_COLS, new Object[] {g, w, m, last[0], last[1], last[2], last[3]}, KEY, true);
        }
        out.names = new String[] {"CurrentMeditationPoints", "SkillProgressList", "OfflineSkillingEnabled", "ContinueSkilling", "LastTimePrayed"};
        out.types = new SqlEngine.Type[] {SqlEngine.Type.DOUBLE, SqlEngine.Type.STRING, SqlEngine.Type.INT, SqlEngine.Type.INT, SqlEngine.Type.BIGINT};
        out.rows.add(new Object[] {
                last == null ? null : last[0],
                last == null ? null : last[1],
                last == null ? null : last[2],
                last == null ? null : last[3],
                Long.valueOf(prayed == null ? 0L : num(prayed))});
        out.summary = "loadPlayerDBPersistence " + m + ": " + (last == null ? "no meditation row" : med.rows.size() + " meditation row(s)")
                + ", LastTimePrayed " + (prayed == null ? "-" : String.valueOf(num(prayed)));
        return out;
    }
}
