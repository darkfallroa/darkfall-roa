// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFRuneBookPositions$RuneBookMessage;

class cdz {
    static final /* synthetic */ int[] opv;

    static {
        opv = new int[SFRuneBookPositions$RuneBookMessage.values().length];
        try {
            cdz.opv[SFRuneBookPositions$RuneBookMessage.locationAlreadyMarked.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cdz.opv[SFRuneBookPositions$RuneBookMessage.bookIsFull.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cdz.opv[SFRuneBookPositions$RuneBookMessage.outOfIndex.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cdz.opv[SFRuneBookPositions$RuneBookMessage.success.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

