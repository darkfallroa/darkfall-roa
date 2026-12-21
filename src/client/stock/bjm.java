// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.io.SFIOTextFileLoadResponseMessage$RESULT;

class bjm {
    static final /* synthetic */ int[] jxp;

    static {
        jxp = new int[SFIOTextFileLoadResponseMessage$RESULT.values().length];
        try {
            bjm.jxp[SFIOTextFileLoadResponseMessage$RESULT.OK.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bjm.jxp[SFIOTextFileLoadResponseMessage$RESULT.FILE_NOT_FOUND.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bjm.jxp[SFIOTextFileLoadResponseMessage$RESULT.ERROR_READING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

