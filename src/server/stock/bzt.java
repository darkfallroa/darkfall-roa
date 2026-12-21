// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.city.SFCityMassConverter$States;

class bzt {
    static final /* synthetic */ int[] drC;

    static {
        drC = new int[SFCityMassConverter$States.values().length];
        try {
            bzt.drC[SFCityMassConverter$States.IDLE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bzt.drC[SFCityMassConverter$States.CONVERTING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bzt.drC[SFCityMassConverter$States.FINISHED_CONVERTING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bzt.drC[SFCityMassConverter$States.ALL_DONE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

