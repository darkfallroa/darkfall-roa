// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.hid.gui.util;

public final class SFGUICursor
extends Enum {
    public static final /* enum */ SFGUICursor DEFAULT = new SFGUICursor("DEFAULT", 0);
    public static final /* enum */ SFGUICursor APPSTARTING = new SFGUICursor("APPSTARTING", 1);
    public static final /* enum */ SFGUICursor ARROW = new SFGUICursor("ARROW", 2);
    public static final /* enum */ SFGUICursor CROSS = new SFGUICursor("CROSS", 3);
    public static final /* enum */ SFGUICursor HAND = new SFGUICursor("HAND", 4);
    public static final /* enum */ SFGUICursor HELP = new SFGUICursor("HELP", 5);
    public static final /* enum */ SFGUICursor IBEAM = new SFGUICursor("IBEAM", 6);
    public static final /* enum */ SFGUICursor NO = new SFGUICursor("NO", 7);
    public static final /* enum */ SFGUICursor SIZEALL = new SFGUICursor("SIZEALL", 8);
    public static final /* enum */ SFGUICursor SIZENESW = new SFGUICursor("SIZENESW", 9);
    public static final /* enum */ SFGUICursor SIZENS = new SFGUICursor("SIZENS", 10);
    public static final /* enum */ SFGUICursor SIZENWSE = new SFGUICursor("SIZENWSE", 11);
    public static final /* enum */ SFGUICursor SIZEWE = new SFGUICursor("SIZEWE", 12);
    public static final /* enum */ SFGUICursor UPARROW = new SFGUICursor("UPARROW", 13);
    public static final /* enum */ SFGUICursor WAIT = new SFGUICursor("WAIT", 14);
    public static final int SFCURSORTYPE_APPSTARTING = 0;
    public static final int SFCURSORTYPE_ARROW = 1;
    public static final int SFCURSORTYPE_CROSS = 2;
    public static final int SFCURSORTYPE_HAND = 3;
    public static final int SFCURSORTYPE_HELP = 4;
    public static final int SFCURSORTYPE_IBEAM = 5;
    public static final int SFCURSORTYPE_NO = 6;
    public static final int SFCURSORTYPE_SIZEALL = 7;
    public static final int SFCURSORTYPE_SIZENESW = 8;
    public static final int SFCURSORTYPE_SIZENS = 9;
    public static final int SFCURSORTYPE_SIZENWSE = 10;
    public static final int SFCURSORTYPE_SIZEWE = 11;
    public static final int SFCURSORTYPE_UPARROW = 12;
    public static final int SFCURSORTYPE_WAIT = 13;
    private static final /* synthetic */ SFGUICursor[] bclq;

    public static SFGUICursor[] values() {
        return (SFGUICursor[])bclq.clone();
    }

    public static SFGUICursor valueOf(String string) {
        return Enum.valueOf(SFGUICursor.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFGUICursor() {
        void var2_-1;
        void var1_-1;
    }

    public final int toNativeType() {
        switch (this.ordinal()) {
            case 1: {
                return 0;
            }
            case 2: {
                return 1;
            }
            case 3: {
                return 2;
            }
            case 4: {
                return 3;
            }
            case 5: {
                return 4;
            }
            case 6: {
                return 5;
            }
            case 7: {
                return 6;
            }
            case 8: {
                return 7;
            }
            case 9: {
                return 8;
            }
            case 10: {
                return 9;
            }
            case 11: {
                return 10;
            }
            case 12: {
                return 11;
            }
            case 13: {
                return 12;
            }
            case 14: {
                return 13;
            }
        }
        return 1;
    }

    private static /* synthetic */ SFGUICursor[] qel() {
        return new SFGUICursor[]{DEFAULT, APPSTARTING, ARROW, CROSS, HAND, HELP, IBEAM, NO, SIZEALL, SIZENESW, SIZENS, SIZENWSE, SIZEWE, UPARROW, WAIT};
    }

    static {
        bclq = SFGUICursor.qel();
    }
}

