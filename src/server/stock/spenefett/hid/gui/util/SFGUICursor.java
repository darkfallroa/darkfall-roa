// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.hid.gui.util;

public enum SFGUICursor {
    DEFAULT,
    APPSTARTING,
    ARROW,
    CROSS,
    HAND,
    HELP,
    IBEAM,
    NO,
    SIZEALL,
    SIZENESW,
    SIZENS,
    SIZENWSE,
    SIZEWE,
    UPARROW,
    WAIT;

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

    public final int toNativeType() {
        switch (this) {
            case APPSTARTING: {
                return 0;
            }
            case ARROW: {
                return 1;
            }
            case CROSS: {
                return 2;
            }
            case HAND: {
                return 3;
            }
            case HELP: {
                return 4;
            }
            case IBEAM: {
                return 5;
            }
            case NO: {
                return 6;
            }
            case SIZEALL: {
                return 7;
            }
            case SIZENESW: {
                return 8;
            }
            case SIZENS: {
                return 9;
            }
            case SIZENWSE: {
                return 10;
            }
            case SIZEWE: {
                return 11;
            }
            case UPARROW: {
                return 12;
            }
            case WAIT: {
                return 13;
            }
        }
        return 1;
    }
}

