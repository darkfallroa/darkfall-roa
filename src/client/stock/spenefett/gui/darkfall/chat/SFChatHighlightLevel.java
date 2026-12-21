// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.chat;

public final class SFChatHighlightLevel
extends Enum {
    public static final /* enum */ SFChatHighlightLevel LEVEL_NONE = new SFChatHighlightLevel("LEVEL_NONE", 0);
    public static final /* enum */ SFChatHighlightLevel LEVEL_LOW = new SFChatHighlightLevel("LEVEL_LOW", 1);
    public static final /* enum */ SFChatHighlightLevel LEVEL_MEDIUM = new SFChatHighlightLevel("LEVEL_MEDIUM", 2);
    public static final /* enum */ SFChatHighlightLevel LEVEL_HIGH = new SFChatHighlightLevel("LEVEL_HIGH", 3);
    public static final SFChatHighlightLevel[] VALUES;
    private static final /* synthetic */ SFChatHighlightLevel[] apcp;

    public static SFChatHighlightLevel[] values() {
        return (SFChatHighlightLevel[])apcp.clone();
    }

    public static SFChatHighlightLevel valueOf(String string) {
        return Enum.valueOf(SFChatHighlightLevel.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChatHighlightLevel() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFChatHighlightLevel[] mro() {
        return new SFChatHighlightLevel[]{LEVEL_NONE, LEVEL_LOW, LEVEL_MEDIUM, LEVEL_HIGH};
    }

    static {
        apcp = SFChatHighlightLevel.mro();
        VALUES = SFChatHighlightLevel.values();
    }
}

