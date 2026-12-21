// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan.conquest;

import java.util.Map;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$DataType;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SFClanConquestAttackerLossCondition;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SFClanConquestWagerDivision;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SettingID;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$ValidationResult;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$ValidationRule;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;

public class SFClanConquestConfig {
    public static final boolean lsz = true;
    static Map lta = ner.rzk();
    private static Map ltb = ner.rzk();
    static Map ltc = ner.rzk();
    static Map ltd = ner.rzk();
    private static Map lte = ner.rzk();
    private static Map ltf = ner.rzk();
    private static Map ltg = ner.rzk();
    private static Map lth = ner.rzk();

    public static final double emc() {
        return (Double)lta.get((Object)SFClanConquestConfig$SettingID.SIEGE_STONE_PLACEMENT_TIME);
    }

    public static final double emd() {
        return (Double)lta.get((Object)SFClanConquestConfig$SettingID.ATTACKER_VULNERABILITY_OFFSET_TIME);
    }

    public static final double eme() {
        return (Double)lta.get((Object)SFClanConquestConfig$SettingID.NEUTRAL_CITY_TAKE_OVER_WAIT_TIME);
    }

    public static final double emf() {
        return (Double)lta.get((Object)SFClanConquestConfig$SettingID.CHALLENGE_START_WAIT_TIME_ATTACKER);
    }

    public static final double emg() {
        return (Double)lta.get((Object)SFClanConquestConfig$SettingID.CHALLENGE_START_WAIT_TIME_DEFENDER);
    }

    public static final double emh() {
        return (Double)lta.get((Object)SFClanConquestConfig$SettingID.CITY_GRACE_PERIOD_SUCCESSFUL_ATTACK);
    }

    public static final double emi() {
        return (Double)lta.get((Object)SFClanConquestConfig$SettingID.CITY_GRACE_PERIOD_SUCCESSFUL_DEFENCE);
    }

    public static final double emj() {
        return (Double)lta.get((Object)SFClanConquestConfig$SettingID.CITY_GRACE_PERIOD_QUICK_DEFENCE);
    }

    public static final double emk() {
        return (Double)lta.get((Object)SFClanConquestConfig$SettingID.DAMAGE_EVENT_SUMMARY_RENEW_FREQUENCY);
    }

    public static final double eml() {
        return (Double)lta.get((Object)SFClanConquestConfig$SettingID.CLAN_SIZE_LIMIT_GRACE_PERIOD);
    }

    public static final double emm() {
        return (Double)lta.get((Object)SFClanConquestConfig$SettingID.SHARD_ACTIVATION_WAIT_TIME);
    }

    public static final double emn() {
        return (Double)lta.get((Object)SFClanConquestConfig$SettingID.ATTACKER_UPDATE_FREQUENCY);
    }

    public static final double uns() {
        return (Double)lta.get((Object)SFClanConquestConfig$SettingID.GLYPH_CHALLENGE_WINDOW_TIME);
    }

    public static final double unt() {
        return (Double)lta.get((Object)SFClanConquestConfig$SettingID.GLYPH_CANCEL_CHANNEL_TIME);
    }

    public static final double unu() {
        return (Double)lta.get((Object)SFClanConquestConfig$SettingID.GLYPH_IMMUNITY_TIME);
    }

    public static final double wso() {
        return (Double)lta.get((Object)SFClanConquestConfig$SettingID.GLYPH_TERRITORY_SHIELD_TIME);
    }

    public static final double wsp() {
        return (Double)lta.get((Object)SFClanConquestConfig$SettingID.GLYPH_HARVEST_CYCLE_TIME);
    }

    public static final double wsq() {
        return (Double)lta.get((Object)SFClanConquestConfig$SettingID.GLYPH_HARVEST_READY_TIME);
    }

    public static final int wsr() {
        return (Integer)ltb.get((Object)SFClanConquestConfig$SettingID.GLYPH_HARVEST_MP_PER_DAY);
    }

    public static final int wss() {
        return (Integer)ltb.get((Object)SFClanConquestConfig$SettingID.GLYPH_HARVEST_FP_PER_DAY);
    }

    public static final boolean wst() {
        return (Boolean)ltd.get((Object)SFClanConquestConfig$SettingID.GLYPH_HARVEST_ENABLED);
    }

    public static final double unv() {
        return (Double)lta.get((Object)SFClanConquestConfig$SettingID.TERRITORY_MAINTENANCE_TICK_TIME);
    }

    public static final int emo() {
        return (Integer)ltb.get((Object)SFClanConquestConfig$SettingID.MAXIMUM_ATTACKER_CHALLENGES_PER_CLAN);
    }

    public static final int emp() {
        return (Integer)ltb.get((Object)SFClanConquestConfig$SettingID.MAXIMUM_DEFENDER_CHALLENGES_PER_CLAN);
    }

    public static final int emq() {
        return (Integer)ltb.get((Object)SFClanConquestConfig$SettingID.MAXIMUM_CITIES_TO_DEFEND_AT_ONCE);
    }

    public static final int emr() {
        return (Integer)ltb.get((Object)SFClanConquestConfig$SettingID.MAXIMUM_ATTACKERS_PER_CHALLENGED_CITY);
    }

    public static final int aab(SFCityType sFCityType) {
        return sFCityType == SFCityType.ClanHamlet ? ((Integer)ltb.get((Object)SFClanConquestConfig$SettingID.MINIMUM_SIZE_OF_ATTACKER_CLAN_FOR_HAMLETS)).intValue() : ((Integer)ltb.get((Object)SFClanConquestConfig$SettingID.MINIMUM_SIZE_OF_ATTACKER_CLAN_FOR_CITIES)).intValue();
    }

    public static final int ems() {
        return (Integer)ltb.get((Object)SFClanConquestConfig$SettingID.MINIMUM_SIZE_OF_CLAN_FOR_SETTLING);
    }

    public static final boolean emt() {
        return (Boolean)ltd.get((Object)SFClanConquestConfig$SettingID.CLAN_SIZE_LIMIT_INCLUDES_TRIAL_ACCOUNT_MEMBERS);
    }

    public static final boolean emu() {
        return (Boolean)ltd.get((Object)SFClanConquestConfig$SettingID.DEFENDERS_CAN_INITIATE_ATTACK_CHALLENGES);
    }

    public static final boolean emv() {
        return (Boolean)ltd.get((Object)SFClanConquestConfig$SettingID.ATTACKERS_CITIES_CAN_BE_COUNTER_CHALLENGED);
    }

    public static final float emw() {
        return ((Float)ltc.get((Object)SFClanConquestConfig$SettingID.WAGER_PENALTY_PERCENTAGE_LOST_TO_SYSTEM)).floatValue();
    }

    public static final float emx() {
        return ((Float)ltc.get((Object)SFClanConquestConfig$SettingID.WAGER_PERCENTAGE_FOR_DEFENDER_COUNTER_CHALLENGES)).floatValue();
    }

    public static final float emy() {
        return ((Float)ltc.get((Object)SFClanConquestConfig$SettingID.WAGER_PERCENTAGE_FOR_DEFENDER_ON_TIME_OUT_WIN)).floatValue();
    }

    public static final float emz() {
        return ((Float)ltc.get((Object)SFClanConquestConfig$SettingID.WAGER_PERCENTAGE_PAID_WHEN_SIEGE_STONES_ARE_DESTROYED)).floatValue();
    }

    public static final boolean ena() {
        return (Boolean)ltd.get((Object)SFClanConquestConfig$SettingID.ASSET_HOLDERS_MUST_PAY_WAGERS);
    }

    public static final SFClanConquestConfig$SFClanConquestWagerDivision enb() {
        return (SFClanConquestConfig$SFClanConquestWagerDivision)((Object)ltg.get((Object)SFClanConquestConfig$SettingID.WAGER_DIVISION));
    }

    public static final float enc() {
        return ((Float)ltc.get((Object)SFClanConquestConfig$SettingID.WAGER_PERCENTAGE_LOST_TO_SYSTEM)).floatValue();
    }

    public static final boolean end() {
        return (Boolean)ltd.get((Object)SFClanConquestConfig$SettingID.WAGER_PERCENTAGE_FOR_SIEGE_STONE_DESTRUCTION_LOST_FOR_OTHERS);
    }

    public static final int ene() {
        return (Integer)ltb.get((Object)SFClanConquestConfig$SettingID.MINIMUM_SIEGE_STONES_REQUIRED);
    }

    public static final int aac(SFCityType sFCityType) {
        return sFCityType == SFCityType.ClanHamlet ? ((Integer)ltb.get((Object)SFClanConquestConfig$SettingID.MAXIMUM_SIEGE_STONES_ALLOWED_AROUND_HAMLETS)).intValue() : ((Integer)ltb.get((Object)SFClanConquestConfig$SettingID.MAXIMUM_SIEGE_STONES_ALLOWED_AROUND_CITIES)).intValue();
    }

    public static final float enf() {
        return ((Float)ltc.get((Object)SFClanConquestConfig$SettingID.SIEGE_STONE_MINIMUM_DISTANCE_FROM_CITY)).floatValue();
    }

    public static final float eng() {
        return ((Float)ltc.get((Object)SFClanConquestConfig$SettingID.SIEGE_STONE_MAXIMUM_DISTANCE_FROM_CITY)).floatValue();
    }

    public static final float enh() {
        return ((Float)ltc.get((Object)SFClanConquestConfig$SettingID.SIEGE_STONE_MINIMUM_DISTANCE_FROM_OTHER_SIEGE_STONES)).floatValue();
    }

    public static final float eni() {
        return ((Float)ltc.get((Object)SFClanConquestConfig$SettingID.SIEGE_STONE_MINIMUM_DISTANCE_FROM_OTHER_HOLDING)).floatValue();
    }

    public static final boolean aaa(int n, SFCityType sFCityType) {
        int[] nArray;
        if (!SFGamelogicInfo.sby().adz(n, SFResourceConstants.vap)) {
            return false;
        }
        int[] nArray2 = nArray = sFCityType == SFCityType.ClanHamlet ? (int[])ltf.get((Object)SFClanConquestConfig$SettingID.SIEGE_STONE_ITEM_RESOURCE_TYPES_ALLOWED_AROUND_HAMLETS) : (int[])ltf.get((Object)SFClanConquestConfig$SettingID.SIEGE_STONE_ITEM_RESOURCE_TYPES_ALLOWED_AROUND_CITIES);
        if (nArray == null) {
            String string = sFCityType == SFCityType.ClanHamlet ? (String)lte.get((Object)SFClanConquestConfig$SettingID.SIEGE_STONE_ITEM_RESOURCE_NAMES_ALLOWED_AROUND_HAMLETS) : (String)lte.get((Object)SFClanConquestConfig$SettingID.SIEGE_STONE_ITEM_RESOURCE_NAMES_ALLOWED_AROUND_CITIES);
            String[] stringArray = string.split(",");
            nArray = new int[stringArray.length];
            for (int i = 0; i < nArray.length; ++i) {
                nArray[i] = SFResourceConstants.aql(stringArray[i]);
            }
            if (sFCityType == SFCityType.ClanHamlet) {
                ltf.put(SFClanConquestConfig$SettingID.SIEGE_STONE_ITEM_RESOURCE_TYPES_ALLOWED_AROUND_HAMLETS, nArray);
            } else if (sFCityType == SFCityType.ClanCity) {
                ltf.put(SFClanConquestConfig$SettingID.SIEGE_STONE_ITEM_RESOURCE_TYPES_ALLOWED_AROUND_CITIES, nArray);
            }
        }
        for (int i = 0; i < nArray.length; ++i) {
            if (nArray[i] != n) continue;
            return true;
        }
        return false;
    }

    public static final boolean enj() {
        return (Boolean)ltd.get((Object)SFClanConquestConfig$SettingID.MONITOR_DAMAGE_DONE_TO_SIEGE_STONES);
    }

    public static final float enk() {
        return ((Float)ltc.get((Object)SFClanConquestConfig$SettingID.PERCENTAGE_OF_DEFENDER_WALLS_THAT_MUST_BE_DESTROYED)).floatValue();
    }

    public static final int enl() {
        return (Integer)ltb.get((Object)SFClanConquestConfig$SettingID.MAXIMUM_NUMBER_OF_WALLS_THAT_MUST_BE_DESTROYED);
    }

    public static final boolean enm() {
        return (Boolean)ltd.get((Object)SFClanConquestConfig$SettingID.CHALLENGE_TIME_OUT_IS_A_WIN_FOR_DEFENDERS);
    }

    public static final boolean enn() {
        return (Boolean)ltd.get((Object)SFClanConquestConfig$SettingID.ATTACKER_CITIES_CAN_BE_TAKEN_BY_ALL_CLANS);
    }

    public static final boolean eno() {
        return (Boolean)ltd.get((Object)SFClanConquestConfig$SettingID.ATTACKER_CITIES_THAT_ARE_TAKEN_BY_PLAYERS_BECOME_NEUTRAL);
    }

    public static final boolean enp() {
        return (Boolean)ltd.get((Object)SFClanConquestConfig$SettingID.ALL_ATTACKERS_REMOVED_IN_PHASE_ONE_ENDS_THE_CHALLENGE);
    }

    public static final SFClanConquestConfig$SFClanConquestAttackerLossCondition enq() {
        return (SFClanConquestConfig$SFClanConquestAttackerLossCondition)((Object)ltg.get((Object)SFClanConquestConfig$SettingID.ATTACKER_LOSS_CONDITION));
    }

    public static final float enr() {
        return ((Float)ltc.get((Object)SFClanConquestConfig$SettingID.DAMAGE_EVENT_SUMMARY_RENEW_THRESHOLD)).floatValue();
    }

    public static final int ens() {
        return (Integer)ltb.get((Object)SFClanConquestConfig$SettingID.POINTS_PER_BIND_STONE_HP_ATTACKERS);
    }

    public static final int ent() {
        return (Integer)ltb.get((Object)SFClanConquestConfig$SettingID.POINTS_PER_BIND_STONE_HP_DEFENDERS);
    }

    public static final int enu() {
        return (Integer)ltb.get((Object)SFClanConquestConfig$SettingID.POINTS_BONUS_FOR_CRITICAL_HIT_ATTACKERS);
    }

    public static final int env() {
        return (Integer)ltb.get((Object)SFClanConquestConfig$SettingID.POINTS_BONUS_FOR_CRITICAL_HIT_DEFENDERS);
    }

    public static final boolean enw() {
        return (Boolean)ltd.get((Object)SFClanConquestConfig$SettingID.SIEGE_STONES_CAN_BE_PLACED_AFTER_PHASE_ONE);
    }

    public static final boolean enx() {
        return (Boolean)ltd.get((Object)SFClanConquestConfig$SettingID.SIEGE_STONES_VULNERABLE_ONLY_IN_PHASE_ONE);
    }

    public static int aaa(int n, boolean bl, SFCityType sFCityType, boolean bl2) {
        int n2;
        int n3 = n * (Integer)ltb.get((Object)SFClanConquestConfig$SettingID.CITY_POWER_LEVEL_MULTIPLIER_FOR_WAGERS);
        if (n3 < (n2 = SFClanConquestConfig.aaa(bl, sFCityType))) {
            n3 = n2;
        }
        if (!bl2) {
            n3 *= 3;
        }
        return (Boolean)ltd.get((Object)SFClanConquestConfig$SettingID.ASSET_HOLDERS_MUST_PAY_WAGERS) == false && bl ? 0 : n3;
    }

    private static int aaa(boolean bl, SFCityType sFCityType) {
        switch (sFCityType) {
            case ClanCity: {
                return bl ? ((Integer)ltb.get((Object)SFClanConquestConfig$SettingID.MINIMUM_WAGER_FOR_CHALLENGING_A_CITY_ASSET_HOLDERS)).intValue() : ((Integer)ltb.get((Object)SFClanConquestConfig$SettingID.MINIMUM_WAGER_FOR_CHALLENGING_A_CITY_NON_ASSET_HOLDERS)).intValue();
            }
            case ClanHamlet: {
                return bl ? ((Integer)ltb.get((Object)SFClanConquestConfig$SettingID.MINIMUM_WAGER_FOR_CHALLENGING_A_HAMLET_ASSET_HOLDERS)).intValue() : ((Integer)ltb.get((Object)SFClanConquestConfig$SettingID.MINIMUM_WAGER_FOR_CHALLENGING_A_HAMLET_NON_ASSET_HOLDERS)).intValue();
            }
        }
        return 0;
    }

    public static int acg(int n, int n2) {
        return (int)((float)n2 * ((Float)ltc.get((Object)SFClanConquestConfig$SettingID.WAGER_INCREASE_MULTIPLIER_PER_ATTACKER)).floatValue()) * n;
    }

    public static int ach(int n, int n2) {
        return (int)((float)n2 * ((Float)ltc.get((Object)SFClanConquestConfig$SettingID.WAGER_INCREASE_MULTIPLIER_PER_HOUR_PASSED_IN_CHALLENGE)).floatValue()) * n;
    }

    public static int aci(int n, int n2) {
        return (int)((float)n2 * ((Float)ltc.get((Object)SFClanConquestConfig$SettingID.WAGER_INCREASE_MULTIPLIER_PER_ACTIVE_ATTACK_CHALLENGE)).floatValue()) * n;
    }

    public static int awh(int n) {
        return (int)((float)n * ((Float)ltc.get((Object)SFClanConquestConfig$SettingID.WAGER_PENALTY_PERCENTAGE_LOST_TO_SYSTEM)).floatValue());
    }

    public static String aaa(SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID) {
        if (sFClanConquestConfig$SettingID == null) {
            return "null";
        }
        switch (sFClanConquestConfig$SettingID.getDataType().ordinal()) {
            case 0: {
                return SFClanConquestConfig.adg((Double)lta.get((Object)sFClanConquestConfig$SettingID));
            }
            case 1: {
                return Integer.toString((Integer)ltb.get((Object)sFClanConquestConfig$SettingID));
            }
            case 2: {
                return Float.toString(((Float)ltc.get((Object)sFClanConquestConfig$SettingID)).floatValue());
            }
            case 3: {
                return Boolean.toString((Boolean)ltd.get((Object)sFClanConquestConfig$SettingID));
            }
            case 4: {
                return (String)lte.get((Object)sFClanConquestConfig$SettingID);
            }
            case 6: {
                return ((Enum)ltg.get((Object)sFClanConquestConfig$SettingID)).toString();
            }
            case 5: {
                int[] nArray = (int[])ltf.get((Object)sFClanConquestConfig$SettingID);
                if (nArray == null) {
                    return "null";
                }
                int n = nArray == null ? 0 : nArray.length;
                Object object = n == 0 ? "null" : Integer.toString(nArray[0]);
                for (int i = 1; i < n; ++i) {
                    object = (String)object + ", " + Integer.toString(nArray[i]);
                }
                return "[" + (String)object + "]";
            }
        }
        return "null";
    }

    public static void aaa(SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID, double d) {
        if (SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, d) == SFClanConquestConfig$ValidationResult.VALIDATED) {
            lta.put(sFClanConquestConfig$SettingID, sFClanConquestConfig$SettingID.getValidationRule() == SFClanConquestConfig$ValidationRule.POSITIVE_VALUE_ZERO_IS_UNLIMITED && d == 0.0 ? Double.MAX_VALUE : d);
        }
    }

    public static void aaa(SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID, int n) {
        if (SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, n) == SFClanConquestConfig$ValidationResult.VALIDATED) {
            ltb.put(sFClanConquestConfig$SettingID, sFClanConquestConfig$SettingID.getValidationRule() == SFClanConquestConfig$ValidationRule.POSITIVE_VALUE_ZERO_IS_UNLIMITED && n == 0 ? Integer.MAX_VALUE : n);
        }
    }

    public static void aaa(SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID, float f) {
        if (SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, f) == SFClanConquestConfig$ValidationResult.VALIDATED) {
            ltc.put(sFClanConquestConfig$SettingID, Float.valueOf(sFClanConquestConfig$SettingID.getValidationRule() == SFClanConquestConfig$ValidationRule.POSITIVE_VALUE_ZERO_IS_UNLIMITED && f == 0.0f ? Float.MAX_VALUE : f));
        }
    }

    public static void aaa(SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID, boolean bl) {
        if (SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, bl) == SFClanConquestConfig$ValidationResult.VALIDATED) {
            ltd.put(sFClanConquestConfig$SettingID, bl);
        }
    }

    public static void aaa(SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID, String string) {
        if (SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, string) == SFClanConquestConfig$ValidationResult.VALIDATED) {
            lte.put(sFClanConquestConfig$SettingID, string);
        }
    }

    public static void aaa(SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID, Enum enum_) {
        if (SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, enum_) == SFClanConquestConfig$ValidationResult.VALIDATED) {
            ltg.put(sFClanConquestConfig$SettingID, enum_);
        }
    }

    public static void aaa(SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID, int[] nArray) {
        if (SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, nArray) == SFClanConquestConfig$ValidationResult.VALIDATED) {
            ltf.put(sFClanConquestConfig$SettingID, nArray);
        }
    }

    public static SFClanConquestConfig$ValidationResult aab(SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID, double d) {
        if (sFClanConquestConfig$SettingID == null) {
            return SFClanConquestConfig$ValidationResult.VALIDATION_FAILED;
        }
        if (sFClanConquestConfig$SettingID.getDataType() != SFClanConquestConfig$DataType.TIMER) {
            return SFClanConquestConfig$ValidationResult.INCORRECT_DATA_TYPE;
        }
        switch (sFClanConquestConfig$SettingID.getValidationRule().ordinal()) {
            case 0: {
                break;
            }
            case 1: {
                if (!(d < 0.0)) break;
                return SFClanConquestConfig$ValidationResult.MUST_BE_POSITIVE_VALUE_INC_ZERO;
            }
            case 2: {
                if (!(d <= 0.0)) break;
                return SFClanConquestConfig$ValidationResult.MUST_BE_POSITIVE_VALUE_EXC_ZERO;
            }
            case 6: {
                if (!lth.containsKey((Object)sFClanConquestConfig$SettingID)) {
                    return SFClanConquestConfig$ValidationResult.VALIDATION_FAILED;
                }
                Object v = lth.get((Object)sFClanConquestConfig$SettingID);
                if (v instanceof SFClanConquestConfig$SettingID) {
                    SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID2 = (SFClanConquestConfig$SettingID)((Object)v);
                    if (sFClanConquestConfig$SettingID2.getDataType() != sFClanConquestConfig$SettingID.getDataType()) {
                        return SFClanConquestConfig$ValidationResult.INCORRECT_DATA_TYPE;
                    }
                    double d2 = (Double)lta.get((Object)sFClanConquestConfig$SettingID2);
                    if (!(d > d2)) break;
                    return SFClanConquestConfig$ValidationResult.MINIMUM_GREATER_THAN_MAXIMUM;
                }
                if (v instanceof SFClanConquestConfig$SettingID[]) {
                    SFClanConquestConfig$SettingID[] sFClanConquestConfig$SettingIDArray;
                    for (SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID3 : sFClanConquestConfig$SettingIDArray = (SFClanConquestConfig$SettingID[])v) {
                        if (sFClanConquestConfig$SettingID3.getDataType() == sFClanConquestConfig$SettingID.getDataType()) continue;
                        return SFClanConquestConfig$ValidationResult.INCORRECT_DATA_TYPE;
                    }
                    for (SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID3 : sFClanConquestConfig$SettingIDArray) {
                        double d3 = (Double)lta.get((Object)sFClanConquestConfig$SettingID3);
                        if (!(d > d3)) continue;
                        return SFClanConquestConfig$ValidationResult.MINIMUM_GREATER_THAN_MAXIMUM;
                    }
                    break;
                }
                return SFClanConquestConfig$ValidationResult.VALIDATION_FAILED;
            }
            case 7: {
                if (!lth.containsKey((Object)sFClanConquestConfig$SettingID)) {
                    return SFClanConquestConfig$ValidationResult.VALIDATION_FAILED;
                }
                Object v = lth.get((Object)sFClanConquestConfig$SettingID);
                if (v instanceof SFClanConquestConfig$SettingID) {
                    SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID4 = (SFClanConquestConfig$SettingID)((Object)v);
                    if (sFClanConquestConfig$SettingID4.getDataType() != sFClanConquestConfig$SettingID.getDataType()) {
                        return SFClanConquestConfig$ValidationResult.INCORRECT_DATA_TYPE;
                    }
                    double d4 = (Double)lta.get((Object)sFClanConquestConfig$SettingID4);
                    if (!(d < d4)) break;
                    return SFClanConquestConfig$ValidationResult.MAXIMUM_LESS_THAN_MINIMUM;
                }
                if (v instanceof SFClanConquestConfig$SettingID[]) {
                    SFClanConquestConfig$SettingID[] sFClanConquestConfig$SettingIDArray;
                    for (SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID5 : sFClanConquestConfig$SettingIDArray = (SFClanConquestConfig$SettingID[])v) {
                        if (sFClanConquestConfig$SettingID5.getDataType() == sFClanConquestConfig$SettingID.getDataType()) continue;
                        return SFClanConquestConfig$ValidationResult.INCORRECT_DATA_TYPE;
                    }
                    for (SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID5 : sFClanConquestConfig$SettingIDArray) {
                        double d5 = (Double)lta.get((Object)sFClanConquestConfig$SettingID5);
                        if (!(d < d5)) continue;
                        return SFClanConquestConfig$ValidationResult.MAXIMUM_LESS_THAN_MINIMUM;
                    }
                    break;
                }
                return SFClanConquestConfig$ValidationResult.VALIDATION_FAILED;
            }
            default: {
                return SFClanConquestConfig$ValidationResult.VALIDATION_FAILED;
            }
        }
        return SFClanConquestConfig$ValidationResult.VALIDATED;
    }

    public static SFClanConquestConfig$ValidationResult aab(SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID, int n) {
        if (sFClanConquestConfig$SettingID == null) {
            return SFClanConquestConfig$ValidationResult.VALIDATION_FAILED;
        }
        if (sFClanConquestConfig$SettingID.getDataType() != SFClanConquestConfig$DataType.INTEGER) {
            return SFClanConquestConfig$ValidationResult.INCORRECT_DATA_TYPE;
        }
        switch (sFClanConquestConfig$SettingID.getValidationRule().ordinal()) {
            case 0: {
                break;
            }
            case 1: 
            case 3: {
                if (n >= 0) break;
                return SFClanConquestConfig$ValidationResult.MUST_BE_POSITIVE_VALUE_INC_ZERO;
            }
            case 2: {
                if (n > 0) break;
                return SFClanConquestConfig$ValidationResult.MUST_BE_POSITIVE_VALUE_EXC_ZERO;
            }
            case 6: {
                if (!lth.containsKey((Object)sFClanConquestConfig$SettingID)) {
                    return SFClanConquestConfig$ValidationResult.VALIDATION_FAILED;
                }
                Object v = lth.get((Object)sFClanConquestConfig$SettingID);
                if (v instanceof SFClanConquestConfig$SettingID) {
                    SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID2 = (SFClanConquestConfig$SettingID)((Object)v);
                    if (sFClanConquestConfig$SettingID2.getDataType() != sFClanConquestConfig$SettingID.getDataType()) {
                        return SFClanConquestConfig$ValidationResult.INCORRECT_DATA_TYPE;
                    }
                    int n2 = (Integer)ltb.get((Object)sFClanConquestConfig$SettingID2);
                    if (n <= n2) break;
                    return SFClanConquestConfig$ValidationResult.MINIMUM_GREATER_THAN_MAXIMUM;
                }
                if (v instanceof SFClanConquestConfig$SettingID[]) {
                    SFClanConquestConfig$SettingID[] sFClanConquestConfig$SettingIDArray;
                    for (SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID3 : sFClanConquestConfig$SettingIDArray = (SFClanConquestConfig$SettingID[])v) {
                        if (sFClanConquestConfig$SettingID3.getDataType() == sFClanConquestConfig$SettingID.getDataType()) continue;
                        return SFClanConquestConfig$ValidationResult.INCORRECT_DATA_TYPE;
                    }
                    for (SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID3 : sFClanConquestConfig$SettingIDArray) {
                        int n3 = (Integer)ltb.get((Object)sFClanConquestConfig$SettingID3);
                        if (n <= n3) continue;
                        return SFClanConquestConfig$ValidationResult.MINIMUM_GREATER_THAN_MAXIMUM;
                    }
                    break;
                }
                return SFClanConquestConfig$ValidationResult.VALIDATION_FAILED;
            }
            case 7: {
                if (!lth.containsKey((Object)sFClanConquestConfig$SettingID)) {
                    return SFClanConquestConfig$ValidationResult.VALIDATION_FAILED;
                }
                Object v = lth.get((Object)sFClanConquestConfig$SettingID);
                if (v instanceof SFClanConquestConfig$SettingID) {
                    SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID4 = (SFClanConquestConfig$SettingID)((Object)v);
                    if (sFClanConquestConfig$SettingID4.getDataType() != sFClanConquestConfig$SettingID.getDataType()) {
                        return SFClanConquestConfig$ValidationResult.INCORRECT_DATA_TYPE;
                    }
                    int n4 = (Integer)ltb.get((Object)sFClanConquestConfig$SettingID4);
                    if (n >= n4) break;
                    return SFClanConquestConfig$ValidationResult.MAXIMUM_LESS_THAN_MINIMUM;
                }
                if (v instanceof SFClanConquestConfig$SettingID[]) {
                    SFClanConquestConfig$SettingID[] sFClanConquestConfig$SettingIDArray;
                    for (SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID5 : sFClanConquestConfig$SettingIDArray = (SFClanConquestConfig$SettingID[])v) {
                        if (sFClanConquestConfig$SettingID5.getDataType() == sFClanConquestConfig$SettingID.getDataType()) continue;
                        return SFClanConquestConfig$ValidationResult.INCORRECT_DATA_TYPE;
                    }
                    for (SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID5 : sFClanConquestConfig$SettingIDArray) {
                        int n5 = (Integer)ltb.get((Object)sFClanConquestConfig$SettingID5);
                        if (n >= n5) continue;
                        return SFClanConquestConfig$ValidationResult.MAXIMUM_LESS_THAN_MINIMUM;
                    }
                    break;
                }
                return SFClanConquestConfig$ValidationResult.VALIDATION_FAILED;
            }
            default: {
                return SFClanConquestConfig$ValidationResult.VALIDATION_FAILED;
            }
        }
        return SFClanConquestConfig$ValidationResult.VALIDATED;
    }

    public static SFClanConquestConfig$ValidationResult aab(SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID, float f) {
        if (sFClanConquestConfig$SettingID == null) {
            return SFClanConquestConfig$ValidationResult.VALIDATION_FAILED;
        }
        if (sFClanConquestConfig$SettingID.getDataType() != SFClanConquestConfig$DataType.FLOAT) {
            return SFClanConquestConfig$ValidationResult.INCORRECT_DATA_TYPE;
        }
        switch (sFClanConquestConfig$SettingID.getValidationRule().ordinal()) {
            case 0: {
                break;
            }
            case 1: 
            case 5: {
                if (!(f < 0.0f)) break;
                return SFClanConquestConfig$ValidationResult.MUST_BE_POSITIVE_VALUE_INC_ZERO;
            }
            case 2: {
                if (!(f <= 0.0f)) break;
                return SFClanConquestConfig$ValidationResult.MUST_BE_POSITIVE_VALUE_EXC_ZERO;
            }
            case 4: {
                if (!(f < 0.0f) && !(f > 1.0f)) break;
                return SFClanConquestConfig$ValidationResult.PERCENTAGE_MUST_BE_BETWEEN_ZERO_AND_ONE_INC;
            }
            case 9: {
                SFClanConquestConfig$SettingID[] sFClanConquestConfig$SettingIDArray;
                if (!lth.containsKey((Object)sFClanConquestConfig$SettingID)) {
                    return SFClanConquestConfig$ValidationResult.VALIDATION_FAILED;
                }
                Object v = lth.get((Object)sFClanConquestConfig$SettingID);
                if (!(v instanceof SFClanConquestConfig$SettingID[])) {
                    return SFClanConquestConfig$ValidationResult.VALIDATION_FAILED;
                }
                for (SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID2 : sFClanConquestConfig$SettingIDArray = (SFClanConquestConfig$SettingID[])v) {
                    if (sFClanConquestConfig$SettingID2.getDataType() == sFClanConquestConfig$SettingID.getDataType()) continue;
                    return SFClanConquestConfig$ValidationResult.INCORRECT_DATA_TYPE;
                }
                float f2 = f;
                for (SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID3 : sFClanConquestConfig$SettingIDArray) {
                    f2 += ((Float)ltc.get((Object)sFClanConquestConfig$SettingID3)).floatValue();
                }
                if (!(f2 < 0.0f) && !(f2 > 1.0f)) break;
                return SFClanConquestConfig$ValidationResult.TOTAL_OF_ALL_PARTS_MUST_BE_PERCENTAGE_BETWEEN_ZERO_AND_ONE_INC;
            }
            case 6: {
                if (!lth.containsKey((Object)sFClanConquestConfig$SettingID)) {
                    return SFClanConquestConfig$ValidationResult.VALIDATION_FAILED;
                }
                Object v = lth.get((Object)sFClanConquestConfig$SettingID);
                if (v instanceof SFClanConquestConfig$SettingID) {
                    SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID4 = (SFClanConquestConfig$SettingID)((Object)v);
                    if (sFClanConquestConfig$SettingID4.getDataType() != sFClanConquestConfig$SettingID.getDataType()) {
                        return SFClanConquestConfig$ValidationResult.INCORRECT_DATA_TYPE;
                    }
                    float f3 = ((Float)ltc.get((Object)sFClanConquestConfig$SettingID4)).floatValue();
                    if (!(f > f3)) break;
                    return SFClanConquestConfig$ValidationResult.MINIMUM_GREATER_THAN_MAXIMUM;
                }
                if (v instanceof SFClanConquestConfig$SettingID[]) {
                    SFClanConquestConfig$SettingID[] sFClanConquestConfig$SettingIDArray;
                    for (SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID5 : sFClanConquestConfig$SettingIDArray = (SFClanConquestConfig$SettingID[])v) {
                        if (sFClanConquestConfig$SettingID5.getDataType() == sFClanConquestConfig$SettingID.getDataType()) continue;
                        return SFClanConquestConfig$ValidationResult.INCORRECT_DATA_TYPE;
                    }
                    for (SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID5 : sFClanConquestConfig$SettingIDArray) {
                        float f4 = ((Float)ltc.get((Object)sFClanConquestConfig$SettingID5)).floatValue();
                        if (!(f > f4)) continue;
                        return SFClanConquestConfig$ValidationResult.MINIMUM_GREATER_THAN_MAXIMUM;
                    }
                    break;
                }
                return SFClanConquestConfig$ValidationResult.VALIDATION_FAILED;
            }
            case 7: {
                if (!lth.containsKey((Object)sFClanConquestConfig$SettingID)) {
                    return SFClanConquestConfig$ValidationResult.VALIDATION_FAILED;
                }
                Object v = lth.get((Object)sFClanConquestConfig$SettingID);
                if (v instanceof SFClanConquestConfig$SettingID) {
                    SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID6 = (SFClanConquestConfig$SettingID)((Object)v);
                    if (sFClanConquestConfig$SettingID6.getDataType() != sFClanConquestConfig$SettingID.getDataType()) {
                        return SFClanConquestConfig$ValidationResult.INCORRECT_DATA_TYPE;
                    }
                    float f5 = ((Float)ltc.get((Object)sFClanConquestConfig$SettingID6)).floatValue();
                    if (!(f < f5)) break;
                    return SFClanConquestConfig$ValidationResult.MAXIMUM_LESS_THAN_MINIMUM;
                }
                if (v instanceof SFClanConquestConfig$SettingID[]) {
                    SFClanConquestConfig$SettingID[] sFClanConquestConfig$SettingIDArray;
                    for (SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID7 : sFClanConquestConfig$SettingIDArray = (SFClanConquestConfig$SettingID[])v) {
                        if (sFClanConquestConfig$SettingID7.getDataType() == sFClanConquestConfig$SettingID.getDataType()) continue;
                        return SFClanConquestConfig$ValidationResult.INCORRECT_DATA_TYPE;
                    }
                    for (SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID7 : sFClanConquestConfig$SettingIDArray) {
                        float f6 = ((Float)ltc.get((Object)sFClanConquestConfig$SettingID7)).floatValue();
                        if (!(f < f6)) continue;
                        return SFClanConquestConfig$ValidationResult.MAXIMUM_LESS_THAN_MINIMUM;
                    }
                    break;
                }
                return SFClanConquestConfig$ValidationResult.VALIDATION_FAILED;
            }
            default: {
                return SFClanConquestConfig$ValidationResult.VALIDATION_FAILED;
            }
        }
        return SFClanConquestConfig$ValidationResult.VALIDATED;
    }

    public static SFClanConquestConfig$ValidationResult aab(SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID, boolean bl) {
        if (sFClanConquestConfig$SettingID == null) {
            return SFClanConquestConfig$ValidationResult.VALIDATION_FAILED;
        }
        if (sFClanConquestConfig$SettingID.getDataType() != SFClanConquestConfig$DataType.BOOLEAN) {
            return SFClanConquestConfig$ValidationResult.INCORRECT_DATA_TYPE;
        }
        return SFClanConquestConfig$ValidationResult.VALIDATED;
    }

    public static SFClanConquestConfig$ValidationResult aab(SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID, String string) {
        if (sFClanConquestConfig$SettingID == null || string == null || string.isEmpty()) {
            return SFClanConquestConfig$ValidationResult.VALIDATION_FAILED;
        }
        if (sFClanConquestConfig$SettingID.getDataType() != SFClanConquestConfig$DataType.STRING) {
            return SFClanConquestConfig$ValidationResult.INCORRECT_DATA_TYPE;
        }
        switch (sFClanConquestConfig$SettingID.getValidationRule().ordinal()) {
            case 0: {
                break;
            }
            case 10: {
                String[] stringArray;
                for (String string2 : stringArray = string.split(",")) {
                    if (SFResourceConstants.aql(string2.trim()) >= 0) continue;
                    return SFClanConquestConfig$ValidationResult.NOT_VALID_RESOURCE_NAME_OR_TYPE;
                }
                break;
            }
            default: {
                return SFClanConquestConfig$ValidationResult.VALIDATION_FAILED;
            }
        }
        return SFClanConquestConfig$ValidationResult.VALIDATED;
    }

    public static SFClanConquestConfig$ValidationResult aab(SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID, Enum enum_) {
        Enum[] enumArray;
        if (sFClanConquestConfig$SettingID == null || enum_ == null) {
            return SFClanConquestConfig$ValidationResult.VALIDATION_FAILED;
        }
        if (sFClanConquestConfig$SettingID.getDataType() != SFClanConquestConfig$DataType.ENUMERATION) {
            return SFClanConquestConfig$ValidationResult.INCORRECT_DATA_TYPE;
        }
        Object v = lth.get((Object)sFClanConquestConfig$SettingID);
        if (v == null || !(v instanceof Enum[])) {
            return SFClanConquestConfig$ValidationResult.VALIDATION_FAILED;
        }
        for (Enum enum_2 : enumArray = (Enum[])v) {
            if (enum_ != enum_2) continue;
            return SFClanConquestConfig$ValidationResult.VALIDATED;
        }
        return SFClanConquestConfig$ValidationResult.VALIDATION_FAILED;
    }

    public static SFClanConquestConfig$ValidationResult aab(SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID, int[] nArray) {
        if (sFClanConquestConfig$SettingID == null || nArray == null) {
            return SFClanConquestConfig$ValidationResult.VALIDATION_FAILED;
        }
        if (sFClanConquestConfig$SettingID.getDataType() != SFClanConquestConfig$DataType.INTEGER_ARRAY) {
            return SFClanConquestConfig$ValidationResult.INCORRECT_DATA_TYPE;
        }
        switch (sFClanConquestConfig$SettingID.getValidationRule().ordinal()) {
            case 0: {
                break;
            }
            case 10: {
                for (int n : nArray) {
                    if (SFGamelogicInfo.sby().dxh(n)) continue;
                    return SFClanConquestConfig$ValidationResult.NOT_VALID_RESOURCE_NAME_OR_TYPE;
                }
                break;
            }
            default: {
                return SFClanConquestConfig$ValidationResult.VALIDATION_FAILED;
            }
        }
        return SFClanConquestConfig$ValidationResult.VALIDATED;
    }

    public static void eny() {
        try {
            ltv ltv2 = new ltv();
            ltv2.qot();
        }
        catch (acf acf2) {
            nhv.aav(5, "SFClanConquestConstants", "loadConfigOptions() : Parser failed to load configuration XML-file!");
            assert (false);
            throw new acr("Conquest System Failed to Load Configuration File, System is Not Stable!", acf2);
        }
    }

    public static String adg(double d) {
        int n = (int)(d + 0.5);
        int n2 = 0;
        if (n >= 60) {
            n2 = n / 60;
            n %= 60;
        }
        int n3 = 0;
        if (n2 >= 60) {
            n3 = n2 / 60;
            n2 %= 60;
        }
        int n4 = 0;
        if (n3 >= 24) {
            n4 = n3 / 24;
            n3 %= 24;
        }
        Object object = "";
        if (n4 > 0) {
            object = (String)object + Integer.toString(n4) + " Day" + (n4 > 1 ? "s" : "");
        }
        if (n3 > 0) {
            if (!((String)object).isEmpty()) {
                object = (String)object + " ";
            }
            object = (String)object + Integer.toString(n3) + " Hour" + (n3 > 1 ? "s" : "");
        }
        if (n2 > 0) {
            if (!((String)object).isEmpty()) {
                object = (String)object + " ";
            }
            object = (String)object + Integer.toString(n2) + " Minute" + (n2 > 1 ? "s" : "");
        }
        if (n4 == 0 && n > 0) {
            if (!((String)object).isEmpty()) {
                object = (String)object + " ";
            }
            object = (String)object + Integer.toString(n) + " Second" + (n > 1 ? "s" : "");
        }
        return object;
    }

    public static void aaa(int n, String string, bnl bnl2, String string2, String string3) {
        if (n == 1) {
            // empty if block
        }
        if (n == 5) {
            nhv.aav(n, string, string2 + "() " + (String)(bnl2 == null ? "" : "['" + bnl2.awc() + "' " + String.valueOf(bnl2.getGUID()) + "] ") + ": " + string3);
        }
    }

    static {
        lta.put(SFClanConquestConfig$SettingID.PHASE_ONE_LENGTH, 79200.0);
        lta.put(SFClanConquestConfig$SettingID.PHASE_TWO_LENGTH, 7200.0);
        lta.put(SFClanConquestConfig$SettingID.SIEGE_STONE_PLACEMENT_TIME, 3600.0);
        lta.put(SFClanConquestConfig$SettingID.ATTACKER_VULNERABILITY_OFFSET_TIME, 3600.0);
        lta.put(SFClanConquestConfig$SettingID.NEUTRAL_CITY_TAKE_OVER_WAIT_TIME, 86400.0);
        lta.put(SFClanConquestConfig$SettingID.CHALLENGE_START_WAIT_TIME_ATTACKER, 3600.0);
        lta.put(SFClanConquestConfig$SettingID.CHALLENGE_START_WAIT_TIME_DEFENDER, 600.0);
        lta.put(SFClanConquestConfig$SettingID.CITY_GRACE_PERIOD_SUCCESSFUL_ATTACK, 259200.0);
        lta.put(SFClanConquestConfig$SettingID.CITY_GRACE_PERIOD_SUCCESSFUL_DEFENCE, 172800.0);
        lta.put(SFClanConquestConfig$SettingID.CITY_GRACE_PERIOD_QUICK_DEFENCE, 86400.0);
        lta.put(SFClanConquestConfig$SettingID.DAMAGE_EVENT_SUMMARY_RENEW_FREQUENCY, 60.0);
        lta.put(SFClanConquestConfig$SettingID.CLAN_SIZE_LIMIT_GRACE_PERIOD, 1800.0);
        lta.put(SFClanConquestConfig$SettingID.SHARD_ACTIVATION_WAIT_TIME, 86400.0);
        lta.put(SFClanConquestConfig$SettingID.ATTACKER_UPDATE_FREQUENCY, 300.0);
        lta.put(SFClanConquestConfig$SettingID.GLYPH_CHALLENGE_WINDOW_TIME, 1200.0);
        lta.put(SFClanConquestConfig$SettingID.GLYPH_CANCEL_CHANNEL_TIME, 30.0);
        lta.put(SFClanConquestConfig$SettingID.GLYPH_IMMUNITY_TIME, 3600.0);
        lta.put(SFClanConquestConfig$SettingID.GLYPH_TERRITORY_SHIELD_TIME, 900.0);
        lta.put(SFClanConquestConfig$SettingID.GLYPH_HARVEST_CYCLE_TIME, 36000.0);
        lta.put(SFClanConquestConfig$SettingID.GLYPH_HARVEST_READY_TIME, 1800.0);
        lta.put(SFClanConquestConfig$SettingID.TERRITORY_MAINTENANCE_TICK_TIME, 600.0);
        ltb.put(SFClanConquestConfig$SettingID.MAXIMUM_ATTACKER_CHALLENGES_PER_CLAN, 1);
        ltb.put(SFClanConquestConfig$SettingID.GLYPH_HARVEST_MP_PER_DAY, 1000);
        ltb.put(SFClanConquestConfig$SettingID.GLYPH_HARVEST_FP_PER_DAY, 30);
        ltb.put(SFClanConquestConfig$SettingID.MAXIMUM_DEFENDER_CHALLENGES_PER_CLAN, 1);
        ltb.put(SFClanConquestConfig$SettingID.MAXIMUM_CITIES_TO_DEFEND_AT_ONCE, 1);
        ltb.put(SFClanConquestConfig$SettingID.MAXIMUM_ATTACKERS_PER_CHALLENGED_CITY, 1);
        ltb.put(SFClanConquestConfig$SettingID.MINIMUM_SIZE_OF_ATTACKER_CLAN_FOR_HAMLETS, 1);
        ltb.put(SFClanConquestConfig$SettingID.MINIMUM_SIZE_OF_ATTACKER_CLAN_FOR_CITIES, 1);
        ltb.put(SFClanConquestConfig$SettingID.MINIMUM_SIZE_OF_CLAN_FOR_SETTLING, 1);
        ltb.put(SFClanConquestConfig$SettingID.CITY_POWER_LEVEL_MULTIPLIER_FOR_WAGERS, 10);
        ltb.put(SFClanConquestConfig$SettingID.MINIMUM_WAGER_FOR_CHALLENGING_A_HAMLET_ASSET_HOLDERS, 0);
        ltb.put(SFClanConquestConfig$SettingID.MINIMUM_WAGER_FOR_CHALLENGING_A_HAMLET_NON_ASSET_HOLDERS, 20000);
        ltb.put(SFClanConquestConfig$SettingID.MINIMUM_WAGER_FOR_CHALLENGING_A_CITY_ASSET_HOLDERS, 0);
        ltb.put(SFClanConquestConfig$SettingID.MINIMUM_WAGER_FOR_CHALLENGING_A_CITY_NON_ASSET_HOLDERS, 20000);
        ltb.put(SFClanConquestConfig$SettingID.MINIMUM_SIEGE_STONES_REQUIRED, 1);
        ltb.put(SFClanConquestConfig$SettingID.MAXIMUM_SIEGE_STONES_ALLOWED_AROUND_HAMLETS, 3);
        ltb.put(SFClanConquestConfig$SettingID.MAXIMUM_SIEGE_STONES_ALLOWED_AROUND_CITIES, 3);
        ltb.put(SFClanConquestConfig$SettingID.MAXIMUM_NUMBER_OF_WALLS_THAT_MUST_BE_DESTROYED, 20);
        ltb.put(SFClanConquestConfig$SettingID.POINTS_PER_BIND_STONE_HP_ATTACKERS, 1);
        ltb.put(SFClanConquestConfig$SettingID.POINTS_PER_BIND_STONE_HP_DEFENDERS, 1);
        ltb.put(SFClanConquestConfig$SettingID.POINTS_BONUS_FOR_CRITICAL_HIT_ATTACKERS, 100);
        ltb.put(SFClanConquestConfig$SettingID.POINTS_BONUS_FOR_CRITICAL_HIT_DEFENDERS, 100);
        ltc.put(SFClanConquestConfig$SettingID.WAGER_INCREASE_MULTIPLIER_PER_ATTACKER, Float.valueOf(0.0f));
        ltc.put(SFClanConquestConfig$SettingID.WAGER_INCREASE_MULTIPLIER_PER_ACTIVE_ATTACK_CHALLENGE, Float.valueOf(0.0f));
        ltc.put(SFClanConquestConfig$SettingID.WAGER_INCREASE_MULTIPLIER_PER_HOUR_PASSED_IN_CHALLENGE, Float.valueOf(0.0f));
        ltc.put(SFClanConquestConfig$SettingID.WAGER_PENALTY_PERCENTAGE_LOST_TO_SYSTEM, Float.valueOf(0.0f));
        ltc.put(SFClanConquestConfig$SettingID.WAGER_PERCENTAGE_FOR_DEFENDER_COUNTER_CHALLENGES, Float.valueOf(0.0f));
        ltc.put(SFClanConquestConfig$SettingID.WAGER_PERCENTAGE_FOR_DEFENDER_ON_TIME_OUT_WIN, Float.valueOf(1.0f));
        ltc.put(SFClanConquestConfig$SettingID.WAGER_PERCENTAGE_PAID_WHEN_SIEGE_STONES_ARE_DESTROYED, Float.valueOf(0.0f));
        ltc.put(SFClanConquestConfig$SettingID.WAGER_PERCENTAGE_LOST_TO_SYSTEM, Float.valueOf(0.0f));
        ltc.put(SFClanConquestConfig$SettingID.SIEGE_STONE_MINIMUM_DISTANCE_FROM_CITY, Float.valueOf(100.0f));
        ltc.put(SFClanConquestConfig$SettingID.SIEGE_STONE_MAXIMUM_DISTANCE_FROM_CITY, Float.valueOf(750.0f));
        ltc.put(SFClanConquestConfig$SettingID.SIEGE_STONE_MINIMUM_DISTANCE_FROM_OTHER_SIEGE_STONES, Float.valueOf(10.0f));
        ltc.put(SFClanConquestConfig$SettingID.SIEGE_STONE_MINIMUM_DISTANCE_FROM_OTHER_HOLDING, Float.valueOf(50.0f));
        ltc.put(SFClanConquestConfig$SettingID.PERCENTAGE_OF_DEFENDER_WALLS_THAT_MUST_BE_DESTROYED, Float.valueOf(0.5f));
        ltc.put(SFClanConquestConfig$SettingID.DAMAGE_EVENT_SUMMARY_RENEW_THRESHOLD, Float.valueOf(100.0f));
        ltc.put(SFClanConquestConfig$SettingID.WAGER_DIVISION_BIG_GEORGE_SPLIT_WINNERS_PERCENTAGE, Float.valueOf(0.4f));
        ltc.put(SFClanConquestConfig$SettingID.WAGER_DIVISION_BIG_GEORGE_SPLIT_ALL_ATTACKERS_PERCENTAGE, Float.valueOf(0.3f));
        ltc.put(SFClanConquestConfig$SettingID.WAGER_DIVISION_BIG_GEORGE_SPLIT_DAMAGERS_PERCENTAGE, Float.valueOf(0.3f));
        ltd.put(SFClanConquestConfig$SettingID.CLAN_SIZE_LIMIT_INCLUDES_TRIAL_ACCOUNT_MEMBERS, true);
        ltd.put(SFClanConquestConfig$SettingID.GLYPH_HARVEST_ENABLED, true);
        ltd.put(SFClanConquestConfig$SettingID.DEFENDERS_CAN_INITIATE_ATTACK_CHALLENGES, false);
        ltd.put(SFClanConquestConfig$SettingID.ATTACKERS_CITIES_CAN_BE_COUNTER_CHALLENGED, false);
        ltd.put(SFClanConquestConfig$SettingID.ATTACKERS_CAN_JOIN_CHALLENGES_AFTER_PHASE_ONE, false);
        ltd.put(SFClanConquestConfig$SettingID.ASSET_HOLDERS_MUST_PAY_WAGERS, false);
        ltd.put(SFClanConquestConfig$SettingID.WAGER_PERCENTAGE_FOR_SIEGE_STONE_DESTRUCTION_LOST_FOR_OTHERS, true);
        ltd.put(SFClanConquestConfig$SettingID.MONITOR_DAMAGE_DONE_TO_SIEGE_STONES, false);
        ltd.put(SFClanConquestConfig$SettingID.CHALLENGE_TIME_OUT_IS_A_WIN_FOR_DEFENDERS, false);
        ltd.put(SFClanConquestConfig$SettingID.ATTACKER_CITIES_CAN_BE_TAKEN_BY_ALL_CLANS, false);
        ltd.put(SFClanConquestConfig$SettingID.ATTACKER_CITIES_THAT_ARE_TAKEN_BY_PLAYERS_BECOME_NEUTRAL, false);
        ltd.put(SFClanConquestConfig$SettingID.ALL_ATTACKERS_REMOVED_IN_PHASE_ONE_ENDS_THE_CHALLENGE, true);
        ltd.put(SFClanConquestConfig$SettingID.ATTACKERS_CITIES_BECOME_VULNERABLE, true);
        ltd.put(SFClanConquestConfig$SettingID.SIEGE_STONES_CAN_BE_PLACED_AFTER_PHASE_ONE, false);
        ltd.put(SFClanConquestConfig$SettingID.SIEGE_STONES_VULNERABLE_ONLY_IN_PHASE_ONE, false);
        ltd.put(SFClanConquestConfig$SettingID.ATTACKERS_ARE_ALLOWED_TO_BUILD_IN_PHASE_ONE, false);
        ltd.put(SFClanConquestConfig$SettingID.ATTACKERS_ARE_ALLOWED_TO_BUILD_IN_PHASE_TWO, false);
        ltd.put(SFClanConquestConfig$SettingID.DEFENDERS_ARE_ALLOWED_TO_BUILD_IN_PHASE_ONE, false);
        ltd.put(SFClanConquestConfig$SettingID.DEFENDERS_ARE_ALLOWED_TO_BUILD_IN_PHASE_TWO, false);
        ltd.put(SFClanConquestConfig$SettingID.LOG_VERBOSE_OUTPUT_IN_DEBUG, true);
        lte.put(SFClanConquestConfig$SettingID.SIEGE_STONE_ITEM_RESOURCE_NAMES_ALLOWED_AROUND_HAMLETS, "r_Siege Bindstone Large Item,r_Siege Bindstone Medium Item,r_Siege Bindstone Small Item");
        lte.put(SFClanConquestConfig$SettingID.SIEGE_STONE_ITEM_RESOURCE_NAMES_ALLOWED_AROUND_CITIES, "r_Siege Bindstone Large Item,r_Siege Bindstone Medium Item,r_Siege Bindstone Small Item");
        ltf.put(SFClanConquestConfig$SettingID.SIEGE_STONE_ITEM_RESOURCE_TYPES_ALLOWED_AROUND_HAMLETS, null);
        ltf.put(SFClanConquestConfig$SettingID.SIEGE_STONE_ITEM_RESOURCE_TYPES_ALLOWED_AROUND_CITIES, null);
        ltg.put(SFClanConquestConfig$SettingID.WAGER_DIVISION, SFClanConquestConfig$SFClanConquestWagerDivision.WINNER_TAKES_ALL);
        ltg.put(SFClanConquestConfig$SettingID.ATTACKER_LOSS_CONDITION, SFClanConquestConfig$SFClanConquestAttackerLossCondition.CITIES_OF_EQUAL_OR_GREATER_POWER_OR_SIEGE_STONES);
        lth.put(SFClanConquestConfig$SettingID.WAGER_DIVISION, SFClanConquestConfig$SFClanConquestWagerDivision.values());
        lth.put(SFClanConquestConfig$SettingID.ATTACKER_LOSS_CONDITION, SFClanConquestConfig$SFClanConquestAttackerLossCondition.values());
        lth.put(SFClanConquestConfig$SettingID.MINIMUM_SIEGE_STONES_REQUIRED, new SFClanConquestConfig$SettingID[]{SFClanConquestConfig$SettingID.MAXIMUM_SIEGE_STONES_ALLOWED_AROUND_HAMLETS, SFClanConquestConfig$SettingID.MAXIMUM_SIEGE_STONES_ALLOWED_AROUND_CITIES});
        lth.put(SFClanConquestConfig$SettingID.MAXIMUM_SIEGE_STONES_ALLOWED_AROUND_HAMLETS, SFClanConquestConfig$SettingID.MINIMUM_SIEGE_STONES_REQUIRED);
        lth.put(SFClanConquestConfig$SettingID.MAXIMUM_SIEGE_STONES_ALLOWED_AROUND_CITIES, SFClanConquestConfig$SettingID.MINIMUM_SIEGE_STONES_REQUIRED);
        lth.put(SFClanConquestConfig$SettingID.SIEGE_STONE_MINIMUM_DISTANCE_FROM_CITY, SFClanConquestConfig$SettingID.SIEGE_STONE_MAXIMUM_DISTANCE_FROM_CITY);
        lth.put(SFClanConquestConfig$SettingID.SIEGE_STONE_MAXIMUM_DISTANCE_FROM_CITY, SFClanConquestConfig$SettingID.SIEGE_STONE_MINIMUM_DISTANCE_FROM_CITY);
        lth.put(SFClanConquestConfig$SettingID.WAGER_DIVISION_BIG_GEORGE_SPLIT_ALL_ATTACKERS_PERCENTAGE, new SFClanConquestConfig$SettingID[]{SFClanConquestConfig$SettingID.WAGER_DIVISION_BIG_GEORGE_SPLIT_DAMAGERS_PERCENTAGE, SFClanConquestConfig$SettingID.WAGER_DIVISION_BIG_GEORGE_SPLIT_WINNERS_PERCENTAGE});
        lth.put(SFClanConquestConfig$SettingID.WAGER_DIVISION_BIG_GEORGE_SPLIT_DAMAGERS_PERCENTAGE, new SFClanConquestConfig$SettingID[]{SFClanConquestConfig$SettingID.WAGER_DIVISION_BIG_GEORGE_SPLIT_WINNERS_PERCENTAGE, SFClanConquestConfig$SettingID.WAGER_DIVISION_BIG_GEORGE_SPLIT_ALL_ATTACKERS_PERCENTAGE});
        lth.put(SFClanConquestConfig$SettingID.WAGER_DIVISION_BIG_GEORGE_SPLIT_WINNERS_PERCENTAGE, new SFClanConquestConfig$SettingID[]{SFClanConquestConfig$SettingID.WAGER_DIVISION_BIG_GEORGE_SPLIT_ALL_ATTACKERS_PERCENTAGE, SFClanConquestConfig$SettingID.WAGER_DIVISION_BIG_GEORGE_SPLIT_DAMAGERS_PERCENTAGE});
    }
}

