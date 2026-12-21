// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

public final class SFChatTextModifier$Size
extends Enum {
    public static final /* enum */ SFChatTextModifier$Size NORMAL = new SFChatTextModifier$Size("NORMAL", 0);
    public static final /* enum */ SFChatTextModifier$Size BIG = new SFChatTextModifier$Size("BIG", 1);
    public static final /* enum */ SFChatTextModifier$Size SMALL = new SFChatTextModifier$Size("SMALL", 2);
    private static final /* synthetic */ SFChatTextModifier$Size[] ciri;

    public static SFChatTextModifier$Size[] values() {
        return (SFChatTextModifier$Size[])ciri.clone();
    }

    public static SFChatTextModifier$Size valueOf(String string) {
        return Enum.valueOf(SFChatTextModifier$Size.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChatTextModifier$Size() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFChatTextModifier$Size[] vmg() {
        return new SFChatTextModifier$Size[]{NORMAL, BIG, SMALL};
    }

    static {
        ciri = SFChatTextModifier$Size.vmg();
    }
}

