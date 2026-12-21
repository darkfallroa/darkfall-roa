// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.sql.Timestamp;
import spenefett.gamelogic.framework.stats.database.SFStatsDatabaseObject;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public abstract class dzs
extends SFStatsDatabaseObject {
    protected dzs() {
    }

    public static String aaa(Timestamp timestamp, SFGUID sFGUID, int n, int n2, int n3, int n4) {
        return timestamp == null || sFGUID == null ? null : "INSERT INTO clan_membership_transactions (GameID, WorldID, TimeStamp, ClanGUID, CharacterID, TargetCharacterID, ClanMemberOperation, MemberNewAccessLevel) VALUES(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + dzs.aoj(timestamp.toString()) + ", " + sFGUID.getGUID() + ", " + n + ", " + n2 + ", " + n3 + ", " + n4 + ")";
    }

    public static String aaa(Timestamp timestamp, SFGUID sFGUID, SFGUID sFGUID2, int n, int n2) {
        return timestamp == null || sFGUID == null || sFGUID2 == null ? null : "INSERT INTO clan_politics_transactions (GameID, WorldID, TimeStamp, ThisClanGUID, OtherClanGUID, CharacterID, ClanPoliticType) VALUES(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + dzs.aoj(timestamp.toString()) + ", " + sFGUID.getGUID() + ", " + sFGUID2.getGUID() + ", " + n + ", " + n2 + ")";
    }

    public static String aab(SFGUID sFGUID, String string, SFGUID sFGUID2, String string2, int n) {
        return sFGUID == null || string == null || sFGUID2 == null || string2 == null ? null : "INSERT INTO city_found_history (GameID, WorldID, ClanGUID, ClanName, ObjectGUID, ObjectName, ObjectType) VALUES(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + sFGUID.getGUID() + ", " + dzs.aoj(string) + ", " + sFGUID2.getGUID() + ", " + dzs.aoj(string2) + ", " + n + ")";
    }

    public static String aaa(int n, SFGUID sFGUID, SFGUID sFGUID2, String string, int n2, int n3) {
        return sFGUID == null || sFGUID2 == null || string == null ? null : "INSERT INTO clan_city_ownership_history (ChallengeID, GameID, WorldID, ChallengerClanGUID, ObjectGUID, ObjectName, ObjectType, ObjectStatus) VALUES(" + n + ", " + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + sFGUID.getGUID() + ", " + sFGUID2.getGUID() + ", " + dzs.aoj(string) + ", " + n2 + ", " + n3 + ")";
    }

    public static String aaa(SFGUID sFGUID, SFGUID sFGUID2, String string, int n, String string2, String string3, int n2, Timestamp timestamp) {
        return sFGUID == null || sFGUID2 == null || string == null || string2 == null || string3 == null || timestamp == null ? null : "INSERT INTO clan_city_structure_history (GameID, WorldID, ClanGUID, ObjectGUID, ObjectName, ObjectType, ResourceName, DisplayName, Status, TimeStamp) VALUES(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + sFGUID.getGUID() + ", " + sFGUID2.getGUID() + ", " + dzs.aoj(string) + ", " + n + ", " + dzs.aoj(string2) + ", " + dzs.aoj(string3) + ", " + n2 + ", " + dzs.aoj(timestamp.toString()) + ")";
    }

    public static String aaa(SFGUID sFGUID, String string, SFGUID sFGUID2, String string2, int n, SFVector3 sFVector3, Timestamp timestamp, int n2) {
        return sFGUID == null || string == null || sFGUID2 == null || string2 == null || sFVector3 == null || timestamp == null ? null : "INSERT INTO clan_fortress_history (GameID, WorldID, ClanGUID, ClanName, FortressGUID, FortressName, CharacterID, PositionX, PositionY, PositionZ, Timestamp, Reason) VALUES(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + sFGUID.getGUID() + ", " + dzs.aoj(string) + ", " + sFGUID2.getGUID() + ", " + dzs.aoj(string2) + ", " + n + ", " + sFVector3.x + ", " + sFVector3.y + ", " + sFVector3.z + ", " + dzs.aoj(timestamp.toString()) + ", " + n2 + ")";
    }

    public static String aaa(SFGUID sFGUID, Timestamp timestamp, int n, String string, String string2) {
        return sFGUID == null || timestamp == null || string == null || string2 == null ? null : "INSERT INTO clan_all_events (GameID, WorldID, ClanGUID, TimeStamp, EventType, MainParameter, Parameters) VALUES(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + sFGUID.getGUID() + ", " + dzs.aoj(timestamp.toString()) + ", " + n + ", " + dzs.aoj(string) + ", " + (string2.isEmpty() ? "''" : dzs.aoj(string2)) + ")";
    }

    public static String aaa(Timestamp timestamp, SFGUID sFGUID, int n, String string, int n2, String string2, int n3, SFGUID sFGUID2) {
        return timestamp == null || sFGUID == null || string == null ? null : "CALL updateClanVaultTables(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + dzs.aoj(timestamp.toString()) + ", " + sFGUID.getGUID() + ", " + n + ", " + dzs.aoj(string) + ", " + n2 + ", " + dzs.aoj(string2 == null ? "null" : string2) + ", " + n3 + ", " + (sFGUID2 == null ? 0L : sFGUID2.getGUID()) + ")";
    }
}

