// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.inventory;

public enum SFInventoryConstants$InventoryType {
    INVENTORY_NONE,
    INVENTORY_BACKPACK,
    INVENTORY_BANK,
    INVENTORY_CLAN_VAULT,
    INVENTORY_LOOT_MONSTER,
    INVENTORY_LOOT_PLAYER,
    INVENTORY_PLAYER_HOUSE_BANK,
    INVENTORY_PLAYER_PERSONAL_STRONG_BOX,
    INVENTORY_PLAYER_PARTY_STRONG_BOX,
    INVENTORY_PLAYER_CLAN_STRONG_BOX,
    INVENTORY_PLAYER_SHIP_STRONG_BOX,
    INVENTORY_PLAYER_SHIP_CLAN_STRONG_BOX,
    INVENTORY_PLAYER_SHIP_FISH_BOX,
    INVENTORY_PLAYER_LOOTABLE_PERSONAL_STRONG_BOX,
    INVENTORY_PLAYER_LOOTABLE_PARTY_STRONG_BOX,
    INVENTORY_PLAYER_LOOTABLE_CLAN_STRONG_BOX,
    INVENTORY_PLAYER_LOOTABLE_SHIP_STRONG_BOX,
    INVENTORY_PLAYER_LOOTABLE_SHIP_CLAN_STRONG_BOX,
    INVENTORY_SHIP_FLOATING_STRONG_BOX,
    INVENTORY_TRADING_OTHER,
    INVENTORY_TRADING_OWN,
    INVENTORY_VENDOR,
    INVENTORY_WOODENCRATE,
    INVENTORY_OWNED_VENDOR,
    INVENTORY_CONTAINER_ENCHANTMENT,
    INVENTORY_CONTAINER_EXCHANGE,
    INVENTORY_CONTAINER_GENERIC,
    INVENTORY_CONTAINER_PAPERDOLL;


    public static SFInventoryConstants$InventoryType getInventoryType(int n2) {
        SFInventoryConstants$InventoryType[] sFInventoryConstants$InventoryTypeArray = SFInventoryConstants$InventoryType.values();
        if (n2 <= 0 || n2 >= sFInventoryConstants$InventoryTypeArray.length) {
            dkh.c(5, "InventoryTypes", "getInventoryType() Ordinal is invalid.");
            return null;
        }
        return sFInventoryConstants$InventoryTypeArray[n2];
    }

    public static SFInventoryConstants$InventoryType getInventoryType(String string) {
        if (string == null) {
            dkh.c(5, "InventoryTypes", "getInventoryType() InventoryName is null.");
            return null;
        }
        SFInventoryConstants$InventoryType[] sFInventoryConstants$InventoryTypeArray = SFInventoryConstants$InventoryType.values();
        int n2 = sFInventoryConstants$InventoryTypeArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFInventoryConstants$InventoryTypeArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFInventoryConstants$InventoryTypeArray[i2];
        }
        dkh.c(5, "InventoryTypes", "getInventoryType() InventoryName '" + string + "' is invalid.");
        return null;
    }

    public static SFInventoryConstants$InventoryType getInventoryTypeByResourceType(int n2) {
        if (hsj.bvJ().isDescendant(n2, lft.lfM)) {
            return INVENTORY_PLAYER_HOUSE_BANK;
        }
        if (lft.laW == n2) {
            return INVENTORY_PLAYER_PERSONAL_STRONG_BOX;
        }
        if (lft.laX == n2) {
            return INVENTORY_PLAYER_PARTY_STRONG_BOX;
        }
        if (lft.laY == n2) {
            return INVENTORY_PLAYER_CLAN_STRONG_BOX;
        }
        if (lft.lbj == n2) {
            return INVENTORY_PLAYER_LOOTABLE_PERSONAL_STRONG_BOX;
        }
        if (lft.lbk == n2) {
            return INVENTORY_PLAYER_LOOTABLE_PARTY_STRONG_BOX;
        }
        if (lft.lbl == n2) {
            return INVENTORY_PLAYER_LOOTABLE_CLAN_STRONG_BOX;
        }
        if (lft.lbb == n2) {
            return INVENTORY_PLAYER_SHIP_STRONG_BOX;
        }
        if (lft.lbc == n2) {
            return INVENTORY_PLAYER_SHIP_CLAN_STRONG_BOX;
        }
        if (lft.laZ == n2) {
            return INVENTORY_PLAYER_SHIP_FISH_BOX;
        }
        if (lft.lbm == n2) {
            return INVENTORY_PLAYER_LOOTABLE_SHIP_STRONG_BOX;
        }
        if (lft.lbn == n2) {
            return INVENTORY_PLAYER_LOOTABLE_SHIP_CLAN_STRONG_BOX;
        }
        return null;
    }

    public static hbe getInventoryUtterance(SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType) {
        if (sFInventoryConstants$InventoryType == null) {
            dkh.c(5, "InventoryTypes", "getInventoryUtterance() InventoryType is null.");
            return null;
        }
        switch (sFInventoryConstants$InventoryType) {
            case INVENTORY_BACKPACK: {
                return eab.eXu;
            }
            case INVENTORY_BANK: {
                return eab.eXv;
            }
            case INVENTORY_CLAN_VAULT: {
                return eab.eXw;
            }
            case INVENTORY_LOOT_MONSTER: {
                return eab.eXy;
            }
            case INVENTORY_LOOT_PLAYER: {
                return eab.eXz;
            }
            case INVENTORY_PLAYER_HOUSE_BANK: {
                return eab.eXB;
            }
            case INVENTORY_PLAYER_PERSONAL_STRONG_BOX: {
                return eab.eXD;
            }
            case INVENTORY_PLAYER_PARTY_STRONG_BOX: {
                return eab.eXE;
            }
            case INVENTORY_PLAYER_CLAN_STRONG_BOX: {
                return eab.eXF;
            }
            case INVENTORY_PLAYER_SHIP_STRONG_BOX: {
                return eab.eXG;
            }
            case INVENTORY_PLAYER_SHIP_CLAN_STRONG_BOX: {
                return eab.eXH;
            }
            case INVENTORY_PLAYER_SHIP_FISH_BOX: {
                return eab.eXI;
            }
            case INVENTORY_PLAYER_LOOTABLE_PERSONAL_STRONG_BOX: {
                return eab.eXD;
            }
            case INVENTORY_PLAYER_LOOTABLE_PARTY_STRONG_BOX: {
                return eab.eXE;
            }
            case INVENTORY_PLAYER_LOOTABLE_CLAN_STRONG_BOX: {
                return eab.eXF;
            }
            case INVENTORY_PLAYER_LOOTABLE_SHIP_STRONG_BOX: {
                return eab.eXM;
            }
            case INVENTORY_PLAYER_LOOTABLE_SHIP_CLAN_STRONG_BOX: {
                return eab.eXN;
            }
            case INVENTORY_SHIP_FLOATING_STRONG_BOX: {
                return eab.eXO;
            }
            case INVENTORY_TRADING_OTHER: {
                return null;
            }
            case INVENTORY_TRADING_OWN: {
                return null;
            }
            case INVENTORY_VENDOR: {
                return null;
            }
            case INVENTORY_WOODENCRATE: {
                return eab.eXC;
            }
            case INVENTORY_CONTAINER_ENCHANTMENT: {
                return null;
            }
            case INVENTORY_CONTAINER_EXCHANGE: {
                return null;
            }
            case INVENTORY_CONTAINER_GENERIC: {
                return eab.eXx;
            }
            case INVENTORY_CONTAINER_PAPERDOLL: {
                return eab.eXA;
            }
        }
        dkh.c(5, "InventoryTypes", "getInventoryUtterance() Unhandled inventorytype provided: " + (Object)((Object)sFInventoryConstants$InventoryType));
        return null;
    }

    public static boolean isValidRootInventoryType(SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType) {
        switch (sFInventoryConstants$InventoryType) {
            case INVENTORY_BACKPACK: 
            case INVENTORY_BANK: 
            case INVENTORY_CLAN_VAULT: 
            case INVENTORY_LOOT_MONSTER: 
            case INVENTORY_LOOT_PLAYER: 
            case INVENTORY_PLAYER_HOUSE_BANK: 
            case INVENTORY_PLAYER_PERSONAL_STRONG_BOX: 
            case INVENTORY_PLAYER_PARTY_STRONG_BOX: 
            case INVENTORY_PLAYER_CLAN_STRONG_BOX: 
            case INVENTORY_PLAYER_SHIP_STRONG_BOX: 
            case INVENTORY_PLAYER_SHIP_CLAN_STRONG_BOX: 
            case INVENTORY_PLAYER_SHIP_FISH_BOX: 
            case INVENTORY_PLAYER_LOOTABLE_PERSONAL_STRONG_BOX: 
            case INVENTORY_PLAYER_LOOTABLE_PARTY_STRONG_BOX: 
            case INVENTORY_PLAYER_LOOTABLE_CLAN_STRONG_BOX: 
            case INVENTORY_PLAYER_LOOTABLE_SHIP_STRONG_BOX: 
            case INVENTORY_PLAYER_LOOTABLE_SHIP_CLAN_STRONG_BOX: 
            case INVENTORY_SHIP_FLOATING_STRONG_BOX: 
            case INVENTORY_TRADING_OTHER: 
            case INVENTORY_TRADING_OWN: 
            case INVENTORY_VENDOR: 
            case INVENTORY_WOODENCRATE: 
            case INVENTORY_NONE: {
                return true;
            }
            case INVENTORY_CONTAINER_ENCHANTMENT: 
            case INVENTORY_CONTAINER_EXCHANGE: 
            case INVENTORY_CONTAINER_GENERIC: 
            case INVENTORY_CONTAINER_PAPERDOLL: {
                return false;
            }
        }
        dkh.c(5, "InventoryTypes", "isValidRootInventoryType() Invalid inventorytype provided: " + (Object)((Object)sFInventoryConstants$InventoryType));
        return false;
    }

    private static boolean b(SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType) {
        switch (sFInventoryConstants$InventoryType) {
            case INVENTORY_BANK: 
            case INVENTORY_CLAN_VAULT: 
            case INVENTORY_LOOT_MONSTER: 
            case INVENTORY_LOOT_PLAYER: 
            case INVENTORY_PLAYER_HOUSE_BANK: 
            case INVENTORY_PLAYER_PERSONAL_STRONG_BOX: 
            case INVENTORY_PLAYER_PARTY_STRONG_BOX: 
            case INVENTORY_PLAYER_CLAN_STRONG_BOX: 
            case INVENTORY_PLAYER_SHIP_STRONG_BOX: 
            case INVENTORY_PLAYER_SHIP_CLAN_STRONG_BOX: 
            case INVENTORY_PLAYER_SHIP_FISH_BOX: 
            case INVENTORY_PLAYER_LOOTABLE_PERSONAL_STRONG_BOX: 
            case INVENTORY_PLAYER_LOOTABLE_PARTY_STRONG_BOX: 
            case INVENTORY_PLAYER_LOOTABLE_CLAN_STRONG_BOX: 
            case INVENTORY_PLAYER_LOOTABLE_SHIP_STRONG_BOX: 
            case INVENTORY_PLAYER_LOOTABLE_SHIP_CLAN_STRONG_BOX: 
            case INVENTORY_SHIP_FLOATING_STRONG_BOX: 
            case INVENTORY_TRADING_OTHER: 
            case INVENTORY_TRADING_OWN: 
            case INVENTORY_VENDOR: 
            case INVENTORY_WOODENCRATE: 
            case INVENTORY_NONE: {
                return false;
            }
            case INVENTORY_BACKPACK: 
            case INVENTORY_CONTAINER_ENCHANTMENT: 
            case INVENTORY_CONTAINER_EXCHANGE: 
            case INVENTORY_CONTAINER_GENERIC: 
            case INVENTORY_CONTAINER_PAPERDOLL: {
                return true;
            }
        }
        dkh.c(5, "InventoryTypes", "isWithinBackpack() Invalid inventorytype provided: " + (Object)((Object)sFInventoryConstants$InventoryType));
        return false;
    }

    public static /* synthetic */ boolean c(SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType) {
        return SFInventoryConstants$InventoryType.b(sFInventoryConstants$InventoryType);
    }
}

