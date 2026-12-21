// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo$LocationTypes;
import spenefett.util.SFGameTime$DayPeriods;

class brq {
    static final /* synthetic */ int[] mon;
    static final /* synthetic */ int[] moo;

    static {
        moo = new int[SFGameTime$DayPeriods.values().length];
        try {
            brq.moo[SFGameTime$DayPeriods.MORNING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            brq.moo[SFGameTime$DayPeriods.DAY.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            brq.moo[SFGameTime$DayPeriods.EVENING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            brq.moo[SFGameTime$DayPeriods.NIGHT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        mon = new int[SFClientStateInfo$LocationTypes.values().length];
        try {
            brq.mon[SFClientStateInfo$LocationTypes.CHARACTER_CREATOR.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            brq.mon[SFClientStateInfo$LocationTypes.DUNGEON.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            brq.mon[SFClientStateInfo$LocationTypes.TILE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

