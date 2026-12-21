// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerAttackInfo$ValidTargets;
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerInfo$SFGuardTowerTypes;

class bcg {
    static final /* synthetic */ int[] idp;
    static final /* synthetic */ int[] idq;

    static {
        idq = new int[SFAIGuardTowerInfo$SFGuardTowerTypes.values().length];
        try {
            bcg.idq[SFAIGuardTowerInfo$SFGuardTowerTypes.NPCCITY.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcg.idq[SFAIGuardTowerInfo$SFGuardTowerTypes.FACTION.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcg.idq[SFAIGuardTowerInfo$SFGuardTowerTypes.TUTORIAL.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcg.idq[SFAIGuardTowerInfo$SFGuardTowerTypes.CLAN.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        idp = new int[SFAIGuardTowerAttackInfo$ValidTargets.values().length];
        try {
            bcg.idp[SFAIGuardTowerAttackInfo$ValidTargets.ANY.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcg.idp[SFAIGuardTowerAttackInfo$ValidTargets.LAWFUL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bcg.idp[SFAIGuardTowerAttackInfo$ValidTargets.LAWLESS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

