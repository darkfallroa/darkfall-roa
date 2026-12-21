// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;

class jvo {
    static final /* synthetic */ int[] avzo;

    static {
        avzo = new int[SFInventoryConstants$InventoryType.values().length];
        try {
            jvo.avzo[SFInventoryConstants$InventoryType.INVENTORY_NONE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jvo.avzo[SFInventoryConstants$InventoryType.INVENTORY_BACKPACK.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jvo.avzo[SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_PAPERDOLL.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jvo.avzo[SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_ENCHANTMENT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jvo.avzo[SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_RESEARCH.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jvo.avzo[SFInventoryConstants$InventoryType.INVENTORY_BANK.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jvo.avzo[SFInventoryConstants$InventoryType.INVENTORY_BANK_EXTENSION.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jvo.avzo[SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jvo.avzo[SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT2.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jvo.avzo[SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT3.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jvo.avzo[SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT4.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jvo.avzo[SFInventoryConstants$InventoryType.INVENTORY_CLAN_VAULT5.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jvo.avzo[SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_GENERIC.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jvo.avzo[SFInventoryConstants$InventoryType.INVENTORY_LOOT_MONSTER.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jvo.avzo[SFInventoryConstants$InventoryType.INVENTORY_LOOT_PLAYER.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jvo.avzo[SFInventoryConstants$InventoryType.INVENTORY_LOOT_DROPPED_ITEM.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jvo.avzo[SFInventoryConstants$InventoryType.INVENTORY_PLAYER_HOUSE_BANK.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jvo.avzo[SFInventoryConstants$InventoryType.INVENTORY_PLAYER_PERSONAL_STRONG_BOX.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jvo.avzo[SFInventoryConstants$InventoryType.INVENTORY_PLAYER_PARTY_STRONG_BOX.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jvo.avzo[SFInventoryConstants$InventoryType.INVENTORY_PLAYER_CLAN_STRONG_BOX.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jvo.avzo[SFInventoryConstants$InventoryType.INVENTORY_PLAYER_SHIP_STRONG_BOX.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jvo.avzo[SFInventoryConstants$InventoryType.INVENTORY_PLAYER_SHIP_CLAN_STRONG_BOX.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jvo.avzo[SFInventoryConstants$InventoryType.INVENTORY_PLAYER_SHIP_FISH_BOX.ordinal()] = 23;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jvo.avzo[SFInventoryConstants$InventoryType.INVENTORY_PLAYER_LOOTABLE_PERSONAL_STRONG_BOX.ordinal()] = 24;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jvo.avzo[SFInventoryConstants$InventoryType.INVENTORY_PLAYER_LOOTABLE_PARTY_STRONG_BOX.ordinal()] = 25;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jvo.avzo[SFInventoryConstants$InventoryType.INVENTORY_PLAYER_LOOTABLE_CLAN_STRONG_BOX.ordinal()] = 26;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jvo.avzo[SFInventoryConstants$InventoryType.INVENTORY_PLAYER_LOOTABLE_SHIP_STRONG_BOX.ordinal()] = 27;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jvo.avzo[SFInventoryConstants$InventoryType.INVENTORY_PLAYER_LOOTABLE_SHIP_CLAN_STRONG_BOX.ordinal()] = 28;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jvo.avzo[SFInventoryConstants$InventoryType.INVENTORY_SHIP_FLOATING_STRONG_BOX.ordinal()] = 29;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jvo.avzo[SFInventoryConstants$InventoryType.INVENTORY_WOODENCRATE.ordinal()] = 30;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

