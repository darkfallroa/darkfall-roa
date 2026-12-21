// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.inventory;

import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;

public final class SFInventoryConstants$InventoryType
extends Enum
implements ndw {
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_NONE = new SFInventoryConstants$InventoryType("INVENTORY_NONE", 0);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_BACKPACK = new SFInventoryConstants$InventoryType("INVENTORY_BACKPACK", 1);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_BANK = new SFInventoryConstants$InventoryType("INVENTORY_BANK", 2);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_BANK_EXTENSION = new SFInventoryConstants$InventoryType("INVENTORY_BANK_EXTENSION", 3);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_CLAN_VAULT = new SFInventoryConstants$InventoryType("INVENTORY_CLAN_VAULT", 4);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_CLAN_VAULT2 = new SFInventoryConstants$InventoryType("INVENTORY_CLAN_VAULT2", 5);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_CLAN_VAULT3 = new SFInventoryConstants$InventoryType("INVENTORY_CLAN_VAULT3", 6);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_CLAN_VAULT4 = new SFInventoryConstants$InventoryType("INVENTORY_CLAN_VAULT4", 7);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_CLAN_VAULT5 = new SFInventoryConstants$InventoryType("INVENTORY_CLAN_VAULT5", 8);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_LOOT_MONSTER = new SFInventoryConstants$InventoryType("INVENTORY_LOOT_MONSTER", 9);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_LOOT_PLAYER = new SFInventoryConstants$InventoryType("INVENTORY_LOOT_PLAYER", 10);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_LOOT_DROPPED_ITEM = new SFInventoryConstants$InventoryType("INVENTORY_LOOT_DROPPED_ITEM", 11);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_PLAYER_HOUSE_BANK = new SFInventoryConstants$InventoryType("INVENTORY_PLAYER_HOUSE_BANK", 12);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_PLAYER_PERSONAL_STRONG_BOX = new SFInventoryConstants$InventoryType("INVENTORY_PLAYER_PERSONAL_STRONG_BOX", 13);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_PLAYER_PARTY_STRONG_BOX = new SFInventoryConstants$InventoryType("INVENTORY_PLAYER_PARTY_STRONG_BOX", 14);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_PLAYER_CLAN_STRONG_BOX = new SFInventoryConstants$InventoryType("INVENTORY_PLAYER_CLAN_STRONG_BOX", 15);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_PLAYER_SHIP_STRONG_BOX = new SFInventoryConstants$InventoryType("INVENTORY_PLAYER_SHIP_STRONG_BOX", 16);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_PLAYER_SHIP_CLAN_STRONG_BOX = new SFInventoryConstants$InventoryType("INVENTORY_PLAYER_SHIP_CLAN_STRONG_BOX", 17);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_PLAYER_SHIP_FISH_BOX = new SFInventoryConstants$InventoryType("INVENTORY_PLAYER_SHIP_FISH_BOX", 18);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_PLAYER_LOOTABLE_PERSONAL_STRONG_BOX = new SFInventoryConstants$InventoryType("INVENTORY_PLAYER_LOOTABLE_PERSONAL_STRONG_BOX", 19);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_PLAYER_LOOTABLE_PARTY_STRONG_BOX = new SFInventoryConstants$InventoryType("INVENTORY_PLAYER_LOOTABLE_PARTY_STRONG_BOX", 20);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_PLAYER_LOOTABLE_CLAN_STRONG_BOX = new SFInventoryConstants$InventoryType("INVENTORY_PLAYER_LOOTABLE_CLAN_STRONG_BOX", 21);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_PLAYER_LOOTABLE_SHIP_STRONG_BOX = new SFInventoryConstants$InventoryType("INVENTORY_PLAYER_LOOTABLE_SHIP_STRONG_BOX", 22);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_PLAYER_LOOTABLE_SHIP_CLAN_STRONG_BOX = new SFInventoryConstants$InventoryType("INVENTORY_PLAYER_LOOTABLE_SHIP_CLAN_STRONG_BOX", 23);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_SHIP_FLOATING_STRONG_BOX = new SFInventoryConstants$InventoryType("INVENTORY_SHIP_FLOATING_STRONG_BOX", 24);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_TRADING_OTHER = new SFInventoryConstants$InventoryType("INVENTORY_TRADING_OTHER", 25);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_TRADING_OWN = new SFInventoryConstants$InventoryType("INVENTORY_TRADING_OWN", 26);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_VENDOR = new SFInventoryConstants$InventoryType("INVENTORY_VENDOR", 27);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_WOODENCRATE = new SFInventoryConstants$InventoryType("INVENTORY_WOODENCRATE", 28);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_OWNED_VENDOR = new SFInventoryConstants$InventoryType("INVENTORY_OWNED_VENDOR", 29);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_CONTAINER_ENCHANTMENT = new SFInventoryConstants$InventoryType("INVENTORY_CONTAINER_ENCHANTMENT", 30);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_CONTAINER_RESEARCH = new SFInventoryConstants$InventoryType("INVENTORY_CONTAINER_RESEARCH", 31);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_CONTAINER_EXCHANGE = new SFInventoryConstants$InventoryType("INVENTORY_CONTAINER_EXCHANGE", 32);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_CONTAINER_GENERIC = new SFInventoryConstants$InventoryType("INVENTORY_CONTAINER_GENERIC", 33);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_CONTAINER_RUNE_BOOK = new SFInventoryConstants$InventoryType("INVENTORY_CONTAINER_RUNE_BOOK", 34);
    public static final /* enum */ SFInventoryConstants$InventoryType INVENTORY_CONTAINER_PAPERDOLL = new SFInventoryConstants$InventoryType("INVENTORY_CONTAINER_PAPERDOLL", 35);
    private static final /* synthetic */ SFInventoryConstants$InventoryType[] onc;

    public static SFInventoryConstants$InventoryType[] values() {
        return (SFInventoryConstants$InventoryType[])onc.clone();
    }

    public static SFInventoryConstants$InventoryType valueOf(String string) {
        return Enum.valueOf(SFInventoryConstants$InventoryType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFInventoryConstants$InventoryType() {
        void var2_-1;
        void var1_-1;
    }

    public static SFInventoryConstants$InventoryType getInventoryType(int n) {
        SFInventoryConstants$InventoryType[] sFInventoryConstants$InventoryTypeArray = SFInventoryConstants$InventoryType.values();
        if (n <= 0 || n >= sFInventoryConstants$InventoryTypeArray.length) {
            nhv.aav(5, "InventoryTypes", "getInventoryType() Ordinal is invalid.");
            return null;
        }
        return sFInventoryConstants$InventoryTypeArray[n];
    }

    public static SFInventoryConstants$InventoryType getInventoryType(String string) {
        if (string == null) {
            nhv.aav(5, "InventoryTypes", "getInventoryType() InventoryName is null.");
            return null;
        }
        SFInventoryConstants$InventoryType[] sFInventoryConstants$InventoryTypeArray = SFInventoryConstants$InventoryType.values();
        int n = sFInventoryConstants$InventoryTypeArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFInventoryConstants$InventoryTypeArray[i].name().equalsIgnoreCase(string)) continue;
            return sFInventoryConstants$InventoryTypeArray[i];
        }
        nhv.aav(5, "InventoryTypes", "getInventoryType() InventoryName '" + string + "' is invalid.");
        return null;
    }

    public static SFInventoryConstants$InventoryType getInventoryTypeByResourceType(int n) {
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.vds)) {
            return INVENTORY_PLAYER_HOUSE_BANK;
        }
        if (SFResourceConstants.umn == n) {
            return INVENTORY_PLAYER_PERSONAL_STRONG_BOX;
        }
        if (SFResourceConstants.umo == n) {
            return INVENTORY_PLAYER_PARTY_STRONG_BOX;
        }
        if (SFResourceConstants.ump == n) {
            return INVENTORY_PLAYER_CLAN_STRONG_BOX;
        }
        if (SFResourceConstants.und == n) {
            return INVENTORY_PLAYER_LOOTABLE_PERSONAL_STRONG_BOX;
        }
        if (SFResourceConstants.une == n) {
            return INVENTORY_PLAYER_LOOTABLE_PARTY_STRONG_BOX;
        }
        if (SFResourceConstants.unf == n) {
            return INVENTORY_PLAYER_LOOTABLE_CLAN_STRONG_BOX;
        }
        if (SFResourceConstants.ums == n) {
            return INVENTORY_PLAYER_SHIP_STRONG_BOX;
        }
        if (SFResourceConstants.umt == n) {
            return INVENTORY_PLAYER_SHIP_CLAN_STRONG_BOX;
        }
        if (SFResourceConstants.umq == n) {
            return INVENTORY_PLAYER_SHIP_FISH_BOX;
        }
        if (SFResourceConstants.ung == n) {
            return INVENTORY_PLAYER_LOOTABLE_SHIP_STRONG_BOX;
        }
        if (SFResourceConstants.unh == n) {
            return INVENTORY_PLAYER_LOOTABLE_SHIP_CLAN_STRONG_BOX;
        }
        return null;
    }

    public static nlg getInventoryUtterance(SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType) {
        if (sFInventoryConstants$InventoryType == null) {
            nhv.aav(5, "InventoryTypes", "getInventoryUtterance() InventoryType is null.");
            return null;
        }
        switch (sFInventoryConstants$InventoryType.ordinal()) {
            case 1: {
                return nfb.brci;
            }
            case 2: {
                return nfb.brcj;
            }
            case 3: {
                return nfb.brck;
            }
            case 4: {
                return nfb.brcm;
            }
            case 5: {
                return nfb.brcl;
            }
            case 6: {
                return nfb.brcn;
            }
            case 7: {
                return nfb.brco;
            }
            case 8: {
                return nfb.brcp;
            }
            case 9: {
                return nfb.brcs;
            }
            case 10: {
                return nfb.brct;
            }
            case 11: {
                return nfb.brcu;
            }
            case 12: {
                return nfb.brcw;
            }
            case 13: {
                return nfb.brcy;
            }
            case 14: {
                return nfb.brcz;
            }
            case 15: {
                return nfb.brda;
            }
            case 16: {
                return nfb.brdb;
            }
            case 17: {
                return nfb.brdc;
            }
            case 18: {
                return nfb.brdd;
            }
            case 19: {
                return nfb.brcy;
            }
            case 20: {
                return nfb.brcz;
            }
            case 21: {
                return nfb.brda;
            }
            case 22: {
                return nfb.brdh;
            }
            case 23: {
                return nfb.brdi;
            }
            case 24: {
                return nfb.brdj;
            }
            case 25: {
                return null;
            }
            case 26: {
                return null;
            }
            case 27: {
                return null;
            }
            case 28: {
                return nfb.brcx;
            }
            case 30: {
                return null;
            }
            case 31: {
                return null;
            }
            case 32: {
                return null;
            }
            case 33: {
                return nfb.brcq;
            }
            case 34: {
                return nfb.brcr;
            }
            case 35: {
                return nfb.brcv;
            }
        }
        nhv.aav(5, "InventoryTypes", "getInventoryUtterance() Unhandled inventorytype provided: " + String.valueOf(sFInventoryConstants$InventoryType));
        return null;
    }

    public static boolean isValidRootInventoryType(SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType) {
        switch (sFInventoryConstants$InventoryType.ordinal()) {
            case 0: 
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 9: 
            case 10: 
            case 11: 
            case 12: 
            case 13: 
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
            case 25: 
            case 26: 
            case 27: 
            case 28: {
                return true;
            }
            case 30: 
            case 31: 
            case 32: 
            case 33: 
            case 34: 
            case 35: {
                return false;
            }
        }
        nhv.aav(5, "InventoryTypes", "isValidRootInventoryType() Invalid inventorytype provided: " + String.valueOf(sFInventoryConstants$InventoryType));
        return false;
    }

    static boolean aad(SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType) {
        switch (sFInventoryConstants$InventoryType.ordinal()) {
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 12: {
                return true;
            }
        }
        return false;
    }

    static boolean aae(SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType) {
        switch (sFInventoryConstants$InventoryType.ordinal()) {
            case 0: 
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 9: 
            case 10: 
            case 11: 
            case 12: 
            case 13: 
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
            case 25: 
            case 26: 
            case 27: 
            case 28: {
                return false;
            }
            case 1: 
            case 30: 
            case 31: 
            case 32: 
            case 33: 
            case 34: 
            case 35: {
                return true;
            }
        }
        nhv.aav(5, "InventoryTypes", "isWithinBackpack() Invalid inventorytype provided: " + String.valueOf(sFInventoryConstants$InventoryType));
        return false;
    }

    @Override
    public String utterDisplayName() {
        return "";
    }

    @Override
    public Class getEnumClass() {
        return SFInventoryConstants$InventoryType.class;
    }

    private static /* synthetic */ SFInventoryConstants$InventoryType[] fnc() {
        return new SFInventoryConstants$InventoryType[]{INVENTORY_NONE, INVENTORY_BACKPACK, INVENTORY_BANK, INVENTORY_BANK_EXTENSION, INVENTORY_CLAN_VAULT, INVENTORY_CLAN_VAULT2, INVENTORY_CLAN_VAULT3, INVENTORY_CLAN_VAULT4, INVENTORY_CLAN_VAULT5, INVENTORY_LOOT_MONSTER, INVENTORY_LOOT_PLAYER, INVENTORY_LOOT_DROPPED_ITEM, INVENTORY_PLAYER_HOUSE_BANK, INVENTORY_PLAYER_PERSONAL_STRONG_BOX, INVENTORY_PLAYER_PARTY_STRONG_BOX, INVENTORY_PLAYER_CLAN_STRONG_BOX, INVENTORY_PLAYER_SHIP_STRONG_BOX, INVENTORY_PLAYER_SHIP_CLAN_STRONG_BOX, INVENTORY_PLAYER_SHIP_FISH_BOX, INVENTORY_PLAYER_LOOTABLE_PERSONAL_STRONG_BOX, INVENTORY_PLAYER_LOOTABLE_PARTY_STRONG_BOX, INVENTORY_PLAYER_LOOTABLE_CLAN_STRONG_BOX, INVENTORY_PLAYER_LOOTABLE_SHIP_STRONG_BOX, INVENTORY_PLAYER_LOOTABLE_SHIP_CLAN_STRONG_BOX, INVENTORY_SHIP_FLOATING_STRONG_BOX, INVENTORY_TRADING_OTHER, INVENTORY_TRADING_OWN, INVENTORY_VENDOR, INVENTORY_WOODENCRATE, INVENTORY_OWNED_VENDOR, INVENTORY_CONTAINER_ENCHANTMENT, INVENTORY_CONTAINER_RESEARCH, INVENTORY_CONTAINER_EXCHANGE, INVENTORY_CONTAINER_GENERIC, INVENTORY_CONTAINER_RUNE_BOOK, INVENTORY_CONTAINER_PAPERDOLL};
    }

    static {
        onc = SFInventoryConstants$InventoryType.fnc();
    }
}

