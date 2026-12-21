// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SFCursor$TYPE
extends Enum {
    public static final /* enum */ SFCursor$TYPE APPSTARTING = new SFCursor$TYPE("APPSTARTING", 0);
    public static final /* enum */ SFCursor$TYPE ARROW = new SFCursor$TYPE("ARROW", 1);
    public static final /* enum */ SFCursor$TYPE CROSS = new SFCursor$TYPE("CROSS", 2);
    public static final /* enum */ SFCursor$TYPE HAND = new SFCursor$TYPE("HAND", 3);
    public static final /* enum */ SFCursor$TYPE HELP = new SFCursor$TYPE("HELP", 4);
    public static final /* enum */ SFCursor$TYPE IBEAM = new SFCursor$TYPE("IBEAM", 5);
    public static final /* enum */ SFCursor$TYPE NO = new SFCursor$TYPE("NO", 6);
    public static final /* enum */ SFCursor$TYPE SIZEALL = new SFCursor$TYPE("SIZEALL", 7);
    public static final /* enum */ SFCursor$TYPE SIZENESW = new SFCursor$TYPE("SIZENESW", 8);
    public static final /* enum */ SFCursor$TYPE SIZENS = new SFCursor$TYPE("SIZENS", 9);
    public static final /* enum */ SFCursor$TYPE SIZENWSE = new SFCursor$TYPE("SIZENWSE", 10);
    public static final /* enum */ SFCursor$TYPE SIZEWE = new SFCursor$TYPE("SIZEWE", 11);
    public static final /* enum */ SFCursor$TYPE UPARROW = new SFCursor$TYPE("UPARROW", 12);
    public static final /* enum */ SFCursor$TYPE WAIT = new SFCursor$TYPE("WAIT", 13);
    public static final List ListOfValue;
    private static final /* synthetic */ SFCursor$TYPE[] bphq;

    public static SFCursor$TYPE[] values() {
        return (SFCursor$TYPE[])bphq.clone();
    }

    public static SFCursor$TYPE valueOf(String string) {
        return Enum.valueOf(SFCursor$TYPE.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFCursor$TYPE() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFCursor$TYPE[] saa() {
        return new SFCursor$TYPE[]{APPSTARTING, ARROW, CROSS, HAND, HELP, IBEAM, NO, SIZEALL, SIZENESW, SIZENS, SIZENWSE, SIZEWE, UPARROW, WAIT};
    }

    static {
        bphq = SFCursor$TYPE.saa();
        ListOfValue = Collections.unmodifiableList(Arrays.asList((SFCursor$TYPE[])SFCursor$TYPE.class.getEnumConstants()));
    }
}

