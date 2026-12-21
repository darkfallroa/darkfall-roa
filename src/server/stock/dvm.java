// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatProxyForInventory$CommandTypes;

class dvm {
    static final /* synthetic */ int[] eHP;

    static {
        eHP = new int[SFChatProxyForInventory$CommandTypes.values().length];
        try {
            dvm.eHP[SFChatProxyForInventory$CommandTypes.CREATE_CRAFTING_ENCHANTING_INGREDIENTS.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dvm.eHP[SFChatProxyForInventory$CommandTypes.CREATE_CRAFTING_INGREDIENTS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dvm.eHP[SFChatProxyForInventory$CommandTypes.CREATE_TELEPORT_RUNE_AT_POSITION.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dvm.eHP[SFChatProxyForInventory$CommandTypes.CREATE_TELEPORT_RUNE_FOR_TILE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dvm.eHP[SFChatProxyForInventory$CommandTypes.CREATE_THAUMATURGY_INGREDIENTS.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dvm.eHP[SFChatProxyForInventory$CommandTypes.EQUIP.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dvm.eHP[SFChatProxyForInventory$CommandTypes.EQUIP_BANK.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dvm.eHP[SFChatProxyForInventory$CommandTypes.EQUIP_BANK_CONTAINER.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dvm.eHP[SFChatProxyForInventory$CommandTypes.EQUIP_CLANVAULT.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dvm.eHP[SFChatProxyForInventory$CommandTypes.EQUIP_CLANVAULT_CONTAINER.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dvm.eHP[SFChatProxyForInventory$CommandTypes.EQUIP_CONTAINER.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dvm.eHP[SFChatProxyForInventory$CommandTypes.EQUIP_REMOTE.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dvm.eHP[SFChatProxyForInventory$CommandTypes.EQUIP_REMOTE_CONTAINER.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dvm.eHP[SFChatProxyForInventory$CommandTypes.FEATURE_ADD.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dvm.eHP[SFChatProxyForInventory$CommandTypes.FEATURE_REMOVE.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dvm.eHP[SFChatProxyForInventory$CommandTypes.FEATURE_SET_HAIRCOLOR.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dvm.eHP[SFChatProxyForInventory$CommandTypes.FEATURE_SET_SKINCOLOR.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dvm.eHP[SFChatProxyForInventory$CommandTypes.INVENTORY_BACKPACK_CLEAR.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dvm.eHP[SFChatProxyForInventory$CommandTypes.INVENTORY_CLEAR.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dvm.eHP[SFChatProxyForInventory$CommandTypes.INVENTORY_DUMP_CLIENT_CONTENT.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dvm.eHP[SFChatProxyForInventory$CommandTypes.INVENTORY_DUMP_SERVER_CONTENT.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dvm.eHP[SFChatProxyForInventory$CommandTypes.INVENTORY_PRINT_MAX_WEIGHT.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dvm.eHP[SFChatProxyForInventory$CommandTypes.INVENTORY_SET_ITEM_DURABILITY.ordinal()] = 23;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dvm.eHP[SFChatProxyForInventory$CommandTypes.INVENTORY_SET_MAX_WEIGHT.ordinal()] = 24;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dvm.eHP[SFChatProxyForInventory$CommandTypes.INVENTORY_VALIDATE_CLIENT_ITEMS.ordinal()] = 25;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dvm.eHP[SFChatProxyForInventory$CommandTypes.PAPERDOLL_CONTAINER_CLEAR.ordinal()] = 26;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

