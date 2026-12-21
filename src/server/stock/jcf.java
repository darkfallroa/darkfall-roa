// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo$LocationTypes;
import spenefett.util.SFGameTime$DayPeriods;

class jcf {
    static final /* synthetic */ int[] jvc;
    static final /* synthetic */ int[] eCw;

    static {
        eCw = new int[SFGameTime$DayPeriods.values().length];
        try {
            jcf.eCw[SFGameTime$DayPeriods.MORNING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jcf.eCw[SFGameTime$DayPeriods.DAY.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jcf.eCw[SFGameTime$DayPeriods.EVENING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jcf.eCw[SFGameTime$DayPeriods.NIGHT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        jvc = new int[SFClientStateInfo$LocationTypes.values().length];
        try {
            jcf.jvc[SFClientStateInfo$LocationTypes.CHARACTER_CREATOR.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jcf.jvc[SFClientStateInfo$LocationTypes.DUNGEON.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jcf.jvc[SFClientStateInfo$LocationTypes.TILE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

