// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.hid.input.util;

public final class SFInputConstants$SFCursorType
extends Enum {
    public static final /* enum */ SFInputConstants$SFCursorType SFCURSORTYPE_APPSTARTING = new SFInputConstants$SFCursorType("SFCURSORTYPE_APPSTARTING", 0);
    public static final /* enum */ SFInputConstants$SFCursorType SFCURSORTYPE_ARROW = new SFInputConstants$SFCursorType("SFCURSORTYPE_ARROW", 1);
    public static final /* enum */ SFInputConstants$SFCursorType SFCURSORTYPE_CROSS = new SFInputConstants$SFCursorType("SFCURSORTYPE_CROSS", 2);
    public static final /* enum */ SFInputConstants$SFCursorType SFCURSORTYPE_HAND = new SFInputConstants$SFCursorType("SFCURSORTYPE_HAND", 3);
    public static final /* enum */ SFInputConstants$SFCursorType SFCURSORTYPE_HELP = new SFInputConstants$SFCursorType("SFCURSORTYPE_HELP", 4);
    public static final /* enum */ SFInputConstants$SFCursorType SFCURSORTYPE_IBEAM = new SFInputConstants$SFCursorType("SFCURSORTYPE_IBEAM", 5);
    public static final /* enum */ SFInputConstants$SFCursorType SFCURSORTYPE_NO = new SFInputConstants$SFCursorType("SFCURSORTYPE_NO", 6);
    public static final /* enum */ SFInputConstants$SFCursorType SFCURSORTYPE_SIZEALL = new SFInputConstants$SFCursorType("SFCURSORTYPE_SIZEALL", 7);
    public static final /* enum */ SFInputConstants$SFCursorType SFCURSORTYPE_SIZENESW = new SFInputConstants$SFCursorType("SFCURSORTYPE_SIZENESW", 8);
    public static final /* enum */ SFInputConstants$SFCursorType SFCURSORTYPE_SIZENS = new SFInputConstants$SFCursorType("SFCURSORTYPE_SIZENS", 9);
    public static final /* enum */ SFInputConstants$SFCursorType SFCURSORTYPE_SIZENWSE = new SFInputConstants$SFCursorType("SFCURSORTYPE_SIZENWSE", 10);
    public static final /* enum */ SFInputConstants$SFCursorType SFCURSORTYPE_SIZEWE = new SFInputConstants$SFCursorType("SFCURSORTYPE_SIZEWE", 11);
    public static final /* enum */ SFInputConstants$SFCursorType SFCURSORTYPE_UPARROW = new SFInputConstants$SFCursorType("SFCURSORTYPE_UPARROW", 12);
    public static final /* enum */ SFInputConstants$SFCursorType SFCURSORTYPE_WAIT = new SFInputConstants$SFCursorType("SFCURSORTYPE_WAIT", 13);
    private static final /* synthetic */ SFInputConstants$SFCursorType[] bczd;

    public static SFInputConstants$SFCursorType[] values() {
        return (SFInputConstants$SFCursorType[])bczd.clone();
    }

    public static SFInputConstants$SFCursorType valueOf(String string) {
        return Enum.valueOf(SFInputConstants$SFCursorType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFInputConstants$SFCursorType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFInputConstants$SFCursorType[] qfk() {
        return new SFInputConstants$SFCursorType[]{SFCURSORTYPE_APPSTARTING, SFCURSORTYPE_ARROW, SFCURSORTYPE_CROSS, SFCURSORTYPE_HAND, SFCURSORTYPE_HELP, SFCURSORTYPE_IBEAM, SFCURSORTYPE_NO, SFCURSORTYPE_SIZEALL, SFCURSORTYPE_SIZENESW, SFCURSORTYPE_SIZENS, SFCURSORTYPE_SIZENWSE, SFCURSORTYPE_SIZEWE, SFCURSORTYPE_UPARROW, SFCURSORTYPE_WAIT};
    }

    static {
        bczd = SFInputConstants$SFCursorType.qfk();
    }
}

