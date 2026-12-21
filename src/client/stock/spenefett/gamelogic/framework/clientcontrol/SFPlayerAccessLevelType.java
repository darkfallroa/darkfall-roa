// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;

public final class SFPlayerAccessLevelType
extends Enum {
    public static final /* enum */ SFPlayerAccessLevelType PLAYER = new SFPlayerAccessLevelType("PLAYER", 0);
    public static final /* enum */ SFPlayerAccessLevelType GAME_MASTER_01 = new SFPlayerAccessLevelType("GAME_MASTER_01", 1);
    public static final /* enum */ SFPlayerAccessLevelType GAME_MASTER_02 = new SFPlayerAccessLevelType("GAME_MASTER_02", 2);
    public static final /* enum */ SFPlayerAccessLevelType GAME_MASTER_03 = new SFPlayerAccessLevelType("GAME_MASTER_03", 3);
    public static final /* enum */ SFPlayerAccessLevelType GAME_MASTER_04 = new SFPlayerAccessLevelType("GAME_MASTER_04", 4);
    public static final /* enum */ SFPlayerAccessLevelType GAME_MASTER_05 = new SFPlayerAccessLevelType("GAME_MASTER_05", 5);
    public static final /* enum */ SFPlayerAccessLevelType GAME_MASTER_06 = new SFPlayerAccessLevelType("GAME_MASTER_06", 6);
    public static final /* enum */ SFPlayerAccessLevelType GAME_MASTER_07 = new SFPlayerAccessLevelType("GAME_MASTER_07", 7);
    public static final /* enum */ SFPlayerAccessLevelType GAME_MASTER_08 = new SFPlayerAccessLevelType("GAME_MASTER_08", 8);
    public static final /* enum */ SFPlayerAccessLevelType GAME_MASTER_09 = new SFPlayerAccessLevelType("GAME_MASTER_09", 9);
    public static final /* enum */ SFPlayerAccessLevelType GAME_MASTER_10 = new SFPlayerAccessLevelType("GAME_MASTER_10", 10);
    public static final /* enum */ SFPlayerAccessLevelType GAME_MASTER_11 = new SFPlayerAccessLevelType("GAME_MASTER_11", 11);
    public static final /* enum */ SFPlayerAccessLevelType GAME_MASTER_12 = new SFPlayerAccessLevelType("GAME_MASTER_12", 12);
    public static final /* enum */ SFPlayerAccessLevelType GAME_MASTER_13 = new SFPlayerAccessLevelType("GAME_MASTER_13", 13);
    public static final /* enum */ SFPlayerAccessLevelType GAME_MASTER_14 = new SFPlayerAccessLevelType("GAME_MASTER_14", 14);
    public static final /* enum */ SFPlayerAccessLevelType GAME_MASTER_15 = new SFPlayerAccessLevelType("GAME_MASTER_15", 15);
    public static final /* enum */ SFPlayerAccessLevelType ADMIN = new SFPlayerAccessLevelType("ADMIN", 16);
    public static final SFPlayerAccessLevelType TRAINEE;
    public static final SFPlayerAccessLevelType NOOB;
    public static final SFPlayerAccessLevelType EXPERIENCED;
    public static final SFPlayerAccessLevelType SHIFTLEAD;
    public static final SFPlayerAccessLevelType LEAD;
    public static final SFPlayerAccessLevelType MASTER;
    public static SFPlayerAccessLevelType[] Values;
    private static final /* synthetic */ SFPlayerAccessLevelType[] dwl;

    public static SFPlayerAccessLevelType[] values() {
        return (SFPlayerAccessLevelType[])dwl.clone();
    }

    public static SFPlayerAccessLevelType valueOf(String string) {
        return Enum.valueOf(SFPlayerAccessLevelType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPlayerAccessLevelType() {
        void var2_-1;
        void var1_-1;
    }

    public String displayName() {
        switch (this.ordinal()) {
            case 0: {
                return "Player";
            }
            case 1: {
                return "GM 1";
            }
            case 2: {
                return "GM 2";
            }
            case 3: {
                return "GM 3";
            }
            case 4: {
                return "GM 4";
            }
            case 5: {
                return "GM 5";
            }
            case 6: {
                return "GM 6";
            }
            case 7: {
                return "GM 7";
            }
            case 8: {
                return "GM 8";
            }
            case 9: {
                return "GM 9";
            }
            case 10: {
                return "GM 10";
            }
            case 11: {
                return "GM 11";
            }
            case 12: {
                return "GM 12";
            }
            case 13: {
                return "GM 13";
            }
            case 14: {
                return "GM 14";
            }
            case 15: {
                return "GM 15";
            }
            case 16: {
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

    public static SFPlayerAccessLevelType getAccessLevelType(int n) {
        if (n < 0 || n >= Values.length) {
            return null;
        }
        return Values[n];
    }

    public static SFPlayerAccessLevelType getAccessLevelType(String string) {
        if (string == null) {
            return null;
        }
        int n = Values.length;
        for (int i = 0; i < n; ++i) {
            if (!Values[i].name().equalsIgnoreCase(string)) continue;
            return Values[i];
        }
        return null;
    }

    public boolean hasAlignmentPropertyPrintAccess(emn emn2) {
        return this.ordinal() >= GAME_MASTER_01.ordinal();
    }

    public boolean hasAlignmentPropertySetAccess(emo emo2) {
        return this.ordinal() >= LEAD.ordinal();
    }

    public boolean hasCommandActionAccess(fdv fdv2) {
        return this.ordinal() >= LEAD.ordinal();
    }

    public boolean hasCommandAdminAccess(fdw fdw2) {
        if (SFDarkfallConfig.sah()) {
            return true;
        }
        return this.ordinal() >= ADMIN.ordinal();
    }

    public boolean hasCommandCreateIngredientsAccess(fdy fdy2) {
        return this.isAdmin();
    }

    public boolean hasCommandEquipmentAccess(fef fef2) {
        return this.isMasterGM();
    }

    public boolean hasCommandGameMasterAccess(feg feg2) {
        if (!this.isGM()) {
            return false;
        }
        if (feg2 == null) {
            return true;
        }
        return this.ordinal() >= SFPlayerAccessLevelType.requiredForGameMasterOperation(feg2.rjq).ordinal();
    }

    public static SFPlayerAccessLevelType requiredForGameMasterOperation(int n) {
        switch (n) {
            case 112: {
                return TRAINEE;
            }
            case 139: 
            case 141: 
            case 142: {
                return EXPERIENCED;
            }
            case 78: 
            case 79: 
            case 90: 
            case 121: 
            case 123: 
            case 124: 
            case 129: 
            case 131: 
            case 136: 
            case 137: 
            case 143: 
            case 144: {
                return LEAD;
            }
            case 91: 
            case 92: 
            case 93: 
            case 94: 
            case 97: 
            case 98: 
            case 99: 
            case 100: 
            case 101: 
            case 107: 
            case 108: 
            case 110: 
            case 111: 
            case 115: 
            case 118: 
            case 119: 
            case 120: 
            case 126: 
            case 127: 
            case 128: 
            case 130: 
            case 138: 
            case 156: {
                return ADMIN;
            }
            case 80: 
            case 81: 
            case 89: 
            case 95: 
            case 102: 
            case 109: 
            case 113: 
            case 114: 
            case 116: 
            case 117: 
            case 122: 
            case 132: 
            case 133: 
            case 140: 
            case 145: 
            case 146: 
            case 147: {
                return ADMIN;
            }
        }
        return TRAINEE;
    }

    public boolean hasCommandPrintConfigAccess(fel fel2) {
        return this.isAdmin();
    }

    public boolean hasCommandSetConfigAccess(fem fem2) {
        return this.isAdmin();
    }

    public boolean hasCommandSetNameAccess(fen fen2) {
        return this.isAdmin();
    }

    public boolean hasCommandSetPropertyAccess(feo feo2) {
        return this.isAdmin();
    }

    public boolean hasCommandSpecialEffectAccess(fep fep2) {
        return this.isAdmin();
    }

    public boolean hasCommandEngineSystemDebugInfoMessageAccess(fec fec2) {
        return this.isAdmin();
    }

    public boolean hasCommandEngineSystemIProfControlMessageAccess(fed fed2) {
        return this.isAdmin();
    }

    public boolean hasMessagePayloadAccess(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 4633: 
            case 4635: 
            case 5377: 
            case 5379: 
            case 6162: 
            case 6170: 
            case 7976: 
            case 9234: 
            case 9237: 
            case 9241: 
            case 10267: 
            case 16652: 
            case 18725: {
                if (!this.isAdmin()) break;
                return true;
            }
            case 23302: {
                if (!this.isLeadGM()) break;
                return true;
            }
            case 23301: {
                if (!this.isTraineeGM()) break;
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
            case 16661: {
                if (!this.isExperiencedGM()) break;
                return true;
            }
            case 9245: 
            case 13908: 
            case 13912: {
                if (this.ordinal() < GAME_MASTER_01.ordinal()) break;
                return true;
            }
            case 20028: {
                return true;
            }
            default: {
                return false;
            }
        }
        return false;
    }

    private static /* synthetic */ SFPlayerAccessLevelType[] bbl() {
        return new SFPlayerAccessLevelType[]{PLAYER, GAME_MASTER_01, GAME_MASTER_02, GAME_MASTER_03, GAME_MASTER_04, GAME_MASTER_05, GAME_MASTER_06, GAME_MASTER_07, GAME_MASTER_08, GAME_MASTER_09, GAME_MASTER_10, GAME_MASTER_11, GAME_MASTER_12, GAME_MASTER_13, GAME_MASTER_14, GAME_MASTER_15, ADMIN};
    }

    static {
        dwl = SFPlayerAccessLevelType.bbl();
        TRAINEE = GAME_MASTER_02;
        NOOB = GAME_MASTER_04;
        EXPERIENCED = GAME_MASTER_06;
        SHIFTLEAD = GAME_MASTER_08;
        LEAD = GAME_MASTER_10;
        MASTER = GAME_MASTER_15;
        Values = (SFPlayerAccessLevelType[])SFPlayerAccessLevelType.class.getEnumConstants();
    }
}

