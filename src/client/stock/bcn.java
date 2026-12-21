// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerInfo$SFGuardTowerTypes;

class bcn {
    static final /* synthetic */ int[] ieb;

    static {
        ieb = new int[SFAIGuardTowerInfo$SFGuardTowerTypes.values().length];
        try {
            bcn.ieb[SFAIGuardTowerInfo$SFGuardTowerTypes.CLAN.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcn.ieb[SFAIGuardTowerInfo$SFGuardTowerTypes.NPCCITY.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcn.ieb[SFAIGuardTowerInfo$SFGuardTowerTypes.FACTION.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcn.ieb[SFAIGuardTowerInfo$SFGuardTowerTypes.TUTORIAL.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

