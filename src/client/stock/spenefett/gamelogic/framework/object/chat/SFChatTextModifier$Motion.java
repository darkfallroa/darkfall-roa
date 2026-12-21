// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

public final class SFChatTextModifier$Motion
extends Enum {
    public static final /* enum */ SFChatTextModifier$Motion NONE = new SFChatTextModifier$Motion("NONE", 0);
    public static final /* enum */ SFChatTextModifier$Motion FLASH = new SFChatTextModifier$Motion("FLASH", 1);
    public static final /* enum */ SFChatTextModifier$Motion WAVE = new SFChatTextModifier$Motion("WAVE", 2);
    public static final /* enum */ SFChatTextModifier$Motion SHAKE = new SFChatTextModifier$Motion("SHAKE", 3);
    public static final /* enum */ SFChatTextModifier$Motion SCROLL = new SFChatTextModifier$Motion("SCROLL", 4);
    public static final /* enum */ SFChatTextModifier$Motion SCROLL2 = new SFChatTextModifier$Motion("SCROLL2", 5);
    private static final /* synthetic */ SFChatTextModifier$Motion[] cirh;

    public static SFChatTextModifier$Motion[] values() {
        return (SFChatTextModifier$Motion[])cirh.clone();
    }

    public static SFChatTextModifier$Motion valueOf(String string) {
        return Enum.valueOf(SFChatTextModifier$Motion.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChatTextModifier$Motion() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFChatTextModifier$Motion[] vmf() {
        return new SFChatTextModifier$Motion[]{NONE, FLASH, WAVE, SHAKE, SCROLL, SCROLL2};
    }

    static {
        cirh = SFChatTextModifier$Motion.vmf();
    }
}

