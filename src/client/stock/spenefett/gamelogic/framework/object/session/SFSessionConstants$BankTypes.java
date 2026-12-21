// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.session;

import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.session.SFSessionConstants;
import spenefett.util.SFGamelogicInfo;

public final class SFSessionConstants$BankTypes
extends Enum {
    public static final /* enum */ SFSessionConstants$BankTypes CLAN_BANK_DYNAMIC;
    public static final /* enum */ SFSessionConstants$BankTypes CLAN_BANK_DYNAMIC2;
    public static final /* enum */ SFSessionConstants$BankTypes CLAN_BANK_DYNAMIC3;
    public static final /* enum */ SFSessionConstants$BankTypes CLAN_BANK_DYNAMIC4;
    public static final /* enum */ SFSessionConstants$BankTypes CLAN_BANK_DYNAMIC5;
    public static final /* enum */ SFSessionConstants$BankTypes CLAN_BANK_STATIC;
    public static final /* enum */ SFSessionConstants$BankTypes CLAN_BANK_STATIC2;
    public static final /* enum */ SFSessionConstants$BankTypes CLAN_BANK_STATIC3;
    public static final /* enum */ SFSessionConstants$BankTypes CLAN_BANK_STATIC4;
    public static final /* enum */ SFSessionConstants$BankTypes CLAN_BANK_STATIC5;
    public static final /* enum */ SFSessionConstants$BankTypes PERSONAL_BANK_DYNAMIC;
    public static final /* enum */ SFSessionConstants$BankTypes PERSONAL_BANK_DYNAMIC2;
    public static final /* enum */ SFSessionConstants$BankTypes PERSONAL_BANK_STATIC;
    public static final /* enum */ SFSessionConstants$BankTypes PERSONAL_BANK_STATIC2;
    public static final /* enum */ SFSessionConstants$BankTypes PLAYER_HOUSE_BANK;
    public static final /* enum */ SFSessionConstants$BankTypes PERSONAL_STRONG_BOX;
    public static final /* enum */ SFSessionConstants$BankTypes PARTY_STRONG_BOX;
    public static final /* enum */ SFSessionConstants$BankTypes CLAN_STRONG_BOX;
    public static final /* enum */ SFSessionConstants$BankTypes SHIP_STRONG_BOX;
    public static final /* enum */ SFSessionConstants$BankTypes SHIP_CLAN_STRONG_BOX;
    public static final /* enum */ SFSessionConstants$BankTypes SHIP_FISH_STRONG_BOX;
    public static final /* enum */ SFSessionConstants$BankTypes LOOTABLE_PERSONAL_STRONG_BOX;
    public static final /* enum */ SFSessionConstants$BankTypes LOOTABLE_PARTY_STRONG_BOX;
    public static final /* enum */ SFSessionConstants$BankTypes LOOTABLE_CLAN_STRONG_BOX;
    public static final /* enum */ SFSessionConstants$BankTypes LOOTABLE_SHIP_STRONG_BOX;
    public static final /* enum */ SFSessionConstants$BankTypes LOOTABLE_SHIP_CLAN_STRONG_BOX;
    private static final /* synthetic */ SFSessionConstants$BankTypes[] vrz;
    static final /* synthetic */ boolean vsa;

    public static SFSessionConstants$BankTypes[] values() {
        return (SFSessionConstants$BankTypes[])vrz.clone();
    }

    public static SFSessionConstants$BankTypes valueOf(String string) {
        return Enum.valueOf(SFSessionConstants$BankTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSessionConstants$BankTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFSessionConstants$BankTypes getBankType(int n) {
        SFSessionConstants$BankTypes[] sFSessionConstants$BankTypesArray = SFSessionConstants$BankTypes.values();
        if (n < 0 || n >= sFSessionConstants$BankTypesArray.length) {
            nhv.aav(5, "BankTypes", "getBankType() Ordinal is invalid.");
            return null;
        }
        return sFSessionConstants$BankTypesArray[n];
    }

    public static SFSessionConstants$BankTypes getBankTypeByResourceType(int n) {
        if (n == SFResourceConstants.ump) {
            return CLAN_STRONG_BOX;
        }
        if (n == SFResourceConstants.umo) {
            return PARTY_STRONG_BOX;
        }
        if (n == SFResourceConstants.umn) {
            return PERSONAL_STRONG_BOX;
        }
        if (n == SFResourceConstants.ums) {
            return SHIP_STRONG_BOX;
        }
        if (n == SFResourceConstants.umt) {
            return SHIP_CLAN_STRONG_BOX;
        }
        if (n == SFResourceConstants.umq) {
            return SHIP_FISH_STRONG_BOX;
        }
        if (n == SFResourceConstants.und) {
            return LOOTABLE_PERSONAL_STRONG_BOX;
        }
        if (n == SFResourceConstants.une) {
            return LOOTABLE_PARTY_STRONG_BOX;
        }
        if (n == SFResourceConstants.unf) {
            return LOOTABLE_CLAN_STRONG_BOX;
        }
        if (n == SFResourceConstants.ung) {
            return LOOTABLE_SHIP_STRONG_BOX;
        }
        if (n == SFResourceConstants.unh) {
            return LOOTABLE_SHIP_CLAN_STRONG_BOX;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.vds)) {
            return PLAYER_HOUSE_BANK;
        }
        return PLAYER_HOUSE_BANK;
    }

    public boolean isClanBank() {
        switch (this.ordinal()) {
            case 0: 
            case 5: {
                return true;
            }
        }
        return false;
    }

    public boolean isClanBank2() {
        switch (this.ordinal()) {
            case 1: 
            case 6: {
                return true;
            }
        }
        return false;
    }

    public boolean isClanBank3() {
        switch (this.ordinal()) {
            case 2: 
            case 7: {
                return true;
            }
        }
        return false;
    }

    public boolean isClanBank4() {
        switch (this.ordinal()) {
            case 3: 
            case 8: {
                return true;
            }
        }
        return false;
    }

    public boolean isClanBank5() {
        switch (this.ordinal()) {
            case 4: 
            case 9: {
                return true;
            }
        }
        return false;
    }

    public boolean isDynamicBank() {
        switch (this.ordinal()) {
            case 0: 
            case 1: 
            case 2: 
            case 10: 
            case 11: 
            case 14: 
            case 15: 
            case 16: 
            case 17: 
            case 18: 
            case 19: 
            case 20: 
            case 21: 
            case 22: 
            case 23: 
            case 24: 
            case 25: {
                return true;
            }
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 9: 
            case 12: 
            case 13: {
                return false;
            }
        }
        nhv.aav(5, "BankTypes", "isDynamicBank() Invalid banktype found: " + String.valueOf((Object)this));
        if (!vsa) {
            throw new AssertionError();
        }
        return false;
    }

    public boolean isPersonalBank() {
        switch (this.ordinal()) {
            case 10: 
            case 11: 
            case 12: 
            case 13: {
                return true;
            }
        }
        return false;
    }

    public boolean isPersonalExtensionBank() {
        switch (this.ordinal()) {
            case 11: 
            case 13: {
                return true;
            }
        }
        return false;
    }

    public boolean isShipStrongBoxBank() {
        switch (this.ordinal()) {
            case 18: 
            case 19: 
            case 20: 
            case 24: 
            case 25: {
                return true;
            }
        }
        return false;
    }

    public boolean isStrongBoxBank() {
        switch (this.ordinal()) {
            case 15: 
            case 16: 
            case 17: 
            case 21: 
            case 22: 
            case 23: {
                return true;
            }
        }
        return false;
    }

    public boolean isRequireAccessCheck() {
        switch (this.ordinal()) {
            case 0: 
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 9: {
                return true;
            }
            case 10: 
            case 11: 
            case 12: 
            case 13: 
            case 18: 
            case 20: 
            case 21: 
            case 22: 
            case 23: 
            case 24: 
            case 25: {
                return false;
            }
            case 14: {
                return true;
            }
            case 15: 
            case 16: 
            case 17: 
            case 19: {
                return true;
            }
        }
        nhv.aav(5, "BankTypes", "isRequireAccessCheck() Invalid banktype found: " + String.valueOf((Object)this));
        if (!vsa) {
            throw new AssertionError();
        }
        return false;
    }

    private static /* synthetic */ SFSessionConstants$BankTypes[] ikd() {
        return new SFSessionConstants$BankTypes[]{CLAN_BANK_DYNAMIC, CLAN_BANK_DYNAMIC2, CLAN_BANK_DYNAMIC3, CLAN_BANK_DYNAMIC4, CLAN_BANK_DYNAMIC5, CLAN_BANK_STATIC, CLAN_BANK_STATIC2, CLAN_BANK_STATIC3, CLAN_BANK_STATIC4, CLAN_BANK_STATIC5, PERSONAL_BANK_DYNAMIC, PERSONAL_BANK_DYNAMIC2, PERSONAL_BANK_STATIC, PERSONAL_BANK_STATIC2, PLAYER_HOUSE_BANK, PERSONAL_STRONG_BOX, PARTY_STRONG_BOX, CLAN_STRONG_BOX, SHIP_STRONG_BOX, SHIP_CLAN_STRONG_BOX, SHIP_FISH_STRONG_BOX, LOOTABLE_PERSONAL_STRONG_BOX, LOOTABLE_PARTY_STRONG_BOX, LOOTABLE_CLAN_STRONG_BOX, LOOTABLE_SHIP_STRONG_BOX, LOOTABLE_SHIP_CLAN_STRONG_BOX};
    }

    static {
        vsa = !SFSessionConstants.class.desiredAssertionStatus();
        CLAN_BANK_DYNAMIC = new SFSessionConstants$BankTypes("CLAN_BANK_DYNAMIC", 0);
        CLAN_BANK_DYNAMIC2 = new SFSessionConstants$BankTypes("CLAN_BANK_DYNAMIC2", 1);
        CLAN_BANK_DYNAMIC3 = new SFSessionConstants$BankTypes("CLAN_BANK_DYNAMIC3", 2);
        CLAN_BANK_DYNAMIC4 = new SFSessionConstants$BankTypes("CLAN_BANK_DYNAMIC4", 3);
        CLAN_BANK_DYNAMIC5 = new SFSessionConstants$BankTypes("CLAN_BANK_DYNAMIC5", 4);
        CLAN_BANK_STATIC = new SFSessionConstants$BankTypes("CLAN_BANK_STATIC", 5);
        CLAN_BANK_STATIC2 = new SFSessionConstants$BankTypes("CLAN_BANK_STATIC2", 6);
        CLAN_BANK_STATIC3 = new SFSessionConstants$BankTypes("CLAN_BANK_STATIC3", 7);
        CLAN_BANK_STATIC4 = new SFSessionConstants$BankTypes("CLAN_BANK_STATIC4", 8);
        CLAN_BANK_STATIC5 = new SFSessionConstants$BankTypes("CLAN_BANK_STATIC5", 9);
        PERSONAL_BANK_DYNAMIC = new SFSessionConstants$BankTypes("PERSONAL_BANK_DYNAMIC", 10);
        PERSONAL_BANK_DYNAMIC2 = new SFSessionConstants$BankTypes("PERSONAL_BANK_DYNAMIC2", 11);
        PERSONAL_BANK_STATIC = new SFSessionConstants$BankTypes("PERSONAL_BANK_STATIC", 12);
        PERSONAL_BANK_STATIC2 = new SFSessionConstants$BankTypes("PERSONAL_BANK_STATIC2", 13);
        PLAYER_HOUSE_BANK = new SFSessionConstants$BankTypes("PLAYER_HOUSE_BANK", 14);
        PERSONAL_STRONG_BOX = new SFSessionConstants$BankTypes("PERSONAL_STRONG_BOX", 15);
        PARTY_STRONG_BOX = new SFSessionConstants$BankTypes("PARTY_STRONG_BOX", 16);
        CLAN_STRONG_BOX = new SFSessionConstants$BankTypes("CLAN_STRONG_BOX", 17);
        SHIP_STRONG_BOX = new SFSessionConstants$BankTypes("SHIP_STRONG_BOX", 18);
        SHIP_CLAN_STRONG_BOX = new SFSessionConstants$BankTypes("SHIP_CLAN_STRONG_BOX", 19);
        SHIP_FISH_STRONG_BOX = new SFSessionConstants$BankTypes("SHIP_FISH_STRONG_BOX", 20);
        LOOTABLE_PERSONAL_STRONG_BOX = new SFSessionConstants$BankTypes("LOOTABLE_PERSONAL_STRONG_BOX", 21);
        LOOTABLE_PARTY_STRONG_BOX = new SFSessionConstants$BankTypes("LOOTABLE_PARTY_STRONG_BOX", 22);
        LOOTABLE_CLAN_STRONG_BOX = new SFSessionConstants$BankTypes("LOOTABLE_CLAN_STRONG_BOX", 23);
        LOOTABLE_SHIP_STRONG_BOX = new SFSessionConstants$BankTypes("LOOTABLE_SHIP_STRONG_BOX", 24);
        LOOTABLE_SHIP_CLAN_STRONG_BOX = new SFSessionConstants$BankTypes("LOOTABLE_SHIP_CLAN_STRONG_BOX", 25);
        vrz = SFSessionConstants$BankTypes.ikd();
    }
}

