// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

final class SFChatProxyForInventory$CommandTypes
extends Enum {
    public static final /* enum */ SFChatProxyForInventory$CommandTypes CREATE_CRAFTING_ENCHANTING_INGREDIENTS = new SFChatProxyForInventory$CommandTypes("CREATE_CRAFTING_ENCHANTING_INGREDIENTS", 0);
    public static final /* enum */ SFChatProxyForInventory$CommandTypes CREATE_CRAFTING_INGREDIENTS = new SFChatProxyForInventory$CommandTypes("CREATE_CRAFTING_INGREDIENTS", 1);
    public static final /* enum */ SFChatProxyForInventory$CommandTypes CREATE_TELEPORT_RUNE_AT_POSITION = new SFChatProxyForInventory$CommandTypes("CREATE_TELEPORT_RUNE_AT_POSITION", 2);
    public static final /* enum */ SFChatProxyForInventory$CommandTypes CREATE_TELEPORT_RUNE_FOR_TILE = new SFChatProxyForInventory$CommandTypes("CREATE_TELEPORT_RUNE_FOR_TILE", 3);
    public static final /* enum */ SFChatProxyForInventory$CommandTypes CREATE_THAUMATURGY_INGREDIENTS = new SFChatProxyForInventory$CommandTypes("CREATE_THAUMATURGY_INGREDIENTS", 4);
    public static final /* enum */ SFChatProxyForInventory$CommandTypes EQUIP = new SFChatProxyForInventory$CommandTypes("EQUIP", 5);
    public static final /* enum */ SFChatProxyForInventory$CommandTypes EQUIP_BANK = new SFChatProxyForInventory$CommandTypes("EQUIP_BANK", 6);
    public static final /* enum */ SFChatProxyForInventory$CommandTypes EQUIP_BANK_CONTAINER = new SFChatProxyForInventory$CommandTypes("EQUIP_BANK_CONTAINER", 7);
    public static final /* enum */ SFChatProxyForInventory$CommandTypes EQUIP_CLANVAULT = new SFChatProxyForInventory$CommandTypes("EQUIP_CLANVAULT", 8);
    public static final /* enum */ SFChatProxyForInventory$CommandTypes EQUIP_CLANVAULT_CONTAINER = new SFChatProxyForInventory$CommandTypes("EQUIP_CLANVAULT_CONTAINER", 9);
    public static final /* enum */ SFChatProxyForInventory$CommandTypes EQUIP_CONTAINER = new SFChatProxyForInventory$CommandTypes("EQUIP_CONTAINER", 10);
    public static final /* enum */ SFChatProxyForInventory$CommandTypes EQUIP_REMOTE = new SFChatProxyForInventory$CommandTypes("EQUIP_REMOTE", 11);
    public static final /* enum */ SFChatProxyForInventory$CommandTypes EQUIP_REMOTE_CONTAINER = new SFChatProxyForInventory$CommandTypes("EQUIP_REMOTE_CONTAINER", 12);
    public static final /* enum */ SFChatProxyForInventory$CommandTypes FEATURE_ADD = new SFChatProxyForInventory$CommandTypes("FEATURE_ADD", 13);
    public static final /* enum */ SFChatProxyForInventory$CommandTypes FEATURE_REMOVE = new SFChatProxyForInventory$CommandTypes("FEATURE_REMOVE", 14);
    public static final /* enum */ SFChatProxyForInventory$CommandTypes FEATURE_SET_HAIRCOLOR = new SFChatProxyForInventory$CommandTypes("FEATURE_SET_HAIRCOLOR", 15);
    public static final /* enum */ SFChatProxyForInventory$CommandTypes FEATURE_SET_SKINCOLOR = new SFChatProxyForInventory$CommandTypes("FEATURE_SET_SKINCOLOR", 16);
    public static final /* enum */ SFChatProxyForInventory$CommandTypes INVENTORY_BACKPACK_CLEAR = new SFChatProxyForInventory$CommandTypes("INVENTORY_BACKPACK_CLEAR", 17);
    public static final /* enum */ SFChatProxyForInventory$CommandTypes INVENTORY_CLEAR = new SFChatProxyForInventory$CommandTypes("INVENTORY_CLEAR", 18);
    public static final /* enum */ SFChatProxyForInventory$CommandTypes INVENTORY_DUMP_CLIENT_CONTENT = new SFChatProxyForInventory$CommandTypes("INVENTORY_DUMP_CLIENT_CONTENT", 19);
    public static final /* enum */ SFChatProxyForInventory$CommandTypes INVENTORY_DUMP_SERVER_CONTENT = new SFChatProxyForInventory$CommandTypes("INVENTORY_DUMP_SERVER_CONTENT", 20);
    public static final /* enum */ SFChatProxyForInventory$CommandTypes INVENTORY_PRINT_MAX_WEIGHT = new SFChatProxyForInventory$CommandTypes("INVENTORY_PRINT_MAX_WEIGHT", 21);
    public static final /* enum */ SFChatProxyForInventory$CommandTypes INVENTORY_SET_ITEM_DURABILITY = new SFChatProxyForInventory$CommandTypes("INVENTORY_SET_ITEM_DURABILITY", 22);
    public static final /* enum */ SFChatProxyForInventory$CommandTypes INVENTORY_SET_MAX_WEIGHT = new SFChatProxyForInventory$CommandTypes("INVENTORY_SET_MAX_WEIGHT", 23);
    public static final /* enum */ SFChatProxyForInventory$CommandTypes INVENTORY_VALIDATE_CLIENT_ITEMS = new SFChatProxyForInventory$CommandTypes("INVENTORY_VALIDATE_CLIENT_ITEMS", 24);
    public static final /* enum */ SFChatProxyForInventory$CommandTypes PAPERDOLL_CONTAINER_CLEAR = new SFChatProxyForInventory$CommandTypes("PAPERDOLL_CONTAINER_CLEAR", 25);
    private static final /* synthetic */ SFChatProxyForInventory$CommandTypes[] keh;

    public static SFChatProxyForInventory$CommandTypes[] values() {
        return (SFChatProxyForInventory$CommandTypes[])keh.clone();
    }

    public static SFChatProxyForInventory$CommandTypes valueOf(String string) {
        return Enum.valueOf(SFChatProxyForInventory$CommandTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChatProxyForInventory$CommandTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFChatProxyForInventory$CommandTypes[] dus() {
        return new SFChatProxyForInventory$CommandTypes[]{CREATE_CRAFTING_ENCHANTING_INGREDIENTS, CREATE_CRAFTING_INGREDIENTS, CREATE_TELEPORT_RUNE_AT_POSITION, CREATE_TELEPORT_RUNE_FOR_TILE, CREATE_THAUMATURGY_INGREDIENTS, EQUIP, EQUIP_BANK, EQUIP_BANK_CONTAINER, EQUIP_CLANVAULT, EQUIP_CLANVAULT_CONTAINER, EQUIP_CONTAINER, EQUIP_REMOTE, EQUIP_REMOTE_CONTAINER, FEATURE_ADD, FEATURE_REMOVE, FEATURE_SET_HAIRCOLOR, FEATURE_SET_SKINCOLOR, INVENTORY_BACKPACK_CLEAR, INVENTORY_CLEAR, INVENTORY_DUMP_CLIENT_CONTENT, INVENTORY_DUMP_SERVER_CONTENT, INVENTORY_PRINT_MAX_WEIGHT, INVENTORY_SET_ITEM_DURABILITY, INVENTORY_SET_MAX_WEIGHT, INVENTORY_VALIDATE_CLIENT_ITEMS, PAPERDOLL_CONTAINER_CLEAR};
    }

    static {
        keh = SFChatProxyForInventory$CommandTypes.dus();
    }
}

