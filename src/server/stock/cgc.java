// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerInfo$SFGuardTowerTypes;

class cgc {
    static final /* synthetic */ int[] dCJ;

    static {
        dCJ = new int[SFAIGuardTowerInfo$SFGuardTowerTypes.values().length];
        try {
            cgc.dCJ[SFAIGuardTowerInfo$SFGuardTowerTypes.CITY.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cgc.dCJ[SFAIGuardTowerInfo$SFGuardTowerTypes.CLAN.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

