// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.structure.SFStructureStatus;

class rhe {
    static final /* synthetic */ int[] cmth;

    static {
        cmth = new int[SFStructureStatus.values().length];
        try {
            rhe.cmth[SFStructureStatus.FACTION_SIEGE_DECLARED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            rhe.cmth[SFStructureStatus.FACTION_SIEGE_PREPARATION.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            rhe.cmth[SFStructureStatus.FACTION_SIEGE_ACTIVE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

