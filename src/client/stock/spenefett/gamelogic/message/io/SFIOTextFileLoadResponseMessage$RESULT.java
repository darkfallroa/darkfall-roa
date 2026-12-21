// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.message.io;

public final class SFIOTextFileLoadResponseMessage$RESULT
extends Enum {
    public static final /* enum */ SFIOTextFileLoadResponseMessage$RESULT OK = new SFIOTextFileLoadResponseMessage$RESULT("OK", 0);
    public static final /* enum */ SFIOTextFileLoadResponseMessage$RESULT FILE_NOT_FOUND = new SFIOTextFileLoadResponseMessage$RESULT("FILE_NOT_FOUND", 1);
    public static final /* enum */ SFIOTextFileLoadResponseMessage$RESULT ERROR_READING = new SFIOTextFileLoadResponseMessage$RESULT("ERROR_READING", 2);
    private static final /* synthetic */ SFIOTextFileLoadResponseMessage$RESULT[] aind;

    public static SFIOTextFileLoadResponseMessage$RESULT[] values() {
        return (SFIOTextFileLoadResponseMessage$RESULT[])aind.clone();
    }

    public static SFIOTextFileLoadResponseMessage$RESULT valueOf(String string) {
        return Enum.valueOf(SFIOTextFileLoadResponseMessage$RESULT.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFIOTextFileLoadResponseMessage$RESULT() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFIOTextFileLoadResponseMessage$RESULT[] lfn() {
        return new SFIOTextFileLoadResponseMessage$RESULT[]{OK, FILE_NOT_FOUND, ERROR_READING};
    }

    static {
        aind = SFIOTextFileLoadResponseMessage$RESULT.lfn();
    }
}

