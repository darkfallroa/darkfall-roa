// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

import spenefett.gamelogic.message.SFMessageBase;

public enum SFPlayerAccessLevelType {
    PLAYER,
    GAME_MASTER_01,
    GAME_MASTER_02,
    GAME_MASTER_03,
    GAME_MASTER_04,
    GAME_MASTER_05,
    GAME_MASTER_06,
    GAME_MASTER_07,
    GAME_MASTER_08,
    GAME_MASTER_09,
    GAME_MASTER_10,
    GAME_MASTER_11,
    GAME_MASTER_12,
    GAME_MASTER_13,
    GAME_MASTER_14,
    GAME_MASTER_15,
    ADMIN;

    public static final SFPlayerAccessLevelType TRAINEE;
    public static final SFPlayerAccessLevelType NOOB;
    public static final SFPlayerAccessLevelType EXPERIENCED;
    public static final SFPlayerAccessLevelType SHIFTLEAD;
    public static final SFPlayerAccessLevelType LEAD;
    public static final SFPlayerAccessLevelType MASTER;
    public static SFPlayerAccessLevelType[] Values;

    public String displayName() {
        switch (this) {
            case PLAYER: {
                return "Player";
            }
            case GAME_MASTER_01: {
                return "GM 1";
            }
            case GAME_MASTER_02: {
                return "GM 2";
            }
            case GAME_MASTER_03: {
                return "GM 3";
            }
            case GAME_MASTER_04: {
                return "GM 4";
            }
            case GAME_MASTER_05: {
                return "GM 5";
            }
            case GAME_MASTER_06: {
                return "GM 6";
            }
            case GAME_MASTER_07: {
                return "GM 7";
            }
            case GAME_MASTER_08: {
                return "GM 8";
            }
            case GAME_MASTER_09: {
                return "GM 9";
            }
            case GAME_MASTER_10: {
                return "GM 10";
            }
            case GAME_MASTER_11: {
                return "GM 11";
            }
            case GAME_MASTER_12: {
                return "GM 12";
            }
            case GAME_MASTER_13: {
                return "GM 13";
            }
            case GAME_MASTER_14: {
                return "GM 14";
            }
            case GAME_MASTER_15: {
                return "GM 15";
            }
            case ADMIN: {
                return "Admin";
            }
        }
        return "Unknown";
    }

    public boolean isGM() {
        return this.isTraineeGM();
    }

    public boolean isTraineeGM() {
        return this.ordinal() >= TRAINEE.ordinal();
    }

    public boolean isNoobGM() {
        return this.ordinal() >= NOOB.ordinal();
    }

    public boolean isExperiencedGM() {
        return this.ordinal() >= EXPERIENCED.ordinal();
    }

    public boolean isShiftLeadGM() {
        return this.ordinal() >= SHIFTLEAD.ordinal();
    }

    public boolean isLeadGM() {
        return this.ordinal() >= LEAD.ordinal();
    }

    public boolean isMasterGM() {
        return this.ordinal() >= MASTER.ordinal();
    }

    public boolean isAdmin() {
        return this.ordinal() == ADMIN.ordinal();
    }

    public boolean canPerformCameraHack() {
        return this.isTraineeGM();
    }

    public static SFPlayerAccessLevelType getAccessLevelType(int n2) {
        if (n2 < 0 || n2 >= Values.length) {
            return null;
        }
        return Values[n2];
    }

    public static SFPlayerAccessLevelType getAccessLevelType(String string) {
        if (string == null) {
            return null;
        }
        int n2 = Values.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!Values[i2].name().equalsIgnoreCase(string)) continue;
            return Values[i2];
        }
        return null;
    }

    public boolean hasAlignmentPropertyPrintAccess(dkv dkv2) {
        return this.ordinal() >= ADMIN.ordinal();
    }

    public boolean hasAlignmentPropertySetAccess(huo huo2) {
        return this.ordinal() >= ADMIN.ordinal();
    }

    public boolean hasCommandActionAccess(lgn lgn2) {
        return this.ordinal() >= ADMIN.ordinal();
    }

    public boolean hasCommandAdminAccess(djm djm2) {
        if (hip.bqA()) {
            return true;
        }
        return this.ordinal() >= ADMIN.ordinal();
    }

    public boolean hasCommandCreateIngredientsAccess(lpq lpq2) {
        return this.isAdmin();
    }

    public boolean hasCommandEquipmentAccess(bid bid2) {
        return this.isMasterGM();
    }

    public boolean hasCommandGameMasterAccess(gnw gnw2) {
        return this.isGM();
    }

    public boolean hasCommandPrintConfigAccess(fq fq2) {
        return this.isAdmin();
    }

    public boolean hasCommandSetConfigAccess(fff fff2) {
        return this.isAdmin();
    }

    public boolean hasCommandSetNameAccess(jro jro2) {
        return this.isAdmin();
    }

    public boolean hasCommandSetPropertyAccess(fmn fmn2) {
        return this.isAdmin();
    }

    public boolean hasCommandSpecialEffectAccess(lyf lyf2) {
        return this.isAdmin();
    }

    public boolean hasCommandEngineSystemDebugInfoMessageAccess(gxl gxl2) {
        return this.isAdmin();
    }

    public boolean hasCommandEngineSystemIProfControlMessageAccess(nn nn2) {
        return this.isAdmin();
    }

    public boolean hasMessagePayloadAccess(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 5377: 
            case 5379: 
            case 6162: 
            case 7976: 
            case 9234: 
            case 9237: 
            case 9241: 
            case 10267: 
            case 16652: 
            case 23301: 
            case 23302: {
                if (!this.isAdmin()) break;
                return true;
            }
            case 4624: 
            case 4626: 
            case 9235: 
            case 10753: 
            case 10754: 
            case 10755: 
            case 10756: 
            case 10757: 
            case 13910: {
                if (this.ordinal() < GAME_MASTER_15.ordinal()) break;
                return true;
            }
            case 9245: 
            case 13908: 
            case 13912: {
                if (this.ordinal() < GAME_MASTER_01.ordinal()) break;
                return true;
            }
            default: {
                return false;
            }
        }
        return false;
    }

    static {
        TRAINEE = GAME_MASTER_02;
        NOOB = GAME_MASTER_04;
        EXPERIENCED = GAME_MASTER_06;
        SHIFTLEAD = GAME_MASTER_08;
        LEAD = GAME_MASTER_10;
        MASTER = GAME_MASTER_15;
        Values = (SFPlayerAccessLevelType[])SFPlayerAccessLevelType.class.getEnumConstants();
    }
}

