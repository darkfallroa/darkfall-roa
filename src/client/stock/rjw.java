// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedHashMap;
import java.util.List;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public final class rjw {
    public static final int cngq = 0x4B000000;
    private static final long cngr = 120000L;
    private static final rjh cngs = new rjh();

    private rjw() {
    }

    public static void aaa(ekm ekm2, SFGUID sFGUID, List list, long l) {
        String string;
        String string2 = rjw.aag(list, SFDarkfallConfig.abkw, SFDarkfallConfig.abkx);
        if (string2 == null) {
            return;
        }
        rjw.aaa(ekm2, sFGUID, string2);
        String string3 = rjw.aaa(list, l, SFDarkfallConfig.abkw, SFDarkfallConfig.abkx);
        if (string3 != null) {
            rjw.aaa(ekm2, sFGUID, string3);
        }
        if ((string = rjw.aab(list, l, SFDarkfallConfig.abkw, SFDarkfallConfig.abkx)) != null) {
            rjw.aaa(ekm2, sFGUID, string);
        }
    }

    private static void aaa(ekm ekm2, SFGUID sFGUID, String string) {
        rjw.aaa(ekm2, sFGUID, string, 0);
    }

    static void aaa(ekm ekm2, SFGUID sFGUID, String string, int n) {
        long l = System.currentTimeMillis();
        cngs.aai(l, 120000L);
        int n2 = cngs.aaa(new rjy(string, n), l);
        mam mam2 = (mam)ekm2.aaq(259, sFGUID, ebq.abdb);
        mam2.blg("Darkfall");
        mam2.dmf(0x4B000000 | n2);
        mam2.blh(string);
        ekm2.aab(mam2);
    }

    public static boolean eyb(int n) {
        return (n & 0xFF000000) == 0x4B000000;
    }

    public static boolean aaa(ekm ekm2, SFMiddlewareMessage sFMiddlewareMessage, String string) {
        if (sFMiddlewareMessage.log() != 260) {
            return false;
        }
        man man2 = (man)sFMiddlewareMessage;
        if (!rjw.eyb(man2.qqw())) {
            return false;
        }
        rjy rjy2 = (rjy)cngs.exp(man2.qqw());
        noo noo2 = man2.qrc();
        if (noo2 != null && noo2.lrj() == 0) {
            return true;
        }
        int n = noo2 != null ? noo2.lrj() : -1;
        int n2 = rjy2 == null ? 0 : rjy2.cnha + 1;
        boolean bl = rjy2 != null && ekm2 != null && rjs.exw(n);
        nhv.aav(5, "SFFactionWarScoreLog", "faction war score write failed for " + string + ", error code: " + n + ", failure " + n2 + (bl ? ", will retry" : ", not retried (it may have applied, or would fail again)") + " (1146 = table missing: apply the faction_war_score migration)");
        if (bl) {
            rka.aaa(ekm2, rjy2.cngz, n2);
        }
        return true;
    }

    public static String aag(List list, int n, int n2) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("INSERT INTO ").append("faction_war_score_event").append(" (game_id, world_id, event_time, character_id, character_name, race_alliance, event_type, points,").append(" target_character_id, objective, tile_id) VALUES ");
        boolean bl = true;
        for (rjx rjx2 : list) {
            if (!bl) {
                stringBuilder.append(", ");
            }
            bl = false;
            stringBuilder.append('(').append(n).append(", ").append(n2).append(", UTC_TIMESTAMP(), ").append(rjx2.cngt).append(", ").append(rjw.cbq(rjx2.cngu)).append(", ").append(rjx2.afmq).append(", ").append(rjx2.cngv).append(", ").append(rjx2.cngw).append(", ").append(rjx2.abwe).append(", ").append(rjw.cbq(rjx2.cngx)).append(", ").append(rjw.cbq(rjx2.cngy)).append(')');
        }
        return stringBuilder.toString();
    }

    public static String aaa(List list, long l, int n, int n2) {
        LinkedHashMap<Object, rjz> linkedHashMap = new LinkedHashMap<Object, rjz>();
        if (list != null) {
            for (rjx rjx2 : list) {
                if (rjx2.cngw <= 0) continue;
                String string = rjx2.cngt + ":" + rjx2.afmq;
                rjz rjz2 = (rjz)linkedHashMap.get(string);
                if (rjz2 == null) {
                    rjz2 = new rjz();
                    rjz2.dfe = rjx2.cngt;
                    rjz2.afmq = rjx2.afmq;
                    linkedHashMap.put(string, rjz2);
                }
                rjz2.aaa(rjx2);
            }
        }
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("INSERT INTO ").append("faction_war_score_period").append(" (game_id, world_id, period_type, period_key, race_alliance, character_id, character_name,").append(" points, kills, assists, captures, defences) VALUES ");
        boolean bl = true;
        for (rjz rjz2 : linkedHashMap.values()) {
            for (int i = 0; i < 4; ++i) {
                if (!bl) {
                    stringBuilder.append(", ");
                }
                bl = false;
                stringBuilder.append('(').append(n).append(", ").append(n2).append(", ").append(i).append(", ").append(rjj.aag(i, l)).append(", ").append(rjz2.afmq).append(", ").append(rjz2.dfe).append(", ").append(rjw.cbq(rjz2.aai)).append(", ");
                rjw.aaa(stringBuilder, rjz2);
                stringBuilder.append(')');
            }
        }
        stringBuilder.append(" ON DUPLICATE KEY UPDATE ");
        rjw.aaa(stringBuilder);
        stringBuilder.append(", character_name = IF(VALUES(character_name) = '', character_name, VALUES(character_name))");
        return stringBuilder.toString();
    }

    public static String aab(List list, long l, int n, int n2) {
        LinkedHashMap<Integer, Object> linkedHashMap = new LinkedHashMap<Integer, Object>();
        if (list != null) {
            for (rjx rjx2 : list) {
                if (rjx2.cngw <= 0) continue;
                Object object = (rjz)linkedHashMap.get(rjx2.afmq);
                if (object == null) {
                    object = new rjz();
                    ((rjz)object).afmq = rjx2.afmq;
                    linkedHashMap.put(rjx2.afmq, object);
                }
                ((rjz)object).aaa(rjx2);
            }
        }
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("INSERT INTO ").append("faction_war_alliance_period").append(" (game_id, world_id, period_type, period_key, race_alliance,").append(" points, kills, assists, captures, defences) VALUES ");
        boolean bl = true;
        for (rjz rjz2 : linkedHashMap.values()) {
            for (int i = 0; i < 4; ++i) {
                if (!bl) {
                    stringBuilder.append(", ");
                }
                bl = false;
                stringBuilder.append('(').append(n).append(", ").append(n2).append(", ").append(i).append(", ").append(rjj.aag(i, l)).append(", ").append(rjz2.afmq).append(", ");
                rjw.aaa(stringBuilder, rjz2);
                stringBuilder.append(')');
            }
        }
        stringBuilder.append(" ON DUPLICATE KEY UPDATE ");
        rjw.aaa(stringBuilder);
        return stringBuilder.toString();
    }

    private static void aaa(StringBuilder stringBuilder, rjz rjz2) {
        stringBuilder.append(rjz2.cnfi).append(", ").append(rjz2.cnhb).append(", ").append(rjz2.cnhc).append(", ").append(rjz2.cnhd).append(", ").append(rjz2.cnhe);
    }

    private static void aaa(StringBuilder stringBuilder) {
        stringBuilder.append("points = points + VALUES(points), kills = kills + VALUES(kills), assists = assists + VALUES(assists),").append(" captures = captures + VALUES(captures), defences = defences + VALUES(defences)");
    }

    private static String cbq(String string) {
        return ebq.aoj(string);
    }
}

