// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class rpd {
    public static final int cpjl = 18508;
    public static final String cpjm = "captured";
    public static final String cpjn = "neutral";
    public static final String cpjo = "bindstone_killed";
    public static final String cpjp = "gm_change_owner";
    public static final String cpjq = "reset";
    public static final String cpjr = "unknown";
    public static final String cpjs = "clan";
    public static final String cpjt = "race";
    public static final String cpju = "neutral";
    public static final String cpjv = "lawful";
    public static final String cpjw = "lawless";

    private rpd() {
    }

    public static void aaa(ekm ekm2, SFGUID sFGUID, String string) {
        mam mam2 = (mam)ekm2.aaq(259, sFGUID, ebq.abdb);
        mam2.blg("Darkfall");
        mam2.dmf(18508);
        mam2.blh(string);
        ekm2.aab(mam2);
    }

    public static boolean aaa(SFMiddlewareMessage sFMiddlewareMessage, String string) {
        if (sFMiddlewareMessage.log() != 260) {
            return false;
        }
        man man2 = (man)sFMiddlewareMessage;
        if (man2.qqw() != 18508) {
            return false;
        }
        noo noo2 = man2.qrc();
        if (noo2 == null || noo2.lrj() != 0) {
            nhv.aav(5, "SFHoldingCaptureLog", "capture log INSERT failed for " + string + ", error code: " + (noo2 != null ? noo2.lrj() : -1) + " (1146 = table missing: apply holding_capture_logging.sql)");
        }
        return true;
    }

    public static String aaa(String string, SFGUID sFGUID, String string2, String string3, SFRaceAlliance sFRaceAlliance, SFRaceAlliance sFRaceAlliance2, String string4, SFVector3 sFVector3) {
        return "INSERT INTO faction_holding_capture_log (game_id, world_id, holding_name, holding_guid, holding_type, event, previous_owner, new_owner, cause, position_x, position_y, position_z, tile_id) VALUES (" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + rpd.cbq(string) + ", " + rpd.cbq(rpd.bwx(sFGUID)) + ", " + rpd.cbq(string2) + ", " + rpd.cbq(string3) + ", " + rpd.cbq(rpd.aar(sFRaceAlliance)) + ", " + rpd.cbq(rpd.aar(sFRaceAlliance2)) + ", " + rpd.cbq(string4) + ", " + rpd.ani(sFVector3) + ", " + rpd.cbq(rpd.anj(sFVector3)) + ")";
    }

    public static String aaa(String string, String string2, SFGUID sFGUID, boolean bl, rpe rpe2, rpe rpe3, int n, String string3, SFVector3 sFVector3) {
        return "INSERT INTO glyph_capture_log (game_id, world_id, tile_id, tile_name, stone_guid, glyph_mode, previous_owner_type, previous_owner_name, previous_owner_clan_guid, new_owner_type, new_owner_name, new_owner_clan_guid, capturing_character_id, capturing_character_name, position_x, position_y, position_z) VALUES (" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + rpd.cbq(string) + ", " + rpd.cbq(string2) + ", " + rpd.cbq(rpd.bwx(sFGUID)) + ", " + rpd.cbq(bl ? cpjv : cpjw) + ", " + rpd.cbq(rpe2.cpjx) + ", " + rpd.cbq(rpe2.cpjy) + ", " + rpd.bwy(rpe2.cpjz) + ", " + rpd.cbq(rpe3.cpjx) + ", " + rpd.cbq(rpe3.cpjy) + ", " + rpd.bwy(rpe3.cpjz) + ", " + n + ", " + rpd.cbq(string3) + ", " + rpd.ani(sFVector3) + ")";
    }

    private static String aar(SFRaceAlliance sFRaceAlliance) {
        return sFRaceAlliance == null || sFRaceAlliance == SFRaceAlliance.UNKNOWN ? "neutral" : sFRaceAlliance.name();
    }

    private static String bwx(SFGUID sFGUID) {
        return sFGUID == null ? "" : sFGUID.toString();
    }

    private static String bwy(SFGUID sFGUID) {
        return sFGUID == null ? "NULL" : rpd.cbq(sFGUID.toString());
    }

    private static String cbq(String string) {
        return ebq.aoj(string == null ? "" : string);
    }

    private static String ani(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return "0, 0, 0";
        }
        return sFVector3.x + ", " + sFVector3.y + ", " + sFVector3.z;
    }

    private static String anj(SFVector3 sFVector3) {
        String string = sFVector3 == null ? null : SFDarkfallConfig.ajj(sFVector3);
        return string == null ? "" : string;
    }
}

