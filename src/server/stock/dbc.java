// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerInfo$SFGuardTowerTypes;

class dbc {
    static final /* synthetic */ int[] dCJ;

    static {
        dCJ = new int[SFAIGuardTowerInfo$SFGuardTowerTypes.values().length];
        try {
            dbc.dCJ[SFAIGuardTowerInfo$SFGuardTowerTypes.CLAN.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dbc.dCJ[SFAIGuardTowerInfo$SFGuardTowerTypes.CITY.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

