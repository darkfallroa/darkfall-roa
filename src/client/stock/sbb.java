// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;

class sbb {
    static final /* synthetic */ int[] ctww;

    static {
        ctww = new int[SFRaceAlliance.values().length];
        try {
            sbb.ctww[SFRaceAlliance.ALFAR.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sbb.ctww[SFRaceAlliance.HUMAN.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sbb.ctww[SFRaceAlliance.WOLF.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

