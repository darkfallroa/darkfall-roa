// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

public final class SFChatEntryDisplayElementType
extends Enum {
    public static final /* enum */ SFChatEntryDisplayElementType deText = new SFChatEntryDisplayElementType("deText", 0);
    public static final /* enum */ SFChatEntryDisplayElementType deTextLink = new SFChatEntryDisplayElementType("deTextLink", 1);
    public static final /* enum */ SFChatEntryDisplayElementType deItem = new SFChatEntryDisplayElementType("deItem", 2);
    public static final /* enum */ SFChatEntryDisplayElementType deUnsafeItem = new SFChatEntryDisplayElementType("deUnsafeItem", 3);
    public static final /* enum */ SFChatEntryDisplayElementType deSkill = new SFChatEntryDisplayElementType("deSkill", 4);
    public static final /* enum */ SFChatEntryDisplayElementType deEmote = new SFChatEntryDisplayElementType("deEmote", 5);
    public static final /* enum */ SFChatEntryDisplayElementType deUnsafeSkill = new SFChatEntryDisplayElementType("deUnsafeSkill", 6);
    public static final /* enum */ SFChatEntryDisplayElementType deColorChange = new SFChatEntryDisplayElementType("deColorChange", 7);
    public static final /* enum */ SFChatEntryDisplayElementType deFontItalicsChange = new SFChatEntryDisplayElementType("deFontItalicsChange", 8);
    public static final /* enum */ SFChatEntryDisplayElementType deFontWeightChange = new SFChatEntryDisplayElementType("deFontWeightChange", 9);
    public static final /* enum */ SFChatEntryDisplayElementType deAttributeReset = new SFChatEntryDisplayElementType("deAttributeReset", 10);
    private static final /* synthetic */ SFChatEntryDisplayElementType[] allc;

    public static SFChatEntryDisplayElementType[] values() {
        return (SFChatEntryDisplayElementType[])allc.clone();
    }

    public static SFChatEntryDisplayElementType valueOf(String string) {
        return Enum.valueOf(SFChatEntryDisplayElementType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChatEntryDisplayElementType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFChatEntryDisplayElementType[] lzr() {
        return new SFChatEntryDisplayElementType[]{deText, deTextLink, deItem, deUnsafeItem, deSkill, deEmote, deUnsafeSkill, deColorChange, deFontItalicsChange, deFontWeightChange, deAttributeReset};
    }

    static {
        allc = SFChatEntryDisplayElementType.lzr();
    }
}

