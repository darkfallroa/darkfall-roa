// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

final class SFChatProxyForAttribute$CommandTypes
extends Enum {
    public static final /* enum */ SFChatProxyForAttribute$CommandTypes ATTRIBUTE_ADD = new SFChatProxyForAttribute$CommandTypes("ATTRIBUTE_ADD", 0);
    public static final /* enum */ SFChatProxyForAttribute$CommandTypes ATTRIBUTE_ADD_FULL_BLOCKING = new SFChatProxyForAttribute$CommandTypes("ATTRIBUTE_ADD_FULL_BLOCKING", 1);
    public static final /* enum */ SFChatProxyForAttribute$CommandTypes ATTRIBUTE_PRINT_EFFECTIVE_VALUE = new SFChatProxyForAttribute$CommandTypes("ATTRIBUTE_PRINT_EFFECTIVE_VALUE", 2);
    public static final /* enum */ SFChatProxyForAttribute$CommandTypes ATTRIBUTE_PRINT_VALUE = new SFChatProxyForAttribute$CommandTypes("ATTRIBUTE_PRINT_VALUE", 3);
    public static final /* enum */ SFChatProxyForAttribute$CommandTypes ATTRIBUTE_REMOVE_FULL_BLOCKING = new SFChatProxyForAttribute$CommandTypes("ATTRIBUTE_REMOVE_FULL_BLOCKING", 4);
    public static final /* enum */ SFChatProxyForAttribute$CommandTypes ATTRIBUTE_SET = new SFChatProxyForAttribute$CommandTypes("ATTRIBUTE_SET", 5);
    public static final /* enum */ SFChatProxyForAttribute$CommandTypes ATTRIBUTE_SET_MAX = new SFChatProxyForAttribute$CommandTypes("ATTRIBUTE_SET_MAX", 6);
    public static final /* enum */ SFChatProxyForAttribute$CommandTypes ATTRIBUTE_SET_MIN = new SFChatProxyForAttribute$CommandTypes("ATTRIBUTE_SET_MIN", 7);
    public static final /* enum */ SFChatProxyForAttribute$CommandTypes ATTRIBUTE_SET_VITALSTATS = new SFChatProxyForAttribute$CommandTypes("ATTRIBUTE_SET_VITALSTATS", 8);
    public static final /* enum */ SFChatProxyForAttribute$CommandTypes ATTRIBUTE_SET_VITALSTATS_MAX = new SFChatProxyForAttribute$CommandTypes("ATTRIBUTE_SET_VITALSTATS_MAX", 9);
    public static final /* enum */ SFChatProxyForAttribute$CommandTypes ATTRIBUTE_SET_FOR_PLAYER = new SFChatProxyForAttribute$CommandTypes("ATTRIBUTE_SET_FOR_PLAYER", 10);
    public static final /* enum */ SFChatProxyForAttribute$CommandTypes ITEM_ATTRIBUTE_PRINT_VALUE = new SFChatProxyForAttribute$CommandTypes("ITEM_ATTRIBUTE_PRINT_VALUE", 11);
    public static final /* enum */ SFChatProxyForAttribute$CommandTypes ITEM_ATTRIBUTE_SET = new SFChatProxyForAttribute$CommandTypes("ITEM_ATTRIBUTE_SET", 12);
    public static final /* enum */ SFChatProxyForAttribute$CommandTypes ITEM_TINT_SET = new SFChatProxyForAttribute$CommandTypes("ITEM_TINT_SET", 13);
    public static final /* enum */ SFChatProxyForAttribute$CommandTypes MODIFIER_ADD_FIXED = new SFChatProxyForAttribute$CommandTypes("MODIFIER_ADD_FIXED", 14);
    public static final /* enum */ SFChatProxyForAttribute$CommandTypes MODIFIER_ADD_FIXED_AND_PERMANENT = new SFChatProxyForAttribute$CommandTypes("MODIFIER_ADD_FIXED_AND_PERMANENT", 15);
    public static final /* enum */ SFChatProxyForAttribute$CommandTypes MODIFIER_ADD_TICKABLE = new SFChatProxyForAttribute$CommandTypes("MODIFIER_ADD_TICKABLE", 16);
    public static final /* enum */ SFChatProxyForAttribute$CommandTypes MODIFIER_ADD_TICKABLE_AND_PERMANENT = new SFChatProxyForAttribute$CommandTypes("MODIFIER_ADD_TICKABLE_AND_PERMANENT", 17);
    private static final /* synthetic */ SFChatProxyForAttribute$CommandTypes[] jwa;

    public static SFChatProxyForAttribute$CommandTypes[] values() {
        return (SFChatProxyForAttribute$CommandTypes[])jwa.clone();
    }

    public static SFChatProxyForAttribute$CommandTypes valueOf(String string) {
        return Enum.valueOf(SFChatProxyForAttribute$CommandTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChatProxyForAttribute$CommandTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFChatProxyForAttribute$CommandTypes[] dte() {
        return new SFChatProxyForAttribute$CommandTypes[]{ATTRIBUTE_ADD, ATTRIBUTE_ADD_FULL_BLOCKING, ATTRIBUTE_PRINT_EFFECTIVE_VALUE, ATTRIBUTE_PRINT_VALUE, ATTRIBUTE_REMOVE_FULL_BLOCKING, ATTRIBUTE_SET, ATTRIBUTE_SET_MAX, ATTRIBUTE_SET_MIN, ATTRIBUTE_SET_VITALSTATS, ATTRIBUTE_SET_VITALSTATS_MAX, ATTRIBUTE_SET_FOR_PLAYER, ITEM_ATTRIBUTE_PRINT_VALUE, ITEM_ATTRIBUTE_SET, ITEM_TINT_SET, MODIFIER_ADD_FIXED, MODIFIER_ADD_FIXED_AND_PERMANENT, MODIFIER_ADD_TICKABLE, MODIFIER_ADD_TICKABLE_AND_PERMANENT};
    }

    static {
        jwa = SFChatProxyForAttribute$CommandTypes.dte();
    }
}

