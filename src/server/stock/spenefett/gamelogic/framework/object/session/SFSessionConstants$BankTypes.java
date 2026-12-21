// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.session;

public final class SFSessionConstants$BankTypes
extends Enum {
    public static final /* enum */ SFSessionConstants$BankTypes CLAN_BANK_DYNAMIC;
    public static final /* enum */ SFSessionConstants$BankTypes CLAN_BANK_STATIC;
    public static final /* enum */ SFSessionConstants$BankTypes PERSONAL_BANK_DYNAMIC;
    public static final /* enum */ SFSessionConstants$BankTypes PERSONAL_BANK_STATIC;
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
    private static final /* synthetic */ SFSessionConstants$BankTypes[] gcp;
    static final /* synthetic */ boolean s;

    public static SFSessionConstants$BankTypes[] values() {
        return (SFSessionConstants$BankTypes[])gcp.clone();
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

    public static SFSessionConstants$BankTypes getBankType(int n2) {
        SFSessionConstants$BankTypes[] sFSessionConstants$BankTypesArray = SFSessionConstants$BankTypes.values();
        if (n2 < 0 || n2 >= sFSessionConstants$BankTypesArray.length) {
            dkh.c(5, "BankTypes", "getBankType() Ordinal is invalid.");
            return null;
        }
        return sFSessionConstants$BankTypesArray[n2];
    }

    public static SFSessionConstants$BankTypes getBankTypeByResourceType(int n2) {
        if (n2 == lft.laY) {
            return CLAN_STRONG_BOX;
        }
        if (n2 == lft.laX) {
            return PARTY_STRONG_BOX;
        }
        if (n2 == lft.laW) {
            return PERSONAL_STRONG_BOX;
        }
        if (n2 == lft.lbb) {
            return SHIP_STRONG_BOX;
        }
        if (n2 == lft.lbc) {
            return SHIP_CLAN_STRONG_BOX;
        }
        if (n2 == lft.laZ) {
            return SHIP_FISH_STRONG_BOX;
        }
        if (n2 == lft.lbj) {
            return LOOTABLE_PERSONAL_STRONG_BOX;
        }
        if (n2 == lft.lbk) {
            return LOOTABLE_PARTY_STRONG_BOX;
        }
        if (n2 == lft.lbl) {
            return LOOTABLE_CLAN_STRONG_BOX;
        }
        if (n2 == lft.lbm) {
            return LOOTABLE_SHIP_STRONG_BOX;
        }
        if (n2 == lft.lbn) {
            return LOOTABLE_SHIP_CLAN_STRONG_BOX;
        }
        if (hsj.bvJ().isDescendant(n2, lft.lfM)) {
            return PLAYER_HOUSE_BANK;
        }
        return PLAYER_HOUSE_BANK;
    }

    public boolean isClanBank() {
        switch (this) {
            case CLAN_BANK_DYNAMIC: 
            case CLAN_BANK_STATIC: {
                return true;
            }
        }
        return false;
    }

    public boolean isDynamicBank() {
        switch (this) {
            case CLAN_BANK_DYNAMIC: 
            case PERSONAL_BANK_DYNAMIC: 
            case PLAYER_HOUSE_BANK: 
            case CLAN_STRONG_BOX: 
            case PERSONAL_STRONG_BOX: 
            case PARTY_STRONG_BOX: 
            case SHIP_STRONG_BOX: 
            case SHIP_CLAN_STRONG_BOX: 
            case SHIP_FISH_STRONG_BOX: 
            case LOOTABLE_PERSONAL_STRONG_BOX: 
            case LOOTABLE_PARTY_STRONG_BOX: 
            case LOOTABLE_CLAN_STRONG_BOX: 
            case LOOTABLE_SHIP_STRONG_BOX: 
            case LOOTABLE_SHIP_CLAN_STRONG_BOX: {
                return true;
            }
            case CLAN_BANK_STATIC: 
            case PERSONAL_BANK_STATIC: {
                return false;
            }
        }
        dkh.c(5, "BankTypes", "isDynamicBank() Invalid banktype found: " + (Object)((Object)this));
        if (!s) {
            throw new AssertionError();
        }
        return false;
    }

    public boolean isPersonalBank() {
        switch (this) {
            case PERSONAL_BANK_DYNAMIC: 
            case PERSONAL_BANK_STATIC: {
                return true;
            }
        }
        return false;
    }

    public boolean isShipStrongBoxBank() {
        switch (this) {
            case SHIP_STRONG_BOX: 
            case SHIP_CLAN_STRONG_BOX: 
            case SHIP_FISH_STRONG_BOX: 
            case LOOTABLE_SHIP_STRONG_BOX: 
            case LOOTABLE_SHIP_CLAN_STRONG_BOX: {
                return true;
            }
        }
        return false;
    }

    public boolean isStrongBoxBank() {
        switch (this) {
            case CLAN_STRONG_BOX: 
            case PERSONAL_STRONG_BOX: 
            case PARTY_STRONG_BOX: 
            case LOOTABLE_PERSONAL_STRONG_BOX: 
            case LOOTABLE_PARTY_STRONG_BOX: 
            case LOOTABLE_CLAN_STRONG_BOX: {
                return true;
            }
        }
        return false;
    }

    public boolean isRequireAccessCheck() {
        switch (this) {
            case CLAN_BANK_DYNAMIC: 
            case CLAN_BANK_STATIC: {
                return true;
            }
            case PERSONAL_BANK_DYNAMIC: 
            case SHIP_STRONG_BOX: 
            case SHIP_FISH_STRONG_BOX: 
            case LOOTABLE_PERSONAL_STRONG_BOX: 
            case LOOTABLE_PARTY_STRONG_BOX: 
            case LOOTABLE_CLAN_STRONG_BOX: 
            case LOOTABLE_SHIP_STRONG_BOX: 
            case LOOTABLE_SHIP_CLAN_STRONG_BOX: 
            case PERSONAL_BANK_STATIC: {
                return false;
            }
            case PLAYER_HOUSE_BANK: {
                return true;
            }
            case CLAN_STRONG_BOX: 
            case PERSONAL_STRONG_BOX: 
            case PARTY_STRONG_BOX: 
            case SHIP_CLAN_STRONG_BOX: {
                return true;
            }
        }
        dkh.c(5, "BankTypes", "isRequireAccessCheck() Invalid banktype found: " + (Object)((Object)this));
        if (!s) {
            throw new AssertionError();
        }
        return false;
    }

    static {
        s = !abn.class.desiredAssertionStatus();
        CLAN_BANK_DYNAMIC = new SFSessionConstants$BankTypes("CLAN_BANK_DYNAMIC", 0);
        CLAN_BANK_STATIC = new SFSessionConstants$BankTypes("CLAN_BANK_STATIC", 1);
        PERSONAL_BANK_DYNAMIC = new SFSessionConstants$BankTypes("PERSONAL_BANK_DYNAMIC", 2);
        PERSONAL_BANK_STATIC = new SFSessionConstants$BankTypes("PERSONAL_BANK_STATIC", 3);
        PLAYER_HOUSE_BANK = new SFSessionConstants$BankTypes("PLAYER_HOUSE_BANK", 4);
        PERSONAL_STRONG_BOX = new SFSessionConstants$BankTypes("PERSONAL_STRONG_BOX", 5);
        PARTY_STRONG_BOX = new SFSessionConstants$BankTypes("PARTY_STRONG_BOX", 6);
        CLAN_STRONG_BOX = new SFSessionConstants$BankTypes("CLAN_STRONG_BOX", 7);
        SHIP_STRONG_BOX = new SFSessionConstants$BankTypes("SHIP_STRONG_BOX", 8);
        SHIP_CLAN_STRONG_BOX = new SFSessionConstants$BankTypes("SHIP_CLAN_STRONG_BOX", 9);
        SHIP_FISH_STRONG_BOX = new SFSessionConstants$BankTypes("SHIP_FISH_STRONG_BOX", 10);
        LOOTABLE_PERSONAL_STRONG_BOX = new SFSessionConstants$BankTypes("LOOTABLE_PERSONAL_STRONG_BOX", 11);
        LOOTABLE_PARTY_STRONG_BOX = new SFSessionConstants$BankTypes("LOOTABLE_PARTY_STRONG_BOX", 12);
        LOOTABLE_CLAN_STRONG_BOX = new SFSessionConstants$BankTypes("LOOTABLE_CLAN_STRONG_BOX", 13);
        LOOTABLE_SHIP_STRONG_BOX = new SFSessionConstants$BankTypes("LOOTABLE_SHIP_STRONG_BOX", 14);
        LOOTABLE_SHIP_CLAN_STRONG_BOX = new SFSessionConstants$BankTypes("LOOTABLE_SHIP_CLAN_STRONG_BOX", 15);
        gcp = new SFSessionConstants$BankTypes[]{CLAN_BANK_DYNAMIC, CLAN_BANK_STATIC, PERSONAL_BANK_DYNAMIC, PERSONAL_BANK_STATIC, PLAYER_HOUSE_BANK, PERSONAL_STRONG_BOX, PARTY_STRONG_BOX, CLAN_STRONG_BOX, SHIP_STRONG_BOX, SHIP_CLAN_STRONG_BOX, SHIP_FISH_STRONG_BOX, LOOTABLE_PERSONAL_STRONG_BOX, LOOTABLE_PARTY_STRONG_BOX, LOOTABLE_CLAN_STRONG_BOX, LOOTABLE_SHIP_STRONG_BOX, LOOTABLE_SHIP_CLAN_STRONG_BOX};
    }
}

