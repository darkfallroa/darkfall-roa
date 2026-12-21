// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.chat;

public final class SFChatUIConfig$ScrollerLocation
extends Enum {
    public static final /* enum */ SFChatUIConfig$ScrollerLocation Hidden = new SFChatUIConfig$ScrollerLocation("Hidden", 0);
    public static final /* enum */ SFChatUIConfig$ScrollerLocation TopLeft = new SFChatUIConfig$ScrollerLocation("TopLeft", 1);
    public static final /* enum */ SFChatUIConfig$ScrollerLocation TopCenter = new SFChatUIConfig$ScrollerLocation("TopCenter", 2);
    public static final /* enum */ SFChatUIConfig$ScrollerLocation TopRight = new SFChatUIConfig$ScrollerLocation("TopRight", 3);
    public static final /* enum */ SFChatUIConfig$ScrollerLocation UpperLeft = new SFChatUIConfig$ScrollerLocation("UpperLeft", 4);
    public static final /* enum */ SFChatUIConfig$ScrollerLocation UpperCenter = new SFChatUIConfig$ScrollerLocation("UpperCenter", 5);
    public static final /* enum */ SFChatUIConfig$ScrollerLocation UpperRight = new SFChatUIConfig$ScrollerLocation("UpperRight", 6);
    public static final /* enum */ SFChatUIConfig$ScrollerLocation MiddleLeft = new SFChatUIConfig$ScrollerLocation("MiddleLeft", 7);
    public static final /* enum */ SFChatUIConfig$ScrollerLocation MiddleCenter = new SFChatUIConfig$ScrollerLocation("MiddleCenter", 8);
    public static final /* enum */ SFChatUIConfig$ScrollerLocation MiddleRight = new SFChatUIConfig$ScrollerLocation("MiddleRight", 9);
    public static final /* enum */ SFChatUIConfig$ScrollerLocation LowerLeft = new SFChatUIConfig$ScrollerLocation("LowerLeft", 10);
    public static final /* enum */ SFChatUIConfig$ScrollerLocation LowerCenter = new SFChatUIConfig$ScrollerLocation("LowerCenter", 11);
    public static final /* enum */ SFChatUIConfig$ScrollerLocation LowerRight = new SFChatUIConfig$ScrollerLocation("LowerRight", 12);
    public static final /* enum */ SFChatUIConfig$ScrollerLocation BottomLeft = new SFChatUIConfig$ScrollerLocation("BottomLeft", 13);
    public static final /* enum */ SFChatUIConfig$ScrollerLocation BottomCenter = new SFChatUIConfig$ScrollerLocation("BottomCenter", 14);
    public static final /* enum */ SFChatUIConfig$ScrollerLocation BottomRight = new SFChatUIConfig$ScrollerLocation("BottomRight", 15);
    public static final SFChatUIConfig$ScrollerLocation[] VALUES;
    private static final /* synthetic */ SFChatUIConfig$ScrollerLocation[] apdc;

    public static SFChatUIConfig$ScrollerLocation[] values() {
        return (SFChatUIConfig$ScrollerLocation[])apdc.clone();
    }

    public static SFChatUIConfig$ScrollerLocation valueOf(String string) {
        return Enum.valueOf(SFChatUIConfig$ScrollerLocation.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChatUIConfig$ScrollerLocation() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFChatUIConfig$ScrollerLocation[] msf() {
        return new SFChatUIConfig$ScrollerLocation[]{Hidden, TopLeft, TopCenter, TopRight, UpperLeft, UpperCenter, UpperRight, MiddleLeft, MiddleCenter, MiddleRight, LowerLeft, LowerCenter, LowerRight, BottomLeft, BottomCenter, BottomRight};
    }

    static {
        apdc = SFChatUIConfig$ScrollerLocation.msf();
        VALUES = SFChatUIConfig$ScrollerLocation.values();
    }
}

