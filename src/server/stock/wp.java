// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.io.SFIOTextFileLoadResponseMessage$RESULT;

class wp {
    static final /* synthetic */ int[] Vu;

    static {
        Vu = new int[SFIOTextFileLoadResponseMessage$RESULT.values().length];
        try {
            wp.Vu[SFIOTextFileLoadResponseMessage$RESULT.OK.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            wp.Vu[SFIOTextFileLoadResponseMessage$RESULT.FILE_NOT_FOUND.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            wp.Vu[SFIOTextFileLoadResponseMessage$RESULT.ERROR_READING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

