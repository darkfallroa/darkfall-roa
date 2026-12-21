// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan.conquest;

import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SettingID;

public final class SFClanConquestConfig$SFClanConquestChallengePhase
extends Enum {
    public static final /* enum */ SFClanConquestConfig$SFClanConquestChallengePhase INACTIVE = new SFClanConquestConfig$SFClanConquestChallengePhase("INACTIVE", 0);
    public static final /* enum */ SFClanConquestConfig$SFClanConquestChallengePhase PHASE_ONE = new SFClanConquestConfig$SFClanConquestChallengePhase("PHASE_ONE", 1);
    public static final /* enum */ SFClanConquestConfig$SFClanConquestChallengePhase PHASE_TWO = new SFClanConquestConfig$SFClanConquestChallengePhase("PHASE_TWO", 2);
    public static final /* enum */ SFClanConquestConfig$SFClanConquestChallengePhase CHALLENGE_ENDED = new SFClanConquestConfig$SFClanConquestChallengePhase("CHALLENGE_ENDED", 3);
    private static final /* synthetic */ SFClanConquestConfig$SFClanConquestChallengePhase[] ltm;

    public static SFClanConquestConfig$SFClanConquestChallengePhase[] values() {
        return (SFClanConquestConfig$SFClanConquestChallengePhase[])ltm.clone();
    }

    public static SFClanConquestConfig$SFClanConquestChallengePhase valueOf(String string) {
        return Enum.valueOf(SFClanConquestConfig$SFClanConquestChallengePhase.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClanConquestConfig$SFClanConquestChallengePhase() {
        void var2_-1;
        void var1_-1;
    }

    public boolean isActivePhase() {
        return this.ordinal() > INACTIVE.ordinal() && this.ordinal() < CHALLENGE_ENDED.ordinal();
    }

    public static SFClanConquestConfig$SFClanConquestChallengePhase getPhaseFromOrdinal(int n) {
        if (n < 0 || n > CHALLENGE_ENDED.ordinal()) {
            return INACTIVE;
        }
        SFClanConquestConfig$SFClanConquestChallengePhase[] sFClanConquestConfig$SFClanConquestChallengePhaseArray = (SFClanConquestConfig$SFClanConquestChallengePhase[])SFClanConquestConfig$SFClanConquestChallengePhase.class.getEnumConstants();
        return sFClanConquestConfig$SFClanConquestChallengePhaseArray[n];
    }

    public static SFClanConquestConfig$SFClanConquestChallengePhase getPhaseByName(String string) {
        if (string == null || string.isEmpty()) {
            return null;
        }
        for (SFClanConquestConfig$SFClanConquestChallengePhase sFClanConquestConfig$SFClanConquestChallengePhase : SFClanConquestConfig$SFClanConquestChallengePhase.values()) {
            if (sFClanConquestConfig$SFClanConquestChallengePhase.name().compareToIgnoreCase(string) != 0) continue;
            return sFClanConquestConfig$SFClanConquestChallengePhase;
        }
        return null;
    }

    public double length() {
        switch (this.ordinal()) {
            case 1: {
                return (Double)SFClanConquestConfig.lta.get((Object)SFClanConquestConfig$SettingID.PHASE_ONE_LENGTH);
            }
            case 2: {
                return (Double)SFClanConquestConfig.lta.get((Object)SFClanConquestConfig$SettingID.PHASE_TWO_LENGTH);
            }
        }
        return -1.0;
    }

    public boolean canAttackerJoin(boolean bl, double d) {
        switch (this.ordinal()) {
            case 1: {
                if (d <= (Double)SFClanConquestConfig.lta.get((Object)SFClanConquestConfig$SettingID.ATTACKER_VULNERABILITY_OFFSET_TIME) + 60.0) {
                    return false;
                }
                return SFClanConquestConfig.enq().canAttackerJoin(bl);
            }
            case 2: {
                if (!((Boolean)SFClanConquestConfig.ltd.get((Object)SFClanConquestConfig$SettingID.ATTACKERS_CAN_JOIN_CHALLENGES_AFTER_PHASE_ONE)).booleanValue()) {
                    return false;
                }
                return SFClanConquestConfig.enq().canAttackerJoin(bl);
            }
            case 3: {
                return false;
            }
        }
        return SFClanConquestConfig.enq().canAttackerJoin(bl);
    }

    public boolean isSiegeStonePlacementAllowed(boolean bl, double d) {
        switch (this.ordinal()) {
            case 1: {
                return d >= (Double)SFClanConquestConfig.lta.get((Object)SFClanConquestConfig$SettingID.ATTACKER_VULNERABILITY_OFFSET_TIME);
            }
            case 2: {
                return (Boolean)SFClanConquestConfig.ltd.get((Object)SFClanConquestConfig$SettingID.SIEGE_STONES_CAN_BE_PLACED_AFTER_PHASE_ONE) | SFClanConquestConfig.enq().isSiegeStonePlacementRequired(bl);
            }
        }
        return false;
    }

    public boolean isAttackerAllowedToBuild() {
        switch (this.ordinal()) {
            case 1: {
                return (Boolean)SFClanConquestConfig.ltd.get((Object)SFClanConquestConfig$SettingID.ATTACKERS_ARE_ALLOWED_TO_BUILD_IN_PHASE_ONE);
            }
            case 2: {
                return (Boolean)SFClanConquestConfig.ltd.get((Object)SFClanConquestConfig$SettingID.ATTACKERS_ARE_ALLOWED_TO_BUILD_IN_PHASE_TWO);
            }
        }
        return true;
    }

    public boolean isDefenderAllowedToBuild() {
        switch (this.ordinal()) {
            case 1: {
                return (Boolean)SFClanConquestConfig.ltd.get((Object)SFClanConquestConfig$SettingID.DEFENDERS_ARE_ALLOWED_TO_BUILD_IN_PHASE_ONE);
            }
            case 2: {
                return (Boolean)SFClanConquestConfig.ltd.get((Object)SFClanConquestConfig$SettingID.DEFENDERS_ARE_ALLOWED_TO_BUILD_IN_PHASE_TWO);
            }
        }
        return true;
    }

    public boolean shouldDefenderCityIgnoreMaintenance() {
        switch (this.ordinal()) {
            case 1: 
            case 2: {
                return true;
            }
        }
        return false;
    }

    private static /* synthetic */ SFClanConquestConfig$SFClanConquestChallengePhase[] eob() {
        return new SFClanConquestConfig$SFClanConquestChallengePhase[]{INACTIVE, PHASE_ONE, PHASE_TWO, CHALLENGE_ENDED};
    }

    static {
        ltm = SFClanConquestConfig$SFClanConquestChallengePhase.eob();
    }
}

